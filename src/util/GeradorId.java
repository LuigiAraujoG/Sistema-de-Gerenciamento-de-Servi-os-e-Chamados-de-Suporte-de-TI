package util;

import java.util.concurrent.atomic.AtomicLong;

public class GeradorId {
    private final AtomicLong contador = new AtomicLong(0);

    public long gerarProximoId() {
        return contador.incrementAndGet();
    }
}
