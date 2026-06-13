// entities/PassageiroVip.java (Final)
package Sistema_Voo.entitie;

import Sistema_Voo.enums.TipoPassageiro;

public final class PassageiroVip extends Passageiro {
    public PassageiroVip(String nome, String cpf) {
        super(nome, cpf, TipoPassageiro.VIP);
    }
    
    @Override
    public void adicionarMilhas(int milhas) {
        this.milhas += milhas * 2; // VIP ganha dobro de milhas
    }
}