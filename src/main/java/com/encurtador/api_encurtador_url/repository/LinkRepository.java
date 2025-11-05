package com.encurtador.api_encurtador_url.repository;

import com.encurtador.api_encurtador_url.domain.Link;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<Link,Long> {
}
