API Encurtador de URL (Spring Boot + Docker)

Este é um guia completo para configurar e rodar a API de encurtamento de URLs.

O projeto utiliza Spring Boot 3 e é projetado para rodar 100% em containers Docker, com um container para a aplicação (em Tomcat 10.1) e outro para o banco de dados (PostgreSQL).

📋 Pré-requisitos

Antes de começar, garanta que você tenha os seguintes softwares instalados:

JDK 17 (ou superior)

Maven 3+

Docker e Docker Desktop

🚀 Método 1: Rodando Manualmente (Passo a Passo)

Este método é ótimo para entender cada parte do processo. A ordem dos passos é MUITO IMPORTANTE.

Passo 0: Limpando o Ambiente (Faça isso PRIMEIRO se algo der errado)

Se você já tentou rodar o projeto e os containers (encurtador-app, meu-banco-pg) ou a rede (encurtador-net) já existem, você verá erros como already exists.

Rode os comandos abaixo para limpar tudo antes de (re)começar:

# 1. Pare os containers que estavam rodando
docker stop encurtador-app meu-banco-pg

# 2. Remova os containers
docker rm encurtador-app meu-banco-pg

# 3. Remova a rede
docker network rm encurtador-net


(Não se preocupe se alguns comandos derem erro de "não encontrado", isso é normal durante a limpeza).

Passo 1: Crie a Rede Docker

Depois da limpeza (ou se for a primeira vez), comece por aqui.

Os containers da aplicação e do banco de dados precisam se comunicar. Vamos criar uma rede virtual para eles:

docker network create encurtador-net


Passo 2: Inicie o Banco de Dados (PostgreSQL)

Agora, inicie o container do PostgreSQL na rede que você acabou de criar.

docker run -d \
--name meu-banco-pg \
--network encurtador-net \
-e POSTGRES_USER=postgres \
-e POSTGRES_PASSWORD=sua-senha-super-forte \
-e POSTGRES_DB=postgres \
-p 5432:5432 \
postgres:15


Passo 3: "Builde" a Aplicação (.war)

Com o banco rodando, compile seu projeto para gerar o arquivo .war. Usamos -DskipTests para pular os testes (que não são necessários para o build).

# Se você tem o ./mvnw na pasta
./mvnw clean package -DskipTests

# Ou se você tem o Maven instalado globalmente
mvn clean package -DskipTests


Isso deve gerar um BUILD SUCCESS e criar o arquivo target/api-encurtador-url-0.0.1-SNAPSHOT.war.

Passo 4: Construa a Imagem Docker da Aplicação

Este comando usa o Dockerfile para criar uma imagem local da sua aplicação chamada encurtador-api.

docker build -t encurtador-api .


Passo 5: Rode a Aplicação

Finalmente, inicie o container da sua aplicação, conectando-o na mesma rede do banco.

docker run -d \
--name encurtador-app \
--network encurtador-net \
-p 8080:8080 \
encurtador-api


Passo 6: Pronto!

Sua aplicação estará rodando em http://localhost:8080. Você pode verificar se os dois containers estão no ar com o comando docker ps.

💡 Método 2: Rodando com Docker Compose (Recomendado)

Este método é muito mais prático para o dia a dia, pois sobe os dois containers e configura a rede com um único comando.

Crie um arquivo chamado docker-compose.yml na raiz do seu projeto com o seguinte conteúdo:

version: '3.8'

services:
# Serviço do Banco de Dados
db:
image: postgres:15
container_name: meu-banco-pg
environment:
POSTGRES_USER: postgres
POSTGRES_PASSWORD: sua-senha-super-forte
POSTGRES_DB: postgres
ports:
- "5432:5432"
networks:
- encurtador-net

# Serviço da API
api:
# 'build: .' instrui o compose a construir a imagem
# usando o Dockerfile na pasta atual
build: .
container_name: encurtador-app
ports:
- "8080:8080"
networks:
- encurtador-net
depends_on:
- db # Garante que o banco inicie antes da api

# Define a rede que será criada
networks:
encurtador-net:
driver: bridge


Passo 1: Você ainda precisa criar o .war primeiro (o Docker Compose não faz isso):

./mvnw clean package -DskipTests


Passo 2: Suba tudo com um comando:

docker-compose up --build


Para Parar Tudo (Limpeza do Compose):
Pressione CTRL+C no terminal onde o compose está rodando, ou rode este comando em outro terminal:

docker-compose down


⚙️ Testando a API

Use o Postman, Insomnia ou curl para testar os endpoints.

1. Encurtar uma URL

Endpoint: POST /encurtar

Body (JSON):

{
"url": "[https://www.google.com](https://www.google.com)"
}


Resposta (Sucesso):

http://localhost:8080/aB1cD2


2. Redirecionar para URL Original

Endpoint: GET /{hash}

Exemplo:
Acesse http://localhost:8080/aB1cD2 (ou o hash que você recebeu) no seu navegador.

Resposta (Sucesso):
Um redirecionamento 302 Found para a URL original (https://www.google.com).