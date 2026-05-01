package br.com.seteideias.virtualthreads.web;

import br.com.seteideias.virtualthreads.service.PlatformThreadStudyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Slf4j
@RestController
public class ThreadStudyController {

    private final PlatformThreadStudyService platformThreadStudyService;

    public ThreadStudyController(PlatformThreadStudyService platformThreadStudyService) {
        this.platformThreadStudyService = platformThreadStudyService;
    }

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

    @GetMapping("/estudo/thread-bloqueante")
    public String threadBloqueante() throws InterruptedException {
        Thread thread = Thread.currentThread();
        long inicio = System.currentTimeMillis();

        log.info("INICIO bloqueante | horario={} | threadName={} | threadClass={} | isVirtual={} | inicioMs={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual(),
                inicio);

        Thread.sleep(5000);

        long fim = System.currentTimeMillis();
        long duracao = fim - inicio;

        log.info("FIM bloqueante    | horario={} | threadName={} | threadClass={} | isVirtual={} | fimMs={} | duracaoMs={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual(),
                fim,
                duracao);

        return "Fim do processamento bloqueante. Thread=" + thread.getName() + ", virtual=" + thread.isVirtual();
    }

    @GetMapping("/estudo/platform-pool")
    public List<String> platformPool() throws ExecutionException, InterruptedException {
        Thread thread = Thread.currentThread();

        log.info("INICIO endpoint platform-pool | horario={} | threadName={} | threadClass={} | isVirtual={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual());

        List<String> resultado = platformThreadStudyService.executarTarefasComPoolFixo();

        log.info("FIM endpoint platform-pool    | horario={} | threadName={} | threadClass={} | isVirtual={}",
                LocalDateTime.now(),
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual());

        return resultado;
    }
}