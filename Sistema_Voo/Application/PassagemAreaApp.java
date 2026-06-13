// application/PassagemAereaApp.java
package Sistema_Voo.Application;

import entities.Passageiro;
import Sistema_Voo.entitie.PassageiroComum;
import Sistema_Voo.entitie.PassageiroVip;
import Sistema_Voo.entitie.Voo;
import Sistema_Voo.enums.ClasseVoo;
import java.util.ArrayList;
import java.util.Scanner;

public final class PassagemAereaApp {
    private ArrayList<Voo> voos;
    private ArrayList<Passageiro> passageiros;
    private Scanner scanner;
    
    public PassagemAereaApp() {
        voos = new ArrayList<>();
        passageiros = new ArrayList<>();
        scanner = new Scanner(System.in);
        inicializarVoos();
    }
    
    private void inicializarVoos() {
        voos.add(new Voo("LA1234", "GRU", "JFK", 2000, ClasseVoo.ECONOMICA, 10));
        voos.add(new Voo("G3201", "CGH", "GIG", 500, ClasseVoo.EXECUTIVA, 5));
        voos.add(new Voo("AA456", "GRU", "MIA", 1500, ClasseVoo.PRIMEIRA, 3));
    }
    
    public static void main(String[] args) {
        PassagemAereaApp app = new PassagemAereaApp();
        app.executar();
    }
    
    public void executar() {
        int opcao;
        do {
            System.out.println("\n--- PASSAGEM AÉREA ---");
            System.out.println("1 - Cadastrar Passageiro");
            System.out.println("2 - Listar Voos");
            System.out.println("3 - Reservar");
            System.out.println("4 - Listar Passageiros");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scanner.nextLine());
            
            switch(opcao) {
                case 1: cadastrarPassageiro(); break;
                case 2: listarVoos(); break;
                case 3: reservar(); break;
                case 4: listarPassageiros(); break;
            }
        } while(opcao != 0);
    }
    
    private void cadastrarPassageiro() {
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();
            System.out.print("Tipo (1-Comum, 2-VIP): ");
            int tipo = Integer.parseInt(scanner.nextLine());
            
            Passageiro p = (tipo == 2) ? new PassageiroVip(nome, cpf) : new PassageiroComum(nome, cpf);
            passageiros.add(p);
            System.out.println("✓ Passageiro cadastrado!");
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void listarVoos() {
        System.out.println("\n--- VOOS ---");
        for(Voo v : voos) {
            System.out.println(v.getNumero() + " - " + v.getOrigem() + " → " + v.getDestino() + 
                             " | Assentos: " + v.getAssentos());
        }
    }
    
    private void reservar() {
        try {
            System.out.print("Seu CPF: ");
            String cpf = scanner.nextLine();
            Passageiro passageiro = buscarPassageiro(cpf);
            if(passageiro == null) throw new Exception("Passageiro não encontrado!");
            
            listarVoos();
            System.out.print("Número do voo: ");
            String numVoo = scanner.nextLine();
            Voo voo = buscarVoo(numVoo);
            if(voo == null) throw new Exception("Voo não encontrado!");
            
            double preco = voo.reservar(passageiro);
            System.out.printf("✓ Reserva confirmada! Valor: R$ %.2f%n", preco);
            System.out.println("Milhas acumuladas: " + passageiro.getMilhas());
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void listarPassageiros() {
        System.out.println("\n--- PASSAGEIROS ---");
        for(Passageiro p : passageiros) {
            System.out.println(p.getNome() + " - " + p.getCpf() + " - Milhas: " + p.getMilhas());
        }
    }
    
    private Passageiro buscarPassageiro(String cpf) {
        for(Passageiro p : passageiros) {
            if(p.getCpf().equals(cpf)) return p;
        }
        return null;
    }
    
    private Voo buscarVoo(String numero) {
        for(Voo v : voos) {
            if(v.getNumero().equals(numero)) return v;
        }
        return null;
    }
}