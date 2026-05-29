package com.espe.academiasmart.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tbl_cursos_base")
public class CursoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long codigoCurso;

    @Column(
            name = "nombre_curso",
            nullable = false,
            unique = true,
            length = 120
    )
    private String tituloCurso;

    @Column(name = "precio_usd")
    private BigDecimal costoCurso;

    @Column(name = "horas_duracion")
    private Integer duracionHoras;

    public CursoModel() {
    }

    public Long getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(Long codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getTituloCurso() {
        return tituloCurso;
    }

    public void setTituloCurso(String tituloCurso) {
        this.tituloCurso = tituloCurso;
    }

    public BigDecimal getCostoCurso() {
        return costoCurso;
    }

    public void setCostoCurso(BigDecimal costoCurso) {
        this.costoCurso = costoCurso;
    }

    public Integer getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(Integer duracionHoras) {
        this.duracionHoras = duracionHoras;
    }
}
