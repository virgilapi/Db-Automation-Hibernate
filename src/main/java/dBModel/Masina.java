package dBModel;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Masina")
public class Masina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMasina;

    private String marca;
    private String model;
    private String transmisie;
    private String categoriePermis;

    @ManyToOne
    @JoinColumn(name = "idSucursala")
    private Sucursala sucursala;

    @ManyToMany(mappedBy = "masini")
    private List<Trainer> traineri;

    public int getIdMasina() {
        return idMasina;
    }

    public void setIdMasina(int idMasina) {
        this.idMasina = idMasina;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getTransmisie() {
        return transmisie;
    }

    public void setTransmisie(String transmisie) {
        this.transmisie = transmisie;
    }

    public String getCategoriePermis() {
        return categoriePermis;
    }

    public void setCategoriePermis(String categoriePermis) {
        this.categoriePermis = categoriePermis;
    }

    public Sucursala getSucursala() {
        return sucursala;
    }

    public void setSucursala(Sucursala sucursala) {
        this.sucursala = sucursala;
    }

    public List<Trainer> getTraineri() {
        return traineri;
    }

    public void setTraineri(List<Trainer> traineri) {
        this.traineri = traineri;
    }
}
