package ma.projet.exo1;

import javax.persistence.*;
import java.io.Serializable;

// Using a composite key logic
@Entity
public class LigneCommandeProduit {

    @EmbeddedId
    private LigneCommandeProduitId id;

    @ManyToOne
    @JoinColumn(name = "produit_id", insertable = false, updatable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "commande_id", insertable = false, updatable = false)
    private Commande commande;

    private int quantite;

    public LigneCommandeProduit() {
    }

    public LigneCommandeProduit(Produit produit, Commande commande, int quantite) {
        this.id = new LigneCommandeProduitId(produit.getId(), commande.getId());
        this.produit = produit;
        this.commande = commande;
        this.quantite = quantite;
    }

    public LigneCommandeProduitId getId() {
        return id;
    }

    public void setId(LigneCommandeProduitId id) {
        this.id = id;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}

@Embeddable
public class LigneCommandeProduitId implements Serializable {
    @Column(name = "produit_id")
    private int produitId;

    @Column(name = "commande_id")
    private int commandeId;

    public LigneCommandeProduitId() {
    }

    public LigneCommandeProduitId(int produitId, int commandeId) {
        this.produitId = produitId;
        this.commandeId = commandeId;
    }

    // Getters, Setters, Equals, HashCode
    public int getProduitId() {
        return produitId;
    }

    public void setProduitId(int produitId) {
        this.produitId = produitId;
    }

    public int getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(int commandeId) {
        this.commandeId = commandeId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        LigneCommandeProduitId that = (LigneCommandeProduitId) o;
        return produitId == that.produitId && commandeId == that.commandeId;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(produitId, commandeId);
    }
}
