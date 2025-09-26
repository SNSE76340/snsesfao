package com.snse.snse_sfao.Data;


public class Params {

    public int ParamID;
    public String Param;
    public String ValueText;
    public double ValueNumber;

    public Params(int ParamID,
                  String Param,
                  String ValueText,
                  double ValueNumber
                                  )
    {
        this.ParamID            = ParamID;
        this.Param       = Param;
        this.ValueText      = ValueText;
        this.ValueNumber      = ValueNumber;
    }

}

