package Model;

public class quatroqueijos extends adicionaldecorator {

    private double preco;

    public quatroqueijos(item_pedido itemdecorator, double preco) {
        super(itemdecorator);
        this.preco = preco;
    }

    @Override
    public String getDescricao() {
        return itemdecorator.getDescricao() + " + Quatro Queijos";
    }

    @Override
    public double custo() {
        return itemdecorator.custo() + this.preco;
    }
}