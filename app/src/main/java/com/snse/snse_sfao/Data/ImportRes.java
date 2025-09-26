package com.snse.snse_sfao.Data;

public class ImportRes {
    public int ImportID;
    public int DossierID;
    public int CROSS_ID;
    public int LIGNE;

    public double PANDP_FINAL_X;
    public double PANDP_FINAL_Y;
    public double PANDP_FINAL_R;
    public String LIBRAIRIE;
    public String NOM_COMPOSANT;
    public double BOM_FINAL_QTTE;

    public String BOM_FINAL_AUTRE_1;
    public String BOM_FINAL_AUTRE_2;
    public String BOM_FINAL_AUTRE_3;
    public String BOM_FINAL_AUTRE_4;
    public String BOM_FINAL_AUTRE_5;
    public String BOM_FINAL_AUTRE_6;
    public String BOM_FINAL_AUTRE_7;
    public String BOM_FINAL_AUTRE_8;
    public String BOM_FINAL_AUTRE_9;

    public String PANDP_FINAL_AUTRE_1;
    public String PANDP_FINAL_AUTRE_2;
    public String PANDP_FINAL_AUTRE_3;
    public String PANDP_FINAL_AUTRE_4;
    public String PANDP_FINAL_AUTRE_5;
    public String PANDP_FINAL_AUTRE_6;
    public String PANDP_FINAL_AUTRE_7;
    public String PANDP_FINAL_AUTRE_8;
    public String PANDP_FINAL_AUTRE_9;


    public String CROSS_ERREUR;
    public String CROSS_EXPORT;
    public int CROSS_MONTER;
    public String CROSS_T_P;

    public String BOITER;
    public String SYNTHESE;
    public String COMMENTAIRE_VERSION;
    public int      FabResultBom_Result;
    public String   FabResultBom_ResultCommentaire;

    public ImportRes(
    ) {
    }



    public ImportRes(
            int ImportID,
            int DossierID,
            int CROSS_ID,
            double PANDP_FINAL_X,
            double PANDP_FINAL_Y,
            double PANDP_FINAL_R,
            int LIGNE,
            String LIBRAIRIE,
            String NOM_COMPOSANT,
            double BOM_FINAL_QTTE,

            String BOM_FINAL_AUTRE_1,
            String BOM_FINAL_AUTRE_2,
            String BOM_FINAL_AUTRE_3,
            String BOM_FINAL_AUTRE_4,
            String BOM_FINAL_AUTRE_5,
            String BOM_FINAL_AUTRE_6,
            String BOM_FINAL_AUTRE_7,
            String BOM_FINAL_AUTRE_8,
            String BOM_FINAL_AUTRE_9,

            String PANDP_FINAL_AUTRE_1,
            String PANDP_FINAL_AUTRE_2,
            String PANDP_FINAL_AUTRE_3,
            String PANDP_FINAL_AUTRE_4,
            String PANDP_FINAL_AUTRE_5,
            String PANDP_FINAL_AUTRE_6,
            String PANDP_FINAL_AUTRE_7,
            String PANDP_FINAL_AUTRE_8,
            String PANDP_FINAL_AUTRE_9,

            String CROSS_ERREUR,
            String CROSS_EXPORT,
            int CROSS_MONTER,
            String CROSS_T_P,

            String BOITER,
            String SYNTHESE,
            String COMMENTAIRE_VERSION,
            int FabResultBom_Result,
            String FabResultBom_ResultCommentaire
    )
    {
        this.ImportID = ImportID;
        this.DossierID = DossierID;
        this.CROSS_ID = CROSS_ID;
        this.LIGNE = LIGNE;
        this.PANDP_FINAL_X = PANDP_FINAL_X;
        this.PANDP_FINAL_Y = PANDP_FINAL_Y;
        this.PANDP_FINAL_R = PANDP_FINAL_R;
        this.LIBRAIRIE = LIBRAIRIE;
        this.NOM_COMPOSANT = NOM_COMPOSANT;
        this.BOM_FINAL_QTTE = BOM_FINAL_QTTE;

        this.BOM_FINAL_AUTRE_1 = BOM_FINAL_AUTRE_1;
        this.BOM_FINAL_AUTRE_2 = BOM_FINAL_AUTRE_2;
        this.BOM_FINAL_AUTRE_3 = BOM_FINAL_AUTRE_3;
        this.BOM_FINAL_AUTRE_4 = BOM_FINAL_AUTRE_4;
        this.BOM_FINAL_AUTRE_5 = BOM_FINAL_AUTRE_5;
        this.BOM_FINAL_AUTRE_6 = BOM_FINAL_AUTRE_6;
        this.BOM_FINAL_AUTRE_7 = BOM_FINAL_AUTRE_7;
        this.BOM_FINAL_AUTRE_8 = BOM_FINAL_AUTRE_8;
        this.BOM_FINAL_AUTRE_9 = BOM_FINAL_AUTRE_9;

        this.PANDP_FINAL_AUTRE_1 = PANDP_FINAL_AUTRE_1;
        this.PANDP_FINAL_AUTRE_2 = PANDP_FINAL_AUTRE_2;
        this.PANDP_FINAL_AUTRE_3 = PANDP_FINAL_AUTRE_3;
        this.PANDP_FINAL_AUTRE_4 = PANDP_FINAL_AUTRE_4;
        this.PANDP_FINAL_AUTRE_5 = PANDP_FINAL_AUTRE_5;
        this.PANDP_FINAL_AUTRE_6 = PANDP_FINAL_AUTRE_6;
        this.PANDP_FINAL_AUTRE_7 = PANDP_FINAL_AUTRE_7;
        this.PANDP_FINAL_AUTRE_8 = PANDP_FINAL_AUTRE_8;
        this.PANDP_FINAL_AUTRE_9 = PANDP_FINAL_AUTRE_9;

        this.CROSS_ERREUR = CROSS_ERREUR;
        this.CROSS_EXPORT = CROSS_EXPORT;
        this.CROSS_MONTER = CROSS_MONTER;
        this.CROSS_T_P = CROSS_T_P;

        this.BOITER = BOITER;
        this.SYNTHESE = SYNTHESE;
        this.COMMENTAIRE_VERSION = COMMENTAIRE_VERSION;
        this.FabResultBom_Result            = FabResultBom_Result;
        this.FabResultBom_ResultCommentaire = FabResultBom_ResultCommentaire;




    }



}