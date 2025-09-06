package com.example.jasper_demo.common;

import org.springframework.http.HttpHeaders;

public final class AlertHeaderUtil
{
    public static HttpHeaders addAlertMessageToHeader(String applicationName, String messageKey) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-" + applicationName + "-alert", messageKey);
        return headers;
    }

    public static HttpHeaders addAlertMessageToHeader(String applicationName, String messageKey, String param) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-" + applicationName + "-alert", messageKey);
        headers.add("X-" + applicationName + "-params", param);
        return headers;
    }
}
