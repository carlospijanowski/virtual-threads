package br.com.seteideias.virtualthreads.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.ProtocolHandler;
import org.apache.coyote.AbstractProtocol;
import org.apache.tomcat.util.threads.ThreadPoolExecutor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.tomcat.TomcatWebServer;
import org.springframework.boot.web.server.WebServer;
import org.springframework.boot.web.server.context.WebServerApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TomcatThreadPoolLogger {

    private final ApplicationContext context;

    public TomcatThreadPoolLogger(ApplicationContext context) {
        this.context = context;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logThreadPoolInfo() {
        if (!(context instanceof WebServerApplicationContext webServerApplicationContext)) {
            log.info("Contexto atual nao eh WebServerApplicationContext. tipo={}", context.getClass().getName());
            return;
        }

        WebServer webServer = webServerApplicationContext.getWebServer();
        if (!(webServer instanceof TomcatWebServer tomcatWebServer)) {
            log.info("WebServer atual nao eh TomcatWebServer. tipo={}", webServer != null ? webServer.getClass().getName() : "null");
            return;
        }

        ProtocolHandler handler = tomcatWebServer.getTomcat().getConnector().getProtocolHandler();

        if (handler instanceof AbstractProtocol<?> protocol) {
            var executor = protocol.getExecutor();

            if (executor instanceof ThreadPoolExecutor threadPoolExecutor) {
                log.info("TOMCAT pool | corePoolSize={} | maxPoolSize={} | poolSize={} | activeCount={}",
                        threadPoolExecutor.getCorePoolSize(),
                        threadPoolExecutor.getMaximumPoolSize(),
                        threadPoolExecutor.getPoolSize(),
                        threadPoolExecutor.getActiveCount());
            } else {
                log.info("Executor do Tomcat encontrado, mas nao eh ThreadPoolExecutor. tipo={}",
                        executor != null ? executor.getClass().getName() : "null");
            }
        } else {
            log.info("ProtocolHandler nao eh AbstractProtocol. tipo={}", handler.getClass().getName());
        }
    }
}
