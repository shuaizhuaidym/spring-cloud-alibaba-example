package com.dym.mall;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class MallController {

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private MallService mallService;

    @GetMapping("/rgoods/{goodsid}")
    public String rindex(@PathVariable String goodsid) {
        String rest = restTemplate.getForObject("http://inventory-service/storage/" + goodsid, String.class);
        return rest;
    }

    @GetMapping("/fgoods/{goodsid}")
    public String findex(@PathVariable String goodsid) {
        String rest = mallService.storage(goodsid);
        return rest;
    }

}
