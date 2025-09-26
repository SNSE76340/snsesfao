package com.snse.snse_sfao.Data;

public class ArtStock {

    public int ArtStockID;
    public int ArtStock_ArticleID;
    public int ArtStock_ParamStock_TYPEID  ;
    public int ArtStock_ParamStock_TAILLEID;
    public int ArtStock_ParamStock_PASXID  ;
    public int ArtStock_ParamStock_PASYID  ;
    public int ArtStock_ParamStock_POLARITEID;
    public int ArtStock_ParamEmbID        ;
    public int ArtStock_ParamRayID        ;
    public String ArtStock_NoEmbID           ;
    public int ArtStock_Stock             ;
    public String Article_PKU           ;
    public String Article_Lib           ;


    public ArtStock(
            int ArtStockID,
            int ArtStock_ArticleID,
            int ArtStock_ParamStock_TYPEID  ,
            int ArtStock_ParamStock_TAILLEID,
            int ArtStock_ParamStock_PASXID  ,
            int ArtStock_ParamStock_PASYID  ,
            int ArtStock_ParamStock_POLARITEID,
            int ArtStock_ParamEmbID        ,
            int ArtStock_ParamRayID        ,
            String ArtStock_NoEmbID           ,
            int ArtStock_Stock,
            String Article_PKU           ,
            String Article_Lib
    ) {
        this.ArtStockID = ArtStockID;
        this.ArtStock_ArticleID = ArtStock_ArticleID;
        this.ArtStock_ParamStock_TYPEID   = ArtStock_ParamStock_TYPEID  ;
        this.ArtStock_ParamStock_TAILLEID = ArtStock_ParamStock_TAILLEID;
        this.ArtStock_ParamStock_PASXID   = ArtStock_ParamStock_PASXID  ;
        this.ArtStock_ParamStock_PASYID   = ArtStock_ParamStock_PASYID  ;
        this.ArtStock_ParamStock_POLARITEID = ArtStock_ParamStock_POLARITEID;
        this.ArtStock_ParamEmbID         = ArtStock_ParamEmbID        ;
        this.ArtStock_ParamRayID         = ArtStock_ParamRayID        ;
        this.ArtStock_NoEmbID            = ArtStock_NoEmbID           ;
        this.ArtStock_Stock              = ArtStock_Stock             ;
        this.Article_PKU                = Article_PKU             ;
        this.Article_Lib                = Article_Lib             ;

    }

}