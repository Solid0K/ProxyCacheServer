package com.krishu.proxycache.Controller;

import com.krishu.proxycache.Model.Cache;
import com.krishu.proxycache.Service.CacheService;
import com.krishu.proxycache.Service.ProxyService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpHeaders;

@RestController
public class ProxyController {
    private final ProxyService proxyService;
    private final CacheService cacheService;

    public ProxyController(ProxyService proxyService, CacheService cacheService) {
        this.proxyService = proxyService;
        this.cacheService = cacheService;
    }

    @GetMapping({"/", "/{*path}"})
    public ResponseEntity<String> getData(HttpServletRequest request){
        String path=request.getRequestURI();
        if(request.getQueryString() != null){
            path += "?" + request.getQueryString();
        }
        Cache cache=cacheService.get(path);
        if(cache!=null){
            HttpHeaders header=new HttpHeaders(cache.getHeaders());
            header.add("X-Cache","HIT");
            return new ResponseEntity<>(cache.getData(),header, HttpStatus.valueOf(cache.getStatusCode()));
        }
        ResponseEntity<String> response=proxyService.forward(path);
        HttpHeaders header2=new HttpHeaders(response.getHeaders());
        header2.add("X-Cache","MISS");
        cacheService.put(path,new Cache(response.getStatusCode().value(),response.getBody(),response.getHeaders()));
        return new ResponseEntity<>(response.getBody(),header2,response.getStatusCode());
    }

    @DeleteMapping("/delete")
    public void ClearCache(){
        cacheService.clear();
    }
}
