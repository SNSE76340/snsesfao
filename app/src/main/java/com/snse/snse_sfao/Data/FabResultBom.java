package com.snse.snse_sfao.Data;

public class FabResultBom {

    public int      FabResultBomID;
    public int      FabResultBom_FabResultID;
    public int      FabResultBom_DossierID;
    public int      FabResultBom_LIGNE;
    public int      FabResultBom_ImportID;
    public int      FabResultBom_Result;
    public String   FabResultBom_ResultCommentaire;

    public FabResultBom(int FabResultBomID,
                        int FabResultBom_FabResultID,
                        int FabResultBom_DossierID,
                        int FabResultBom_LIGNE,
                        int FabResultBom_ImportID,
                        int FabResultBom_Result,
                        String FabResultBom_ResultCommentaire
                        )
        {
        this.FabResultBomID                 = FabResultBomID;
        this.FabResultBom_FabResultID       = FabResultBom_FabResultID;
        this.FabResultBom_DossierID         = FabResultBom_DossierID;
        this.FabResultBom_LIGNE             = FabResultBom_LIGNE;
        this.FabResultBom_ImportID          = FabResultBom_ImportID;
        this.FabResultBom_Result            = FabResultBom_Result;
        this.FabResultBom_ResultCommentaire = FabResultBom_ResultCommentaire;
        }
}



