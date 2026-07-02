package billar_pro.reporte;

public class TicketPromedioDTO {


    private Double totalMesas;
    private Double totalFacturado;
    private Double totalConsumos;
    private Double ticketPromedio;
    private Double promedioMesa;
    private Double promedioConsumos;
    private Integer partidasCerradas;

    public Integer getPartidasCerradas() {
        return partidasCerradas;
    }

    public void setPartidasCerradas(Integer partidasCerradas) {
        this.partidasCerradas = partidasCerradas;
    }

    public Double getPromedioConsumos() {
        return promedioConsumos;
    }

    public void setPromedioConsumos(Double promedioConsumos) {
        this.promedioConsumos = promedioConsumos;
    }

    public Double getPromedioMesa() {
        return promedioMesa;
    }

    public void setPromedioMesa(Double promedioMesa) {
        this.promedioMesa = promedioMesa;
    }

    public Double getTicketPromedio() {
        return ticketPromedio;
    }

    public void setTicketPromedio(Double ticketPromedio) {
        this.ticketPromedio = ticketPromedio;
    }

    public Double getTotalConsumos() {
        return totalConsumos;
    }

    public void setTotalConsumos(Double totalConsumos) {
        this.totalConsumos = totalConsumos;
    }

    public Double getTotalFacturado() {
        return totalFacturado;
    }

    public void setTotalFacturado(Double totalFacturado) {
        this.totalFacturado = totalFacturado;
    }

    public Double getTotalMesas() {
        return totalMesas;
    }

    public void setTotalMesas(Double totalMesa) {
        this.totalMesas = totalMesa;
    }






}


