package com.dym.mall;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "inventory-service", fallback = MallFallback.class, configuration = MallConfiguration.class)
public interface MallService {
    @GetMapping("/storage/{goodsid}")
    public String storage(@PathVariable String goodsid);
}
