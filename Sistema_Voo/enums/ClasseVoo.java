// enums/ClasseVoo.java
package Sistema_Voo.enums;

public enum ClasseVoo {
    ECONOMICA(1.0), EXECUTIVA(2.5), PRIMEIRA(4.0);
    
    private double multiplicador;
    
    ClasseVoo(double multiplicador) {
        this.multiplicador = multiplicador;
    }
    
    public double getMultiplicador() { return multiplicador; }
}