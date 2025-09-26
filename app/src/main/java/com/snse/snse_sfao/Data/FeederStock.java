package com.snse.snse_sfao.Data;

public class FeederStock {

    public int FeederStockID;
    public int FeederStock_FeederID;
    public int FeederStock_ArtStockID;
    public int FeederStock_Qte;


    public FeederStock(int FeederStockID, int FeederStock_FeederID, int FeederStock_ArtStockID   , int FeederStock_Qte     )
    {
        this.FeederStockID          = FeederStockID;
        this.FeederStock_FeederID  = FeederStock_FeederID;
        this.FeederStock_ArtStockID    = FeederStock_ArtStockID;
        this.FeederStock_Qte    = FeederStock_Qte;
    }




}
