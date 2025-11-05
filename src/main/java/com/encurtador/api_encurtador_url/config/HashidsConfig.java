package com.encurtador.api_encurtador_url.config;

import org.hashids.Hashids;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HashidsConfig {

    private final String SALT = "SENHAPARAMEUSALTQUESERAUSANDONOENCURTADORJOSUEL";
    private final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final int MIN_HASH_LENGTH = 6;

    @Bean
    public Hashids hashids(){
        return new Hashids(SALT,MIN_HASH_LENGTH,ALPHABET);
    }
}
