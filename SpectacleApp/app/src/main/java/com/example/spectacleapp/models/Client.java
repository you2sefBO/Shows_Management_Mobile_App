package com.example.spectacleapp.models;

public class Client {
    private Long idClt;
    private String nomClt;
    private String prenomClt;
    private String tel;
    private String email;
    private String motP;

    public Long getIdClt() {
        return idClt;
    }

    public String getNomClt() {
        return nomClt;
    }

    public String getPrenomClt() {
        return prenomClt;
    }

    public String getTel() {
        return tel;
    }

    public String getEmail() {
        return email;
    }

    public String getMotP() {
        return motP;
    }

    public void setIdClt(Long idClt) {
        this.idClt = idClt;
    }

    public void setNomClt(String nomClt) {
        this.nomClt = nomClt;
    }

    public void setPrenomClt(String prenomClt) {
        this.prenomClt = prenomClt;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMotP(String motP) {
        this.motP = motP;
    }
}

