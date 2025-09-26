package com.snse.snse_sfao.Data;

public class ImportHA implements Comparable<ImportHA> {
    public int DossierID;
    public int Traiter;
    public int LIGNE;
    public String DESIGNATION;
    public String NONMONTEES;

    public int QUANTITE;
    public String BOITER;
    public String SYNTHESE;
    public String COMMENTAIRE_VERSION;



    public int ArticleID;
    public String REF_FABRICANT;
    public String FABRICANT;
    public String DESCRIPTION;
    public String FOURNISSEUR;
    public String REF_FOURNISSEUR;

    public int QTE_IMPACTEE;
    public int ACOMMANDER;
    public int QTE_AJUSTEE;
    public int QTE_LIGNE;

    public int QTE_STOCK;
    public int QTE_NECESSAIRE;
    public int QTE_REC;

    public int POLARISE;
    public String LIBRAIRIE;
    public String MONTESUR;
    public String COMMENTAIREFAB;

    public int MOQ;
    public int MULTIPLE;
    public double PX_UNITAIRE;
    public int TYPE_POSE;

    public String PtStock;



    public ImportHA(
    ) {
    }



    public ImportHA(
            int DossierID,
            int LIGNE,
            String DESIGNATION,
            String NONMONTEES,
            int QUANTITE,
            String BOITER,
            String SYNTHESE,
            String COMMENTAIRE_VERSION,

            int ArticleID,
            String REF_FABRICANT,
            String FABRICANT,
            String DESCRIPTION,
            String FOURNISSEUR,
            String REF_FOURNISSEUR,

            int QTE_IMPACTEE,
            int ACOMMANDER,


            int QTE_AJUSTEE,
            int QTE_LIGNE,

            int QTE_STOCK,
            int QTE_NECESSAIRE,
            int QTE_REC,

            int POLARISE,
            String LIBRAIRIE,
            String MONTESUR,
            String COMMENTAIREFAB,

            int Traiter,

            int MOQ,
            int MULTIPLE,
            double PX_UNITAIRE,
            int TYPE_POSE,
            String PtStock
    ) {
        this.DossierID = DossierID;
        this.LIGNE = LIGNE;
        this.DESIGNATION = DESIGNATION;
        this.NONMONTEES = NONMONTEES;
        this.QUANTITE = QUANTITE;
        this.BOITER = BOITER;
        this.SYNTHESE = SYNTHESE;
        this.COMMENTAIRE_VERSION = COMMENTAIRE_VERSION;
        this.QTE_IMPACTEE = QTE_IMPACTEE;

        this.ACOMMANDER = ACOMMANDER;


        this.QTE_AJUSTEE = QTE_AJUSTEE;
        this.QTE_LIGNE = QTE_LIGNE;


        this.QTE_STOCK = QTE_STOCK;
        this.QTE_NECESSAIRE = QTE_NECESSAIRE;
        this.QTE_REC = QTE_REC;

        this.POLARISE = POLARISE;
        this.LIBRAIRIE = LIBRAIRIE;
        this.MONTESUR = MONTESUR;
        this.COMMENTAIREFAB = COMMENTAIREFAB;

        this.ArticleID = ArticleID;
        this.REF_FABRICANT = REF_FABRICANT;
        this.FABRICANT = FABRICANT;
        this.DESCRIPTION = DESCRIPTION;
        this.FOURNISSEUR = FOURNISSEUR;
        this.REF_FOURNISSEUR = REF_FOURNISSEUR;

        this.Traiter = Traiter;

        this.MOQ = MOQ;
        this.MULTIPLE = MULTIPLE;
        this.PX_UNITAIRE = PX_UNITAIRE;
        this.TYPE_POSE = TYPE_POSE;

        this.PtStock = PtStock;

    }


    @Override
    public int compareTo(ImportHA o) {
        String w1 = this.FOURNISSEUR + "|" + this.REF_FOURNISSEUR;
        String w2 = o.FOURNISSEUR + "|" + o.REF_FOURNISSEUR;
        return  w1.compareTo(w2);

    }
}
