package com.snse.snse_sfao.Data;

public class Fournisseur {

    public int FournisseurID;
    public String Fournisseur_Nom;
    public String Fournisseur_Address;
    public String Fournisseur_Tel;
    public String Fournisseur_Mail;
    public String Fournisseur_Rem;
    public String Fournisseur_URL;
    public String Fournisseur_OPUid;


    public Fournisseur(
            int FournisseurID,
            String Fournisseur_Nom,
            String Fournisseur_Address,
            String Fournisseur_Tel,
            String Fournisseur_Mail,
            String Fournisseur_Rem,
            String Fournisseur_URL,
            String Fournisseur_OPUid
            ) {
        this.FournisseurID = FournisseurID;
        this.Fournisseur_Address = Fournisseur_Address;
        this.Fournisseur_Nom = Fournisseur_Nom;
        this.Fournisseur_Tel = Fournisseur_Tel;
        this.Fournisseur_Mail = Fournisseur_Mail;
        this.Fournisseur_Rem = Fournisseur_Rem;
        this.Fournisseur_URL = Fournisseur_URL;
        this.Fournisseur_OPUid = Fournisseur_OPUid;
    }

}

