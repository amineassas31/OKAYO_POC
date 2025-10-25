package org.example.okayo_poc.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Entity
@Table(name = "facture")
public class FactureEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ColumnDefault("nextval('facture_id_seq'")
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "id_client", nullable = false)
    private Integer idClient;

    @Column(name = "reference", nullable = false, length = 50)
    private String reference;

    @Column(name = "date_facturation", nullable = false)
    private LocalDate dateFacturation;

    @Column(name = "date_echeance")
    private LocalDate dateEcheance;

    @Column(name = "condition_regl")
    private String conditionRegl;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdClient() {
        return idClient;
    }

    public void setIdClient(Integer idClient) {
        this.idClient = idClient;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public LocalDate getDateFacturation() {
        return dateFacturation;
    }

    public void setDateFacturation(LocalDate dateFacturation) {
        this.dateFacturation = dateFacturation;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getConditionRegl() {
        return conditionRegl;
    }

    public void setConditionRegl(String conditionRegl) {
        this.conditionRegl = conditionRegl;
    }

}