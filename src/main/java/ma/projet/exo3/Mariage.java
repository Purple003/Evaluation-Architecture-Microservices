package ma.projet.exo3;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

// Using EmbeddedId implies composite key. But for "Mariage history" with multiple marriages, 
// using simple @Id is easier. I will use @Embeddable key logic for strict "Association Class" 
// if I want to enforce correctness with diagram (Diagram has Mariage dotted line).
// However, the Diagram doesn't show ID field on Mariage. 
// Standard practice: EmbeddedId(HommeId, FemmeId, DateDebut).
// BUT I will stick to @Id (Surrogate) for simplicity in CRUD unless composite required.
// Actually, creating a surrogate ID allows easier tracking of "Mariage 1", "Mariage 2".
// I'll use @Id with @ManyToOne.
@Entity
public class Mariage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; // Surrogate, easier.

    @ManyToOne
    @JoinColumn(name = "homme_id")
    private Homme homme;

    @ManyToOne
    @JoinColumn(name = "femme_id")
    private Femme femme;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Temporal(TemporalType.DATE)
    private Date dateFin;

    private int nbrEnfant;

    public Mariage() {
    }

    public Mariage(Homme homme, Femme femme, Date dateDebut, Date dateFin, int nbrEnfant) {
        this.homme = homme;
        this.femme = femme;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Homme getHomme() {
        return homme;
    }

    public void setHomme(Homme homme) {
        this.homme = homme;
    }

    public Femme getFemme() {
        return femme;
    }

    public void setFemme(Femme femme) {
        this.femme = femme;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbrEnfant() {
        return nbrEnfant;
    }

    public void setNbrEnfant(int nbrEnfant) {
        this.nbrEnfant = nbrEnfant;
    }
}
