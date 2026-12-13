package com.example.petsaude.model;

/**
 * Representa um registro de vacinação animal.
 */
public class Vacina {

    private int id;
    private String nomeTutor;
    private String nomePet;
    private String microchip;
    private String nomeVacina;
    private String dataAplicacao;
    private String proximaDose;
    private String observacao;

    public Vacina() {
    }

    public Vacina(int id, String nomeTutor, String nomePet,
                  String microchip, String nomeVacina,
                  String dataAplicacao, String proximaDose,
                  String observacao) {

        this.id = id;
        this.nomeTutor = nomeTutor;
        this.nomePet = nomePet;
        this.microchip = microchip;
        this.nomeVacina = nomeVacina;
        this.dataAplicacao = dataAplicacao;
        this.proximaDose = proximaDose;
        this.observacao = observacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeTutor() {
        return nomeTutor;
    }

    public void setNomeTutor(String nomeTutor) {
        this.nomeTutor = nomeTutor;
    }

    public String getNomePet() {
        return nomePet;
    }

    public void setNomePet(String nomePet) {
        this.nomePet = nomePet;
    }

    public String getMicrochip() {
        return microchip;
    }

    public void setMicrochip(String microchip) {
        this.microchip = microchip;
    }

    public String getNomeVacina() {
        return nomeVacina;
    }

    public void setNomeVacina(String nomeVacina) {
        this.nomeVacina = nomeVacina;
    }

    public String getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(String dataAplicacao) {
        this.dataAplicacao = dataAplicacao;
    }

    public String getProximaDose() {
        return proximaDose;
    }

    public void setProximaDose(String proximaDose) {
        this.proximaDose = proximaDose;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}