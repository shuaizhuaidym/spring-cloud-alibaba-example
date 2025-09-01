package com.dym.mall;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestTemplate;

import com.alibaba.cloud.sentinel.annotation.SentinelRestTemplate;
import com.alibaba.csp.sentinel.slots.block.BlockException;

@Configuration
public class MallConfiguration {
    @Bean
    @LoadBalanced
    @SentinelRestTemplate(blockHandler = "handleException", blockHandlerClass = ExceptionUtil.class)
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /**
     * feign client fallback configure
     * 
     * @return
     */
    @Bean
    public MallFallback mallFallback() {
        return new MallFallback();
    }

    /**
     * 熔断处理器
     */
    class ExceptionUtil {
        public static ClientHttpResponse handleException(HttpRequest request, byte[] body, ClientHttpRequestExecution execution,
                BlockException exception) {
            return new ClientHttpResponse() {

                @Override
                public InputStream getBody() throws IOException {
                    return null;
                }

                @Override
                public HttpHeaders getHeaders() {
                    return null;
                }

                @Override
                public HttpStatusCode getStatusCode() throws IOException {
                    return HttpStatusCode.valueOf(200);
                }

                @Override
                public String getStatusText() throws IOException {
                    return HttpStatus.OK.name();
                }

                @Override
                public void close() {
                    //TODO
                }};
        }
    }
}
