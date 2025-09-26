package com.snse.snse_sfao.Data;

public class ArtFourn {

    public int ArtFournID;
    public int ArtFourn_ArticleID;
    public int ArtFourn_FournisseurID;
    public String ArtFourn_Ref;
    public String ArtFourn_Docs;
    public String ArtFourn_Tarifs;
    public int ArtFourn_Stock;
    public int ArtFourn_Moq;

    public ArtFourn(
            int ArtFournID,
            int ArtFourn_ArticleID,
            int ArtFourn_FournisseurID,
            String ArtFourn_Ref,
            String ArtFourn_Docs,
            String ArtFourn_Tarifs,
            int ArtFourn_Stock,
            int ArtFourn_Moq

    ) {
        this.ArtFournID = ArtFournID;
        this.ArtFourn_ArticleID = ArtFourn_ArticleID;
        this.ArtFourn_FournisseurID = ArtFourn_FournisseurID;
        this.ArtFourn_Ref = ArtFourn_Ref;
        this.ArtFourn_Docs = ArtFourn_Docs;
        this.ArtFourn_Tarifs = ArtFourn_Tarifs;
        this.ArtFourn_Stock = ArtFourn_Stock;
        this.ArtFourn_Moq = ArtFourn_Moq;
    }

}

