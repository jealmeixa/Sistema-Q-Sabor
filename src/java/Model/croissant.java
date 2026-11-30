/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thais
 */
public class croissant extends item_pedido {
    private String descricao;
    private double precobase;
    
    public croissant(double precobase) {
        this.descricao = "Croissant";
        this.precobase = precobase;
    }
    
    @Override
    public String getDescricao(){
        return descricao;
    }
    
    @Override 
    public double custo(){
        return precobase;
    }
}
