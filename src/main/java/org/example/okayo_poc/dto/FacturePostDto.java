package org.example.okayo_poc.dto;
import java.time.LocalDate;
import java.util.List;

public class FacturePostDto {
    private Integer idClient;
    private String reference;
    private LocalDate dateEcheance;
    private String conditionRegl;
    private List<ProduitDto> produits;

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

    public List<ProduitDto> getProduits() {
        return produits;
    }

    public void setProduits(List<ProduitDto> produits) {
        this.produits = produits;
    }
}
