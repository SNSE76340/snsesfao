package com.snse.snse_sfao.Data;

public class dProcess {

    public int ProcessID;
    public int Process_DossierID;
    public int Process_Ordre;
    public String Process_Nom;
    public String Process_Commentaire;
    public int Process_Result;


    public dProcess(int ProcessID,
                    int Process_DossierID,
                    int Process_Ordre,
                    String Process_Nom,
                    String Process_Commentaire,
                    int Process_Result
    )
    {
        this.ProcessID              = ProcessID;
        this.Process_DossierID        = Process_DossierID;
        this.Process_Ordre          = Process_Ordre;
        this.Process_Nom            = Process_Nom;
        this.Process_Commentaire    = Process_Commentaire;
        this.Process_Result         = Process_Result;
    }

}

