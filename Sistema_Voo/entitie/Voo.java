// entities/Voo.java (Final)
package Sistema_Voo.entitie;

import Sistema_Voo.enums.ClasseVoo;

public final class Voo {
    private String numero;
    private String origem;
    private String destino;
    private double precoBase;
    private ClasseVoo classe;
    private int assentos;
    
    public Voo(String numero, String origem, String destino, double precoBase, ClasseVoo classe, int assentos) {
        this.numero = numero;
        this.origem = origem;
        this.destino = destino;
        this.precoBase = precoBase;
        this.classe = classe;
        this.assentos = assentos;
    }
    
    public double reservar(Passageiro passageiro) throws Exception {
        if(assentos <= 0) throw new Exception("Voo lotado!");
        
        double preco = precoBase * classe.getMultiplicador();
        double precoFinal = passageiro.aplicarDesconto(preco);
        
        passageiro.adicionarMilhas((int) precoFinal / 10);
        assentos--;
        
        return precoFinal;
    }
    
    // Getters
    public String getNumero() { return numero; }
    public String getOrigem() { return origem; }
    public String getDestino() { return destino; }
    public int getAssentos() { return assentos; }
}