// enums/TipoPassageiro.java
package Sistema_Voo.enums;

public enum TipoPassageiro {
    COMUM(0), FREQUENTE(5), VIP(15);
    
    private double desconto;
    
    TipoPassageiro(double desconto) {
        this.desconto = desconto;
    }
    
    public double getDesconto() { return desconto; }
}