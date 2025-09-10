package dBModel;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Trainer")

public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTrainer;

    private String nume;
    private String categoria;
    private String telefon;
    private String experienta;

    @ManyToOne
    @JoinColumn(name = "idSucursla")
    private Sucursala sucursala;

    @OneToMany(mappedBy = "trainer")
    private List<Cursant> cursanti;

    @ManyToMany
    @JoinTable(
            name = "TrainerMasina",
            joinColumns = @JoinColumn(name = "idTrainer"),
            inverseJoinColumns = @JoinColumn(name = "idMasina")
    )
    private List<Masina> masini;

    public String getCategoria() {
        return categoria;
    }


    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public List<Masina> getMasini() {
        return masini;
    }

    public void setMasini(List<Masina> masini) {
        this.masini = masini;
    }

    public List<Cursant> getCursanti() {
        return cursanti;
    }

    public void setCursanti(List<Cursant> cursanti) {
        this.cursanti = cursanti;
    }

    public String getExperienta() {
        return experienta;
    }

    public void setExperienta(String experienta) {
        this.experienta = experienta;
    }

    public Sucursala getSucursala() {
        return sucursala;
    }

    public void setSucursala(Sucursala sucursala) {
        this.sucursala = sucursala;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getIdTrainer() {
        return idTrainer;
    }

    public void setIdTrainer(int idTrainer) {
        this.idTrainer = idTrainer;
    }
}
