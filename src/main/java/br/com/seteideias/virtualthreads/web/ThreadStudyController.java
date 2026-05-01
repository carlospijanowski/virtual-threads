package br.com.seteideias.virtualthreads.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
public class ThreadStudyController {

    @GetMapping("/estudo/thread-basica")
    public String threadBasica() {
        Thread thread = Thread.currentThread();

        log.info("INICIO request | horario={} | threadName={} | threadClass={} | isVirtual={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual());

        String resposta = "Thread atual: " + thread.getName() + " | virtual=" + thread.isVirtual();

        log.info("FIM request    | horario={} | threadName={} | threadClass={} | isVirtual={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual());

        return resposta;
    }
}