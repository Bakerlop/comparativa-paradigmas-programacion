package ec.edu.espe.inventariohardware.dto;

import ec.edu.espe.inventariohardware.entity.Categoria;
import ec.edu.espe.inventariohardware.entity.HardwareEntity;

import java.math.BigDecimal;

public class ReporteCategoriaDTO {

    private Categoria categoria;
    private BigDecimal valorTotal;
    private BigDecimal promedioPrecio;
    private HardwareEntity equipoMasCaro;

    public ReporteCategoriaDTO() {
    }

    public ReporteCategoriaDTO(Categoria categoria, BigDecimal valorTotal,
                               BigDecimal promedioPrecio, HardwareEntity equipoMasCaro) {
        this.categoria = categoria;
        this.valorTotal = valorTotal;
        this.promedioPrecio = promedioPrecio;
        this.equipoMasCaro = equipoMasCaro;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public BigDecimal getPromedioPrecio() {
        return promedioPrecio;
    }

    public HardwareEntity getEquipoMasCaro() {
        return equipoMasCaro;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setPromedioPrecio(BigDecimal promedioPrecio) {
        this.promedioPrecio = promedioPrecio;
    }

    public void setEquipoMasCaro(HardwareEntity equipoMasCaro) {
        this.equipoMasCaro = equipoMasCaro;
    }
}