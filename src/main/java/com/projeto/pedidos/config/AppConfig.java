package com.projeto.pedidos.config;

import com.projeto.pedidos.designpatterns.singleton.MetricasSistema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    /**
     * Singleton: expõe a instância única de métricas como bean do Spring.
     */
    @Bean
    public MetricasSistema metricasSistema() {
        return MetricasSistema.INSTANCE;
    }
}
