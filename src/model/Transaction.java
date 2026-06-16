package model;
import java.time.LocalDateTime;

public class Transaction {
    private int id;
    private String reference;
    private String type;
    private double montant;
    private double bonus;
    private LocalDateTime date;

    private int clientId;
    private int agentId;

    public Transaction() {
    }

    public Transaction(String reference,
                       String type,
                       double montant,
                       double bonus,
                       int clientId,
                       int agentId) {

        this.reference = reference;
        this.type = type;
        this.montant = montant;
        this.bonus = bonus;
        this.clientId = clientId;
        this.agentId = agentId;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }


    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }


    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }


    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }


    public int getAgentId() {
        return agentId;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }
}
