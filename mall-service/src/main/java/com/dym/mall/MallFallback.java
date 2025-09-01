package com.dym.mall;

public class MallFallback implements MallService {

    @Override
    public String storage(String goodsid) {
        String fall = "服务不可用~.";
        return fall;
    }

}
