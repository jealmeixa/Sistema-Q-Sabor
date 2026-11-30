/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author SAMSUNG
 */
public class item_pedido {

    private int id_item;
    private String tipo;
    private int quantidade;
    private double valor_total;
    private pedido ped;

    public int getId_item() {
        return this.id_item;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public double getValor_total() {
        return this.valor_total;
    }

    public pedido getPed() {
        return this.ped;
    }

    public void setId_item(int p_id_item) {
        this.id_item = p_id_item;
    }

    public void setTipo(String p_tipo) {
        this.tipo = p_tipo;
    }

    public void setQuantidade(int p_quantidade) {
        this.quantidade = p_quantidade;
    }

    public void setValor_total(double p_valor_total) {
        this.valor_total = p_valor_total;
    }

    public void setPed(pedido p_ped) {
        this.ped = p_ped;
    }

    // Métodos Decorator
    public String getDescricao() {
        return tipo;
    }

    public double custo() {
        return valor_total;
    }

}