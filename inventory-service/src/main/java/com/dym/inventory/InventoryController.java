package com.dym.inventory;

import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {
    Logger logger=LoggerFactory.getLogger(getClass());
    
    public InventoryController() {
        super();
    }
    
    public void init() {
        logger.info(getClass().getCanonicalName()+" initialized.");
    }

    @GetMapping("/storage/{goodsid}")
    public String queryStorage(@PathVariable String goodsid) {
        int store = ThreadLocalRandom.current().nextInt(1, 1988);
        return "<"+goodsid + ">[商品名称]:保温杯 [库存]:" + store;
    }

}
