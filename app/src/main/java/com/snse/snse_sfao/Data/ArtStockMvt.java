package com.snse.snse_sfao.Data;

public class ArtStockMvt {

    public int ArtStockMvtID;
    public int ArtStockMvt_ArtStockID;
    public int ArtStockMvt_ParamStock_TYPEMVTID  ;
    public String ArtStockMvt_Origine;
    public String ArtStockMvt_Date  ;
    public String ArtStockMvt_Libelle  ;
    public int ArtStockMvt_Qte;


    public ArtStockMvt(
            int     ArtStockMvtID,
            int     ArtStockMvt_ArtStockID,
            int     ArtStockMvt_ParamStock_TYPEMVTID,
            String  ArtStockMvt_Origine,
            String     ArtStockMvt_Date,
            String  ArtStockMvt_Libelle,
            int     ArtStockMvt_Qte
    ) {
        this.ArtStockMvtID                      = ArtStockMvtID;
        this.ArtStockMvt_ArtStockID             = ArtStockMvt_ArtStockID;
        this.ArtStockMvt_ParamStock_TYPEMVTID   = ArtStockMvt_ParamStock_TYPEMVTID;
        this.ArtStockMvt_Origine                = ArtStockMvt_Origine;
        this.ArtStockMvt_Date                   = ArtStockMvt_Date;
        this.ArtStockMvt_Libelle                = ArtStockMvt_Libelle;
        this.ArtStockMvt_Qte                    = ArtStockMvt_Qte;
    }

}
