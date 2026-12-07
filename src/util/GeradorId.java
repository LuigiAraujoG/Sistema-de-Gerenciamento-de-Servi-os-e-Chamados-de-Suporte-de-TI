package util;

import java.util.UUID;
public class GeradorId {

    public String gerarUuid() {
        return UUID.randomUUID().toString();
    }
}
