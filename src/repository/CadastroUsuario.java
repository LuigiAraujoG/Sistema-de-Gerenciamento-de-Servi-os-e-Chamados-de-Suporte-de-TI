package repository;

import java.util.Scanner;

import estruturas.ListaDuplamenteEncadeada;
import model.Usuario;
import model.enuns.Setor;
import util.Escolher;
import util.ScannerTexto;

public class CadastroUsuario {
    Usuario usuario;
    ScannerTexto scannerTexto = new ScannerTexto();
    Escolher escolher = new Escolher();
    ListaDuplamenteEncadeada listaDuplamenteEncadeada = new ListaDuplamenteEncadeada<Usuario>();

    public void CadastrarUsuario(){
        System.out.println("\n Novo Usuário \n");
        String nome = scannerTexto.lerTextoObrigatorio("Nome completo: ");
        Setor setor = escolher.escolherEnum(Setor.class, "Selecione o setor:");
        String contato = scannerTexto.lerTextoObrigatorio("Contato (e-mail ou telefone fictício): ");

        try {
            Usuario novo = new Usuario(nome, setor, contato);
            System.out.println("Usuário cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

}
