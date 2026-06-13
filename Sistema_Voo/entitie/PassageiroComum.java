// entities/PassageiroComum.java (Final)
package Sistema_Voo.entitie;

import Sistema_Voo.enums.TipoPassageiro;

public final class PassageiroComum extends Passageiro {
    public PassageiroComum(String nome, String cpf) {
        super(nome, cpf, TipoPassageiro.COMUM);
    }
    
    @Override
    public void adicionarMilhas(int milhas) {
        this.milhas += milhas;
    }
}