package com.snse.snse_sfao.Data;

public class FabResult {

    public int FabResultID;
    public String FabResult_CodeOF;
    public int FabResult_ProcessID;
    public int FabResult_Type;
    public int FabResult_ProcessDetID;
    public String FabResult_CarteID;

    public int FabResult_Result;
    public String FabResult_ResultCommentaire;

    public FabResult(int FabResultID,
                     String FabResult_CodeOF,
                     int FabResult_ProcessID,
                     int FabResult_Type,
                     int FabResult_ProcessDetID,
                     String FabResult_CarteID,
                     int FabResult_Result,
                     String FabResult_ResultCommentaire)
    {
        this.FabResultID          = FabResultID;
        this.FabResult_CodeOF  = FabResult_CodeOF;
        this.FabResult_ProcessID    = FabResult_ProcessID;
        this.FabResult_Type    = FabResult_Type;
        this.FabResult_ProcessDetID    = FabResult_ProcessDetID;
        this.FabResult_CarteID    = FabResult_CarteID;
        this.FabResult_Result    = FabResult_Result;
        this.FabResult_ResultCommentaire    = FabResult_ResultCommentaire;
    }
}



