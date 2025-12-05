package com.freq.app.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(Endpoint.PROXY_BASE)
public class ProxyController {

    @GetMapping(Endpoint.GET_ALL)
    public String getAll(HttpServletRequest request) {
        return request.getRequestURI();
    }
}
