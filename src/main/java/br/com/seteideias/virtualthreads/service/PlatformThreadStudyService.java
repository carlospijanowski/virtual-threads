package br.com.seteideias.virtualthreads.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

@Slf4j
@Service
public class PlatformThreadStudyService {

    public List<String> executarTarefasComPoolFixo() throws InterruptedException, ExecutionException {
        ThreadFactory threadFactory = new ThreadFactory() {
            private int contador = 1;

            @Override
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("platform-pool-" + contador++);
                return thread;
            }
        };

        try (ExecutorService executor = Executors.newFixedThreadPool(2, threadFactory)) {
            List<Future<String>> futures = new ArrayList<>();

            for (int i = 1; i <= 5; i++) {
                int tarefaId = i;
                futures.add(executor.submit(() -> executarTarefaBloqueante(tarefaId)));
            }

            List<String> resultados = new ArrayList<>();
            for (Future<String> future : futures) {
                resultados.add(future.get());
            }

            return resultados;
        }
    }

    private String executarTarefaBloqueante(int tarefaId) throws InterruptedException {
        Thread thread = Thread.currentThread();
        long inicio = System.currentTimeMillis();

        log.info("INICIO tarefa pool | horario={} | tarefaId={} | threadName={} | threadClass={} | isVirtual={} | inicioMs={}",
                LocalDateTime.now(),
                tarefaId,
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual(),
                inicio);

        Thread.sleep(3000);

        long fim = System.currentTimeMillis();
        long duracao = fim - inicio;

        log.info("FIM tarefa pool    | horario={} | tarefaId={} | threadName={} | threadClass={} | isVirtual={} | fimMs={} | duracaoMs={}",
                LocalDateTime.now(),
                tarefaId,
                thread.getName(),
                thread.getClass().getName(),
                thread.isVirtual(),
                fim,
                duracao);

        return "Tarefa " + tarefaId + " finalizada na thread " + thread.getName();
    }
}