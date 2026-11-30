package Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class pedido {

    private int id_ped;
    private String cpf;
    private int quantidade;
    private Date data;
    private Double valor_total;
    private List<item_pedido> itens;

    public pedido() {
        this.itens = new ArrayList<>();
    }

    public int getId_ped() {
        return id_ped;
    }

    public void setId_ped(int id_ped) {
        this.id_ped = id_ped;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Double getValor_total() {
        return valor_total;
    }

    public void setValor_total(Double valor_total) {
        this.valor_total = valor_total;
    }

    public List<item_pedido> getItens() {
        return itens;
    }

    public void setItens(List<item_pedido> itens) {
        this.itens = itens;
    }

    public void adicionarItem(item_pedido item) {
        this.itens.add(item);
    }
}