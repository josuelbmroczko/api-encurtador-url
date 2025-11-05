# 1. Imagem de base: Tomcat 9 rodando com Java 17
#    (Isso combina com o <java.version>17</java.version> do seu pom.xml)
FROM tomcat:10.1-jdk17-temurin
# 2. (Opcional) Remove os apps de exemplo que vêm no Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# 3. Copia o .war que você acabou de criar para o Tomcat
#    O nome do arquivo .war deve ser EXATO
COPY target/api-encurtador-url-0.0.1-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war