package Model;

public class presuntoequeijo extends adicionaldecorator {

    private double preco;

    public presuntoequeijo(item_pedido itemdecorator, double preco) {
        super(itemdecorator);
        this.preco = preco;
    }

    @Override
    public String getDescricao() {
        return itemdecorator.getDescricao() + " + Presunto e Queijo";
    }

    @Override
    public double custo() {
        return itemdecorator.custo() + this.preco;
    }
}