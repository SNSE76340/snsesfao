package com.snse.snse_sfao.Data;

public class Dossier {

    public int DossierID;
    public String Dossier_Ref;
    public String Dossier_Libelle;
    public String Dossier_Variant;
    public int Dossier_Qte;
    public int Col1;
    public int Col2;
    public int Col3;
    public int Col4;
    public int Col5;
    public int Col6;
    public int Col7;
    public int Col8;
    public int Status;



    public Dossier(
    ) {
    }



    public Dossier(
            int DossierID,
            String Dossier_Ref,
            String Dossier_Libelle,
            String Dossier_Variant,
            int Dossier_Qte,
            int Col1,
            int Col2,
            int Col3,
            int Col4,
            int Col5,
            int Col6,
            int Col7,
            int Col8,
            int Status
    ) {
        this.DossierID = DossierID;
        this.Dossier_Ref = Dossier_Ref;
        this.Dossier_Libelle = Dossier_Libelle;
        this.Dossier_Variant = Dossier_Variant;
        this.Dossier_Qte = Dossier_Qte;
        this.Col1 = Col1;
        this.Col2 = Col2;
        this.Col3 = Col3;
        this.Col4 = Col4;
        this.Col5 = Col5;
        this.Col6 = Col6;
        this.Col7 = Col7;
        this.Col8 = Col8;
        this.Status = Status;
    }


}

/*
    CREATE TABLE `Dossiers` (
        `DossierID` int(11) NOT NULL,
        `Dossier_Ref` varchar(256) NOT NULL,
        `Dossier_Libelle` varchar(256) NOT NULL,
        `Dossier_Variant` varchar(256) NOT NULL
        `Dossier_Qte` int(11) NOT NULL,
        ) ENGINE=MyISAM DEFAULT CHARSET=latin1;
*/
