package com.itfanyu.controller;

import com.itfanyu.assistant.xiaoYuAgent;
import com.itfanyu.bean.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "仁医小玉")
@RestController
@RequestMapping("/xiaoYu")
public class xiaoYuController {
    @Autowired
    private xiaoYuAgent xiaoYuAgent;

    @Operation(summary = "对话")
    @PostMapping(value = "/chat", produces = "text/plain;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm) {
        return xiaoYuAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }
}
