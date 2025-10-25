package org.example.okayo_poc.dto;
import org.example.okayo_poc.entities.ClientEntity;
import org.example.okayo_poc.entities.ElementEntity;

import java.time.LocalDate;
import java.util.List;

public class FactureGetDto {
    private String reference;
    private LocalDate dateFacturation;
    private LocalDate dateEcheance;
    private String conditionRegl;
    private ClientEntity client;
    private List<ElementEntity> elements;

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

    public ClientEntity getClient() {
        return client;
    }

    public void setClient(ClientEntity client) {
        this.client = client;
    }

    public List<ElementEntity> getElements() {
        return elements;
    }

    public void setElements(List<ElementEntity> elements) {
        this.elements = elements;
    }
}
