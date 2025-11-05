package com.encurtador.api_encurtador_url.service;

import com.encurtador.api_encurtador_url.domain.Link;
import com.encurtador.api_encurtador_url.repository.LinkRepository;
import org.hashids.Hashids;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LinkService {

    @Autowired
    private LinkRepository linkRepository;

    @Autowired
    private Hashids hashids;

    //criar um novo link
    public String shortenUrl(String urlOriginal){
        Link link = new Link(urlOriginal);
        Link linkSave = linkRepository.save(link);
        return hashids.encode(linkSave.getId());
    }

    //Obten a url apartir de uma hash
    public Optional<String> getUrlOriginal(String hash){
        long[] ids = hashids.decode(hash);
        if (ids == null || ids.length == 0){
            return Optional.empty();
        }
        Optional<Link> link = linkRepository.findById(ids[0]);
        return link.map(Link::getUrlOriginal);
    }
}
