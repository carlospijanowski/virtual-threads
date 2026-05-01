package br.com.seteideias.virtualthreads.web;

import org.apache.coyote.AbstractProtocol;
import org.apache.coyote.ProtocolHandler;
import org.apache.tomcat.util.threads.ThreadPoolExecutor;
import org.springframework.boot.tomcat.TomcatWebServer;
import org.springframework.boot.web.server.WebServer;
import org.springframework.boot.web.server.context.WebServerApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TomcatPoolController {

    private final ApplicationContext context;

    public TomcatPoolController(ApplicationContext context) {
        this.context = context;
    }

    @GetMapping("/estudo/tomcat-pool")
    public Map<String, Object> tomcatPool() {
        if (!(context instanceof WebServerApplicationContext webServerApplicationContext)) {
            return Map.of("erro", "Contexto atual nao eh WebServerApplicationContext");
        }

        WebServer webServer = webServerApplicationContext.getWebServer();
        if (!(webServer instanceof TomcatWebServer tomcatWebServer)) {
            return Map.of("erro", "WebServer atual nao eh TomcatWebServer");
        }

        ProtocolHandler handler = tomcatWebServer.getTomcat().getConnector().getProtocolHandler();

        if (handler instanceof AbstractProtocol<?> protocol) {
            var executor = protocol.getExecutor();

            if (executor instanceof ThreadPoolExecutor pool) {
                return Map.of(
                        "corePoolSize", pool.getCorePoolSize(),
                        "maxPoolSize", pool.getMaximumPoolSize(),
                        "poolSize", pool.getPoolSize(),
                        "activeCount", pool.getActiveCount(),
                        "availableNow", pool.getPoolSize() - pool.getActiveCount(),
                        "queueSize", pool.getQueue().size()
                );
            }
        }

        return Map.of("erro", "Nao foi possivel obter o pool do Tomcat");
    }
}
