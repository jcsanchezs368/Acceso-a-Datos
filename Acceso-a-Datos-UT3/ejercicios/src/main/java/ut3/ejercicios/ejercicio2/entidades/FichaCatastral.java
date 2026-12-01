package ut3.ejercicios.ejercicio2.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "FICHA_CATASTRAL", schema = "INMOBILIARIA", check = {
        @CheckConstraint(name = "chk_valor_catastral_no_negativo", constraint = "valor_catastral >= 0")
}

)
public class FichaCatastral {

    @Id
    @Column(length = 20, columnDefinition = "CHAR(20)")
    private String referencia;

    @Column(name = "valor_catastral", precision = 12, scale = 2, nullable = false)
    private BigDecimal valorCatastral;

    @Column(name = "fecha_revision", nullable = false)
    private LocalDate fechaRevision;

    @Column(length = 500)
    private String observaciones;

    @ManyToOne
    @JoinColumn(name = "vivienda_id")
    private Vivienda vivienda;

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public BigDecimal getValorCatastral() {
        return valorCatastral;
    }

    public void setValorCatastral(BigDecimal valorCatastral) {
        this.valorCatastral = valorCatastral;
    }

    public LocalDate getFechaRevision() {
        return fechaRevision;
    }

    public void setFechaRevision(LocalDate fechaRevision) {
        this.fechaRevision = fechaRevision;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

}