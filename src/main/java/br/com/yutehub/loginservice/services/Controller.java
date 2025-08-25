package br.com.yutehub.loginservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/login")
public class Controller {
    @Autowired
    private Producer producer;

    @GetMapping("/{login}")
    public String login(@PathVariable String login) {
        producer.sendMessage(login);
        return "OK";
    }
}
