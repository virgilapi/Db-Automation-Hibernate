package dBModel;

import jakarta.persistence.*;

@Entity
@Table(name = "TrainerMasina")
public class TrainerMasina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTrainerMasina;


    @ManyToOne
    @JoinColumn(name = "trainer_id", nullable = false)
    private Trainer trainer;


    @ManyToOne
    @JoinColumn(name = "masina_id", nullable = false)
    private Masina masina;


    public TrainerMasina() {}

    public TrainerMasina(Trainer trainer, Masina masina) {
        this.trainer = trainer;
        this.masina = masina;
    }


    public int getId() {
        return idTrainerMasina;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Masina getMasina() {
        return masina;
    }

    public void setMasina(Masina masina) {
        this.masina = masina;
    }
}
