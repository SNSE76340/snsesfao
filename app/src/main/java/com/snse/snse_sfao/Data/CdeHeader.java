package com.snse.snse_sfao.Data;

public class CdeHeader {

    public int CdeHeaderID;
    public int CdeHeader_ClientID;
    public int CdeHeader_Type;
    public String Cdeheader_Date;
    public int CdeHeader_Status;
    public String CdeHeader_Rem;
    public String Cdeheader_Livr;
    public String Cdeheader_CodeCde;

    public CdeHeader(
            int CdeHeaderID,
            int CdeHeader_ClientID,
            String Cdeheader_Date,
            int CdeHeader_Type,
            int CdeHeader_Status,
            String CdeHeader_Rem,
            String Cdeheader_Livr,
            String Cdeheader_CodeCde

    ) {
        this.CdeHeaderID = CdeHeaderID;
        this.CdeHeader_ClientID = CdeHeader_ClientID;
        this.Cdeheader_Date = Cdeheader_Date;
        this.CdeHeader_Type = CdeHeader_Type;
        this.CdeHeader_Status = CdeHeader_Status;
        this.CdeHeader_Rem = CdeHeader_Rem;
        this.Cdeheader_Livr = Cdeheader_Livr;
        this.Cdeheader_CodeCde = Cdeheader_CodeCde;
    }
}