package Model;

public class frangocomcatupiri extends adicionaldecorator {

    private double preco;

    public frangocomcatupiri(item_pedido itemdecorator, double preco) {
        super(itemdecorator);
        this.preco = preco;
    }

    @Override
    public String getDescricao() {
        return itemdecorator.getDescricao() + " + Frango com Catupiry";
    }

    @Override
    public double custo() {
        return itemdecorator.custo() + this.preco;
    }
}