package util;

import java.util.UUID;;

public class GeradorId {

    public String gerarIdUuid() {
        return UUID.randomUUID().toString();
    }
}