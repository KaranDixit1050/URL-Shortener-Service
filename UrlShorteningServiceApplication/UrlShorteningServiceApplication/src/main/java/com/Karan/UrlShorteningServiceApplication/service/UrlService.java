package com.Karan.UrlShorteningServiceApplication.service;


import com.Karan.UrlShorteningServiceApplication.model.Url;
import com.Karan.UrlShorteningServiceApplication.model.UrlDto;
import org.springframework.stereotype.Service;

@Service
public interface UrlService {

    public Url generateShortLink(UrlDto urlDto);
    public Url persistShortLink(Url url);
    public Url getEncodedUrl(String url);
    public void deleteShortLink(Url url);

}
