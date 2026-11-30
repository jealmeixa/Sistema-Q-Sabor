/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thais
 */
public class adicionaldecorator extends item_pedido {

    protected item_pedido itemdecorator;

    public adicionaldecorator(item_pedido itemdecorator) {
        this.itemdecorator = itemdecorator;
    }

    @Override
    public String getDescricao(){
     return itemdecorator.getDescricao();
    }
     

    @Override
    public double custo(){
        return itemdecorator.custo();
    }
}
