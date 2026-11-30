/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author thais
 */

   public class paodequeijo extends item_pedido {
    private String descricao;
    private double precobase;
    
    public paodequeijo(double precobase) {
        this.descricao = "Pão de Queijo";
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

