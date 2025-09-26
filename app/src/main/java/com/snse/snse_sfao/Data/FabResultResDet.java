package com.snse.snse_sfao.Data;

public class FabResultResDet {

    public int ProcessID;
    public String Fab_CarteID;
    public String Type;
    public int DetID;
    
    public String Texte;
    public String Nom;
    public String com;
    public String Fic;

    public String Ques;
    public String R1;
    public String R2;
    public String R3;
    public String R4;
    public String R5;

    public int row;
    public int col;



    public FabResultResDet(
           int      ProcessID   ,
           String   Fab_CarteID ,
           String   Type        ,
           int      DetID       ,
           String   Texte       ,
           String   Nom         ,
           String   com         ,
           String   Fic         ,
           String   Ques        ,
           String   R1          ,
           String   R2          ,
           String   R3          ,
           String   R4          ,
           String   R5          ,
           int      row         ,
           int      col
    )
    {
        this.ProcessID     = ProcessID  ;
        this.Fab_CarteID   = Fab_CarteID;
        this.Type          = Type       ;
        this.DetID         = DetID      ;
        this.Texte         = Texte      ;
        this.Nom           = Nom        ;
        this.com           = com        ;
        this.Fic           = Fic        ;
        this.Ques          = Ques       ;
        this.R1            = R1         ;
        this.R2            = R2         ;
        this.R3            = R3         ;
        this.R4            = R4         ;
        this.R5            = R5         ;
        this.row           = row        ;
        this.col           = col;











    }
}



/*

SELECT Process.ProcessID, Fab.Fab_CarteID, 'T' as Type, ProcessTextID as DetID, ProcessText_Texte as Texte, "" as Nom, "" as com, "" as Fic,"" as Ques, "" as R1, "" as R2, "" as R3, "" as R4, "" as R5,ProcessText_Row as row, ProcessText_Col as col FROM Fab, Process, ProcessText where ProcessText_ProcessID = Process.ProcessID AND Process_DossierID = 1
union
        SELECT Process.ProcessID, Fab.Fab_CarteID, 'D' as Type, ProcessDocID as DetID, "" as Texte, ProcessDoc_Nom as nom, ProcessDoc_Commentaire as com, ProcessDoc_Fichier as fic,"" as Ques, "" as R1, "" as R2, "" as R3, "" as R4, "" as R5, ProcessDoc_Row as row, ProcessDoc_Col as col FROM Fab, Process, ProcessDoc where ProcessDoc_ProcessID = Process.ProcessID AND Process_DossierID = 1
union
        SELECT Process.ProcessID, Fab.Fab_CarteID, 'Q' as Type, ProcessQR_ProcessID as DetID, "" as Texte, "" as Nom, "" as com, "" as Fic, ProcessQR_Question as Ques, ProcessQR_R1 as R1 , ProcessQR_R2 as R2 , ProcessQR_R3 as R3, ProcessQR_R4 as R4, ProcessQR_R5 as R5, ProcessQR_Row as row, ProcessQR_Col as col FROM Fab, Process, ProcessQR where ProcessQR_ProcessID = Process.ProcessID AND Process_DossierID = 1

SELECT Process_DossierID, Process.ProcessID, Fab.Fab_CarteID, 'T' as Type, ProcessTextID as DetID FROM Fab, Process, ProcessText where ProcessText_ProcessID = Process.ProcessID AND Process_DossierID = 1
union
        SELECT Process_DossierID, Process.ProcessID, Fab.Fab_CarteID, 'D' as Type, ProcessDocID as DetID FROM Fab, Process, ProcessDoc where ProcessDoc_ProcessID = Process.ProcessID AND Process_DossierID = 1
union
        SELECT Process_DossierID, Process.ProcessID, Fab.Fab_CarteID, 'Q' as Type, ProcessQR_ProcessID as DetID FROM Fab, Process, ProcessQR where ProcessQR_ProcessID = Process.ProcessID AND Process_DossierID = 1



insert into FabResult (FabResult_DossierID,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
SELECT (DID,PID,Type,DetID,CarteID) from
(
SELECT Process_DossierID as DID, ProcessID as PID, 1 as Type, ProcessTextID as DetID , Fab_CarteID as CarteID FROM Fab as f1, Process as p1, ProcessText as t1 where ProcessText_ProcessID = ProcessID AND Process_DossierID = 1
UNION
SELECT Process_DossierID as DID, ProcessID as PID, 2 as Type, ProcessDocID as DetID, Fab_CarteID as CarteID FROM Fab as f2, Process as p2, ProcessDoc as t2 where ProcessDoc_ProcessID = ProcessID AND Process_DossierID = 1
UNION
SELECT Process_DossierID as DID, ProcessID as PID, 3 as Type, ProcessQR_ProcessID as DetID, Fab_CarteID as CarteID FROM Fab as f3, Process as p3, ProcessQR as t3 where ProcessQR_ProcessID = ProcessID AND Process_DossierID = 1    )


insert into FabResult (FabResult_DossierID,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
SELECT Process_DossierID as DID, ProcessID as PID, 1 as Type, ProcessTextID as DetID , Fab_CarteID as CarteID FROM Fab as f1, Process as p1, ProcessText as t1 where ProcessText_ProcessID = ProcessID AND Process_DossierID = 1

insert into FabResult (FabResult_DossierID,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
SELECT Process_DossierID as DID, ProcessID as PID, 2 as Type, ProcessDocID as DetID, Fab_CarteID as CarteID FROM Fab as f2, Process as p2, ProcessDoc as t2 where ProcessDoc_ProcessID = ProcessID AND Process_DossierID = 1

insert into FabResult (FabResult_DossierID,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
SELECT Process_DossierID as DID, ProcessID as PID, 3 as Type, ProcessQRID as DetID, Fab_CarteID as CarteID FROM Fab as f3, Process as p3, ProcessQR as t3 where ProcessQR_ProcessID = ProcessID AND Process_DossierID = 1

DELIMITER $$
CREATE DEFINER=root@localhost PROCEDURE GenFabRes(IN DossID CHAR(20))
BEGIN
SELECT Process_DossierID as DID, ProcessID as PID, 1 as Type, ProcessTextID as DetID , Fab_CarteID as CarteID FROM Fab as f1, Process as p1, ProcessText as t1 where ProcessText_ProcessID = ProcessID AND Process_DossierID = DossID;
END$$
DELIMITER ;


CALL 	GenFabResult(1);
SELECT Count(FabResultID) CountFabResult FROM FabResult WHERE FabResult_DossierID = 1 Group BY FabResult_ProcessID



SELECT FabResult_ProcessID, count(FabResult_ProcessID) , FabResult_Result FROM FabResult WHERE FabResult_DossierID = 1 AND FabResult_CarteID = 'a1f3g5' And FabResult_Type = 3 GROUP BY FabResult_ProcessID

SELECT  FabResult_ProcessID, count(FabResult_ProcessID) , FabResult_Result FROM FabResult WHERE FabResult_DossierID = 1 AND FabResult_CarteID = 'a1f3g5' And FabResult_Type = 3 GROUP BY FabResult_ProcessID, FabResult_Result



SELECT FabResult_CarteID,FabResult_ProcessID, count(FabResult_ProcessID) , MIN(FabResult_Result) FROM FabResult WHERE FabResult_DossierID = 1 AND FabResult_CarteID = 'a1f3g5' And FabResult_Type = 3 GROUP BY FabResult_ProcessID
        */




