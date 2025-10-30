//package com.naxe.config;
//
//import com.naxe.application.service.BaseService;
//import com.naxe.application.util.StringUtils;
//import com.naxe.application.util.UriUtils;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.hc.client5.http.classic.HttpClient;
//import org.apache.hc.client5.http.impl.classic.HttpClients;
//import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
//import org.apache.hc.core5.util.TimeValue;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.client.BufferingClientHttpRequestFactory;
//import org.springframework.http.client.ClientHttpResponse;
//import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
//import org.springframework.web.client.RestTemplate;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.nio.charset.StandardCharsets;
//import java.util.Collections;
//import java.util.Date;
//
//@Configuration
//@Slf4j
//public class RestTemplateConfig extends BaseService {
//
//    @Value("${api.call.request.timeout.milliseconds}")
//    private int apiCallRequestTimeoutMilliseconds;
//
//    @Value("${api.call.request.pool-size}")
//    private int apiCallRequestPoolSize;
//
//    @Bean
//    public RestTemplate getRestTemplate() {
//        // Tạo ConnectionManager
//        PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
//        connectionManager.setMaxTotal(apiCallRequestPoolSize);
//        connectionManager.setDefaultMaxPerRoute(apiCallRequestPoolSize);
//
//        // Tạo HttpClient mà không dùng RequestConfig.setConnectTimeout()
//        HttpClient httpClient = HttpClients.custom()
//            .setConnectionManager(connectionManager)
//            .evictIdleConnections(TimeValue.ofSeconds(30)) // optional: tự đóng connection rảnh
//            .build();
//
//        // Cấu hình timeout ở tầng Spring
//        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
//        requestFactory.setConnectionRequestTimeout(apiCallRequestTimeoutMilliseconds);
//        requestFactory.setConnectTimeout(apiCallRequestTimeoutMilliseconds);
//        requestFactory.setReadTimeout(apiCallRequestTimeoutMilliseconds);
//
//        //
//        RestTemplate restTemplate = new RestTemplate(new BufferingClientHttpRequestFactory(requestFactory));
//
//        //
//        restTemplate.setInterceptors(Collections.singletonList((request, body, execution) -> {
//            //
//            Date dateStart = new Date();
//
//            //
//            ClientHttpResponse response = execution.execute(request, body);
//            Date dateEnd = new Date();
//
//            //
//            StringBuilder str = new StringBuilder();
//            try {
//                // Request
//                str.append("\n\n[REQUEST]").append(" \n")
//                    .append("TimeStart  : ").append(dateStart).append(" \n")
//                    .append("Request to : ").append(request.getURI().getHost()).append(request.getURI().getPath()).append(" \n")
//                    .append("QueryString: ").append(StringUtils.redact(UriUtils.getQueryParams(request.getURI().getQuery()))).append(" \n")
//                    .append("Method     : ").append(request.getMethod().name()).append(" \n")
//                    .append("Header     : ").append(StringUtils.redact(request.getHeaders())).append(" \n")
//                    .append("Body       : ").append(StringUtils.redact(new String(body, StandardCharsets.UTF_8))).append(" \n")
//                    .append(" \n")
//                ;
//
//                str
//                    .append("[RESPONSE]").append(" \n")
//                    .append("TimeEnd      : ").append(dateEnd).append(" \n")
//                    .append("Duration     : ").append(dateEnd.getTime() - dateStart.getTime()).append(" \n")
//                    .append("Status code  : {}").append(response.getStatusCode()).append(" \n")
//                    .append("Headers      : {}").append(StringUtils.redact(response.getHeaders())).append(" \n");
//
//                // Response
//                StringBuilder inputStringBuilder = new StringBuilder();
//                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(response.getBody(), StandardCharsets.UTF_8));
//
//                String line = bufferedReader.readLine();
//                while (line != null) {
//                    inputStringBuilder.append(line);
//                    inputStringBuilder.append('\n');
//                    line = bufferedReader.readLine();
//                }
//
//                str.append("Response body: {}").append(StringUtils.redact(inputStringBuilder.toString())).append(" \n");
//                log.info(StringUtils.redact(str.toString()));
//            } catch (Exception ignored) {
//                log.info(StringUtils.redact(str.toString()));
//            }
//
//            //
//            return response;
//        }));
//
//        //
//        return restTemplate;
//    }
//}