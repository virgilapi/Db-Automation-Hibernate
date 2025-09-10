package dBModel;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Sucursala")

public class Sucursala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSucursala;

    private String nume;
    private String descriere;
    private String adresa;
    private String oras;
    private String telefon;

    @OneToMany(mappedBy = "sucursala")
    private List<Trainer> traineri;

    @OneToMany(mappedBy = "sucursala")
    private List<Cursant> cursanti;

    @OneToMany(mappedBy = "sucursala")
    private List<Masina> masini;

    public int getIdSucursala() {
        return idSucursala;
    }

    public void setIdSucursala(int idSucursala) {
        this.idSucursala = idSucursala;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public List<Trainer> getTraineri() {
        return traineri;
    }

    public void setTraineri(List<Trainer> traineri) {
        this.traineri = traineri;
    }

    public List<Cursant> getCursanti() {
        return cursanti;
    }

    public void setCursanti(List<Cursant> cursanti) {
        this.cursanti = cursanti;
    }

    public List<Masina> getMasini() {
        return masini;
    }

    public void setMasini(List<Masina> masini) {
        this.masini = masini;
    }
}
