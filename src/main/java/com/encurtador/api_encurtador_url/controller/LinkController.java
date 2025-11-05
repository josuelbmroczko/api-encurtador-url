package com.encurtador.api_encurtador_url.controller;

import com.encurtador.api_encurtador_url.service.LinkService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@RestController
public class LinkController {

    @Autowired
    private LinkService linkService;

    @PostMapping("/encurtar")
    public ResponseEntity<String> encurtar(@RequestBody Map<String , String> request){
        String urlOriginal =  request.get("url");
        if(urlOriginal == null || urlOriginal.isEmpty()){
            return ResponseEntity.badRequest().body("URL NAO FORNECIDA");
        }
        String hash = linkService.shortenUrl(urlOriginal);

        String shorteUrl = "http://localhost:8080/"+hash;
        return ResponseEntity.ok(shorteUrl);
    }

    @GetMapping("/{hash}")
    public void redirecionar(@PathVariable String hash, HttpServletResponse response) throws IOException{
        Optional<String> urlOriginal = linkService.getUrlOriginal(hash);
        if(urlOriginal.isPresent()){
            response.sendRedirect(urlOriginal.get());
        }else {
            response.sendError(HttpStatus.NOT_FOUND.value(),"Link nao encontado");
        }
    }
}
