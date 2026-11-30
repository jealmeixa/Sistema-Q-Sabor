package Model;

public class requeijao extends adicionaldecorator {

    private double preco;

    public requeijao(item_pedido itemdecorator, double preco) {
        super(itemdecorator);
        this.preco = preco;
    }

    @Override
    public String getDescricao() {
        return itemdecorator.getDescricao() + " + Requeijão";
    }

    @Override
    public double custo() {
        return itemdecorator.custo() + this.preco;
    }
}