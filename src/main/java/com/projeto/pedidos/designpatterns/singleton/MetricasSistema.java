package com.projeto.pedidos.designpatterns.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Singleton: gerenciamento de instâncias compartilhadas.
 * Garante que haja apenas um registro de contadores/métricas do sistema.
 */
public enum MetricasSistema {

    INSTANCE;

    private final Map<String, Long> contadores = new HashMap<>();

    public void incrementar(String chave) {
        contadores.merge(chave, 1L, Long::sum);
    }

    public Long get(String chave) {
        return contadores.getOrDefault(chave, 0L);
    }

    public Map<String, Long> getTodas() {
        return Map.copyOf(contadores);
    }

    public void resetar() {
        contadores.clear();
    }
}
