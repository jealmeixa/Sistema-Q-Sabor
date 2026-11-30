/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author SAMSUNG
 */

public class pagamento {

    private int id_pg;
    private Date data_pagamento;
    private Double valor_total;
    private pedido ped;

    public int getId_pg() {
        return this.id_pg;
    }

    public Date getData_pagamento() {
        return this.data_pagamento;
    }

    public Double getValor_total() {
        return this.valor_total;
    }

    public pedido getPed() {
        return this.ped;
    }

    public void setId_pg(int p_id_pg) {
        this.id_pg = p_id_pg;
    }

    public void setData_pagamento(Date p_data_pagamento) {
        this.data_pagamento = p_data_pagamento;
    }

    public void setValor_total(Double p_valor_total) {
        this.valor_total = p_valor_total;
    }

    public void setPed(pedido p_ped) {
        this.ped = p_ped;
    }

}
