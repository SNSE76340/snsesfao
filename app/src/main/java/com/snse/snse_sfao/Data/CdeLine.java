package com.snse.snse_sfao.Data;

public class CdeLine {

    public int CdeLineID;
    public int CdeLigne_CdeHeaderID;
    public int CdeLine_Type;
    public int CdeLigne_ProduitID;
    public String CdeLigne_Nom;
    public int CdeLigne_Qte;
    public String CdeLigne_CodeOF;

    public CdeLine(
            int CdeLineID,
            int CdeLigne_CdeHeaderID,
            int CdeLine_Type,
            int CdeLigne_ProduitID,
            String CdeLigne_Nom,
            int CdeLigne_Qte,
            String CdeLigne_CodeOF
    ) {
        this.CdeLineID = CdeLineID;
        this.CdeLigne_CdeHeaderID = CdeLigne_CdeHeaderID;
        this.CdeLine_Type = CdeLine_Type;
        this.CdeLigne_ProduitID = CdeLigne_ProduitID;
        this.CdeLigne_Nom = CdeLigne_Nom;
        this.CdeLigne_Qte = CdeLigne_Qte;
        this.CdeLigne_CodeOF = CdeLigne_CodeOF;

    }

}