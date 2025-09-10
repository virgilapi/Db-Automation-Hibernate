package dBModel;

import jakarta.persistence.*;

@Entity
@Table(name = "Cursant")

public class Cursant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCursant;

    private String nume;
    private String prenume;
    private String varsta;
    private String telefon;

    @ManyToOne
    @JoinColumn(name = "idSucursala")
    private Sucursala sucursala;

    @ManyToOne
    @JoinColumn(name = "idTrainer")
    private Trainer trainer;

    public int getIdCursant() {
        return idCursant;
    }

    public void setIdCursant(int idCursant) {
        this.idCursant = idCursant;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getVarsta() {
        return varsta;
    }

    public void setVarsta(String varsta) {
        this.varsta = varsta;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public Sucursala getSucursala() {
        return sucursala;
    }

    public void setSucursala(Sucursala sucursala) {
        this.sucursala = sucursala;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }
}
