package com.perun.ssedemo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class SseService {


    List<SseEmitter> emitters = new CopyOnWriteArrayList<>();


    public void emit(String message){
        emitters.stream().forEach(emitter -> {
            try {
                emitter.send(message);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public  SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        return emitter;
    }
}
