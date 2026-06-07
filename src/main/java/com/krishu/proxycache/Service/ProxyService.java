package com.krishu.proxycache.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProxyService {
    private final RestTemplate template=new RestTemplate();
    @Value("${proxy.origin}")
    private String original_url;

    public ResponseEntity<String> forward(String path){
        String url= original_url +path;
        return template.exchange(url, HttpMethod.GET,null,String.class);
    }
}
