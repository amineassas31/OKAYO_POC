package org.example.okayo_poc.controllers;

import org.example.okayo_poc.dto.FacturePostDto;
import org.example.okayo_poc.dto.ProduitDto;
import org.example.okayo_poc.entities.ElementEntity;
import org.example.okayo_poc.entities.FactureEntity;
import org.example.okayo_poc.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class FactureController {
    @Autowired
    private FactureRepository factureRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private ElementRepository elementRepository;

    @Autowired
    private TvaRepository tvaRepository;

//    cette methode retourne la liste de tout les clients
    @GetMapping("/clients")
    public ResponseEntity listeClients() {
        return new ResponseEntity(clientRepository.findAll(), HttpStatus.OK);
    }


//    cette methode retourne la liste de tous les produits
    @GetMapping("/produits")
    public ResponseEntity listeProduits() {
        return new ResponseEntity(produitRepository.findAll(), HttpStatus.OK);
    }
//   cette methode permet de creer une facture
    @PostMapping("/facture")
    public ResponseEntity createFacture(@RequestBody FacturePostDto facture) {
        FactureEntity factureEntity = new FactureEntity();
        if (!clientRepository.existsById(facture.getIdClient())) {
            return new ResponseEntity("Client not found", HttpStatus.NOT_FOUND);
        } else {
            factureEntity.setIdClient(facture.getIdClient());
            factureEntity.setReference(facture.getReference());
            factureEntity.setDateFacturation(LocalDate.now());
            factureEntity.setDateEcheance(facture.getDateEcheance());
            factureEntity.setConditionRegl(facture.getConditionRegl());
            factureRepository.save(factureEntity);
            // ici on doit ajouter les elements a la facture
            for (ProduitDto produitDto : facture.getProduits()) {
                if (!produitRepository.existsById(produitDto.getId())) {
                    return new ResponseEntity("Produit with id " + produitDto.getId() + " not found", HttpStatus.NOT_FOUND);
                } else {
                    // creation de l'element
                    var elementEntity = new org.example.okayo_poc.entities.ElementEntity();
                    elementEntity.setNom(produitRepository.findById(produitDto.getId()).get().getNom());
                    elementEntity.setQuantite(produitDto.getQuantite());
                    elementEntity.setIdFacture(factureEntity.getId());
                    elementEntity.setPrixUnitaireHt(produitRepository.findById(produitDto.getId()).get().getPrixUnitaireHt());
                    elementEntity.setTva(tvaRepository.findById(produitRepository.findById(produitDto.getId()).get().getIdTva()).get().getValeur());
                    elementRepository.save(elementEntity);
                }
            }

            return new ResponseEntity(factureEntity, HttpStatus.CREATED);
        }
    }
//   cette methode retourne une facture complete par son id
    @GetMapping("/facture/{id}")
    public ResponseEntity getFacture(@PathVariable int id) {
        // on verifie si la facture existe
        if (factureRepository.existsById(id)) {
            // on recupere la facture
            var facture = factureRepository.findById(id).get();
            // on cree le dto a retourner
            var factureGetDto = new org.example.okayo_poc.dto.FactureGetDto();
            // on remplit le dto
            factureGetDto.setReference(facture.getReference());
            factureGetDto.setDateFacturation(facture.getDateFacturation());
            factureGetDto.setDateEcheance(facture.getDateEcheance());
            factureGetDto.setConditionRegl(facture.getConditionRegl());
            factureGetDto.setClient(clientRepository.findById(facture.getIdClient()).get());
            // on recupere les elements de la facture
            List<ElementEntity> elements = new ArrayList<ElementEntity>();
            for (ElementEntity element : elementRepository.findAll()) {
                if (element.getIdFacture() == facture.getId()) {
                    elements.add(element);
                }
            }
            factureGetDto.setElements(elements);
            // on retourne le dto
            return new ResponseEntity(factureGetDto, HttpStatus.OK);
        } else {
            return new ResponseEntity("Facture not found", HttpStatus.NOT_FOUND);
        }
    }







}
