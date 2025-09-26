package com.snse.snse_sfao.Data;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.snse.snse_sfao.Global;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

public class DbTools {

    static public int gLast_id = -1;
    static public int SelLine = -1;

    public static ArrayList<ImportHA> ImportHAs = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsTYPEID = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsTAILLEID = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsPASXID = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsPASYID = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsPOLARITE = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsEmb = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsRay = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsFeeder = new ArrayList<>();

    public static ArrayList<ParamsFams> paramsFamsLib = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsTypeMvts = new ArrayList<>();

    //***************************************************************
    //***************************************************************
    //******************  ParamsFams  *******************************
    //***************************************************************
    //***************************************************************



    public static boolean ReadServer_ParamsFamsAll() {
        ReadServer_ParamsFams(paramsFamsTYPEID , "Cond_TYPE");
        ReadServer_ParamsFams(paramsFamsTAILLEID, "Cond_TAILLE");
        ReadServer_ParamsFams(paramsFamsPASXID , "Cond_PASX");
        ReadServer_ParamsFams(paramsFamsPASYID , "Cond_PASY");
        ReadServer_ParamsFams(paramsFamsPOLARITE, "Cond_POLARITE");
        ReadServer_ParamsFams(paramsFamsEmb , "Emballage");
        ReadServer_ParamsFams(paramsFamsRay , "Rayonnage");
        ReadServer_ParamsFams(paramsFamsTypeMvts, "TYPE_MVT");
        ReadServer_ParamsFams(paramsFamsFeeder, "Feeder");
        DbTools.ReadServer_ParamsFams(paramsFamsLib , "LIB");

        return true;

    }

        public static boolean ReadServer_ParamsFams(ArrayList<ParamsFams> ParamsFamslst, String Fam) {

        ParamsFamslst.clear();


        final String aSQL = "select * from ParamsFams where ParamFam = '" + Fam + "' Order by ValueText";
        final StringBuilder sbReturn = new StringBuilder();

            Thread wAPI_Post = new Thread(new Runnable() {
                public void run() {
                    API_Post("select", aSQL, sbReturn);
                }
            });
            wAPI_Post.start();
            try {
                wAPI_Post.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

//                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");

                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);

                    String ParamID = jsonobject.getString("ParamID");
                    int iParamID = Integer.parseInt(ParamID);

                    String ParamFam = jsonobject.getString("ParamFam");
                    String ValueText = jsonobject.getString("ValueText");

                    ParamsFams wParam = new ParamsFams(iParamID, ParamFam, ValueText);
                    ParamsFamslst.add(wParam);

                }


//                System.out.println("success " + success);
                //              System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //        System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static String getparamsFamsTYPEID(int aparamsFams) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsTYPEID) {
            if (paramsFams.ParamID == aparamsFams) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }

    public static String getparamsFamsTAILLEID(int aparamsFams) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsTAILLEID) {
            if (paramsFams.ParamID == aparamsFams) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }
    public static String getparamsFamsPASXID(int aparamsFams) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsPASXID) {
            if (paramsFams.ParamID == aparamsFams) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }
    public static String getparamsFamsPASYID(int aparamsFamsTYPEID) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsPASYID) {
            if (paramsFams.ParamID == aparamsFamsTYPEID) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }

    public static String getparamsFamsPOLARITE(int aparamsFamsTYPEID) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsPOLARITE) {
            if (paramsFams.ParamID == aparamsFamsTYPEID) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }
    public static String getparamsFamsEmb(int aparamsFamsTYPEID) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsEmb) {
            if (paramsFams.ParamID == aparamsFamsTYPEID) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }
    public static String getparamsFamsRay(int aparamsFamsTYPEID) {
        String Param = "";
        for (ParamsFams paramsFams : paramsFamsRay) {
            if (paramsFams.ParamID == aparamsFamsTYPEID) {
                Param = paramsFams.ValueText;
                break;
            }
        }
        return Param;
    }

    public static String getTypeMvts(int ArtStockMvt_ParamCarID) {
        String ParamCar_Nom = "";
        for (ParamsFams paramsFams : paramsFamsTypeMvts) {
            if (paramsFams.ParamID == ArtStockMvt_ParamCarID) {
                ParamCar_Nom = paramsFams.ValueText;
                break;
            }

        }
        return ParamCar_Nom;
    }

    public static boolean ReadServer_Dossiers(ArrayList<Dossier> Dossiers, int aDossierID) {

        Dossiers.clear();

        System.out.println("ReadServer_Dossiers >");

        final String aSQL = "select * from Dossiers WHERE DossierID = " + aDossierID + " order by Dossier_Ref";

        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");

                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);

                    String DossierID = jsonobject.getString("DossierID");
                    int iDossierID = Integer.parseInt(DossierID);
                    String Dossier_Ref = jsonobject.getString("Dossier_Ref");
                    String Dossier_Libelle = jsonobject.getString("Dossier_Libelle");
                    String Dossier_Variant = jsonobject.getString("Dossier_Variant");


                    String Dossier_Qte = jsonobject.getString("Dossier_Qte");
                    int iDossier_Qte = Integer.parseInt(Dossier_Qte);


                    int Col1 = Integer.parseInt(jsonobject.getString("Col1"));
                    int Col2 = Integer.parseInt(jsonobject.getString("Col2"));
                    int Col3 = Integer.parseInt(jsonobject.getString("Col3"));
                    int Col4 = Integer.parseInt(jsonobject.getString("Col4"));
                    int Col5 = Integer.parseInt(jsonobject.getString("Col5"));
                    int Col6 = Integer.parseInt(jsonobject.getString("Col6"));
                    int Col7 = Integer.parseInt(jsonobject.getString("Col7"));
                    int Col8 = Integer.parseInt(jsonobject.getString("Col8"));

                    int Status = Integer.parseInt(jsonobject.getString("Status"));

                    Dossier wDossier = new Dossier(iDossierID, Dossier_Ref, Dossier_Libelle,  Dossier_Variant, iDossier_Qte, Col1, Col2, Col3, Col4, Col5, Col6, Col7, Col8, Status);
                    Dossiers.add(wDossier);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* FAB *******************
    //*************************************FabResult WHERE
    //*************************************

    public static boolean ReadServer_Fab(ArrayList<Fab> Fabs, String aFab_CodeOF, int processID) {

        Fabs.clear();

         String aSQL = "";
        //  final String aSQL = "select * , (select FabResult_Result from FabResult where Fab_CodeOF = FabResult_CodeOF AND Fab_CarteID = FabResult_CarteID AND FabResult_Type = 0) ResultCount from Fab WHERE Fab_CodeOF = '" + aFab_CodeOF + "' ORDER BY Fab_CodeOF";

        if (processID == -1)
            {
            aSQL = "select Fab.* , FabResult_Result  from Fab, FabResult WHERE Fab_CodeOF = '" + aFab_CodeOF + "' AND Fab_CodeOF = FabResult_CodeOF AND Fab_CarteID = FabResult_CarteID AND FabResult_Type = 0 GROUP BY Fab_CarteID";
            }
        else
            {
            aSQL = "select Fab.* , FabResult_Result  from Fab, FabResult WHERE Fab_CodeOF = '" + aFab_CodeOF + "' AND FabResult_ProcessID = " + processID + " AND Fab_CodeOF = FabResult_CodeOF AND Fab_CarteID = FabResult_CarteID AND FabResult_Type = 0 GROUP BY Fab_CarteID";
            }


        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("ReadServer_Fab > " + aSQL);
        String finalASQL = aSQL;
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", finalASQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
//                System.out.println("sbReturn > " + sbReturn.toString());
                json = new JSONObject(sbReturn.toString());



                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    int iFabId = Integer.parseInt(jsonobject.getString("FabId"));
                    String Fab_CodeOF = jsonobject.getString("Fab_CodeOF");
                    String Fab_CarteID = jsonobject.getString("Fab_CarteID");
                    int iResultCount = Integer.parseInt(jsonobject.getString("FabResult_Result"));

                    Fab fab = new Fab(iFabId, Fab_CodeOF, Fab_CarteID, iResultCount);
                    Fabs.add(fab);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean AddServer_FAB(String Fab_CodeOF, String Fab_CarteID) {


        final String aSQL = "INSERT INTO Fab (Fab_CodeOF, Fab_CarteID ) VALUES ( '" + Fab_CodeOF + "', '" + Fab_CarteID + "' )";
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("AddServer_FAB " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean DeleteServer_FAB(int FabId) {
        final String aSQL = "DELETE FROM Fab WHERE FabId = " + FabId;

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("DeleteServer_FAB " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* FAB *******************
    //*************************************
    //*************************************

    public static boolean ReadServer_Process(ArrayList<dProcess> processses, int Process_DossierID) {

        processses.clear();
        final String aSQL = "select * from Process where Process_DossierID = " + Process_DossierID + " order by Process_Ordre";
        final StringBuilder sbReturn = new StringBuilder();
     //   System.out.println("ReadServer_Fab > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

                //System.out.println("sbReturn > " + sbReturn.toString());


                json = new JSONObject(sbReturn.toString());




                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);

                    int iProcessID = Integer.parseInt(jsonobject.getString("ProcessID"));
                    int iProcess_DossierID = Integer.parseInt(jsonobject.getString("Process_DossierID"));
                    int iProcess_Ordre = Integer.parseInt(jsonobject.getString("Process_Ordre"));

                    String Process_Nom = jsonobject.getString("Process_Nom");
                    String Process_Commentaire = jsonobject.getString("Process_Commentaire");
                    int iProcess_Result = Integer.parseInt(jsonobject.getString("Process_Result"));

                    dProcess dProcess = new dProcess(iProcessID, iProcess_DossierID, iProcess_Ordre, Process_Nom,Process_Commentaire,iProcess_Result);
                    processses.add(dProcess);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* FAB *******************
    //*************************************
    //*************************************


    public static boolean ReadServer_FabResultDet(ArrayList<FabResultResDet> FabResultResDets, int ProcessID, String aFab_CarteID ) {


        FabResultResDets.clear();
        final String aSQL = "    SELECT Process.ProcessID, Fab_CarteID, 'T' as Type, ProcessTextID as DetID, ProcessText_Texte as Texte, '' as Nom, '' as com, '' as Fic,'' as Ques, '' as R1, '' as R2, '' as R3, '' as R4, '' as R5,ProcessText_Row as row, ProcessText_Col as col FROM Fab, Process, ProcessText where ProcessText_ProcessID = Process.ProcessID AND ProcessID = " + ProcessID +  " AND Fab_CarteID ='" + aFab_CarteID +  "'\n" +
                "    union\n" +
                "    SELECT Process.ProcessID, Fab_CarteID, 'D' as Type, ProcessDocID as DetID, '' as Texte, ProcessDoc_Nom as nom, ProcessDoc_Commentaire as com, ProcessDoc_Fichier as fic,'' as Ques, '' as R1, '' as R2, '' as R3, '' as R4, '' as R5, ProcessDoc_Row as row, ProcessDoc_Col as col FROM Fab, Process, ProcessDoc where ProcessDoc_ProcessID = Process.ProcessID AND ProcessID = " + ProcessID +  " AND Fab_CarteID ='" + aFab_CarteID +  "'\n" +
                "    union\n" +
                "    SELECT Process.ProcessID, Fab_CarteID, 'Q' as Type, ProcessQRID as DetID, '' as Texte, '' as Nom, '' as com, '' as Fic, ProcessQR_Question as Ques, ProcessQR_R1 as R1 , ProcessQR_R2 as R2 , ProcessQR_R3 as R3, ProcessQR_R4 as R4, ProcessQR_R5 as R5, ProcessQR_Row as row, ProcessQR_Col as col FROM Fab, Process, ProcessQR where ProcessQR_ProcessID = Process.ProcessID AND ProcessID = " + ProcessID +  " AND Fab_CarteID ='" + aFab_CarteID +  "'\n";

        final StringBuilder sbReturn = new StringBuilder();
        //System.out.println("ReadServer_Fab > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

                //System.out.println("sbReturn > " + sbReturn.toString());


                json = new JSONObject(sbReturn.toString());



                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);



                    int iProcessID = Integer.parseInt(jsonobject.getString("ProcessID"));
                    String Fab_CarteID = jsonobject.getString("Fab_CarteID");
                    String Type = jsonobject.getString("Type");
                    int iDetID = Integer.parseInt(jsonobject.getString("DetID"));

                    String Texte = jsonobject.getString("Texte");
                    String Nom = jsonobject.getString("Nom");
                    String com = jsonobject.getString("com");
                    String Fic = jsonobject.getString("Fic");


                    String Ques = jsonobject.getString("Ques");
                    String R1 = jsonobject.getString("R1");
                    String R2 = jsonobject.getString("R2");
                    String R3 = jsonobject.getString("R3");
                    String R4 = jsonobject.getString("R4");
                    String R5 = jsonobject.getString("R5");

                    int irow = Integer.parseInt(jsonobject.getString("row"));
                    int icol = Integer.parseInt(jsonobject.getString("col"));

                    FabResultResDet fabResultResDets = new FabResultResDet(iProcessID, Fab_CarteID, Type, iDetID, Texte, Nom, com, Fic, Ques, R1, R2,R3,R4,R5,irow,icol);
                    FabResultResDets.add(fabResultResDets);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean ReadServer_CountFabResult(ArrayList<FabResultResCount> fabResultRessCounts, String FabResult_CodeOF) {


        fabResultRessCounts.clear();
//        final String aSQL = "SELECT  FabResult_ProcessID, FabResult_CarteID,  MIN(FabResult_Result) as FabResult_Result FROM FabResult WHERE FabResult_CodeOF = '" + FabResult_CodeOF +  "' AND  FabResult_Type = 0 GROUP BY FabResult_ProcessID,FabResult_CarteID";
        final String aSQL = "SELECT  FabResult_ProcessID, FabResult_CarteID,   FabResult_Result FROM FabResult WHERE FabResult_CodeOF = '" + FabResult_CodeOF +  "' AND  FabResult_Type = 0 ";




        final StringBuilder sbReturn = new StringBuilder();
//        System.out.println("ReadServer_Fab > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

                //System.out.println("sbReturn > " + sbReturn.toString());

                json = new JSONObject(sbReturn.toString());

                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);

                    int iFabResult_ProcessID = Integer.parseInt(jsonobject.getString("FabResult_ProcessID"));
                    String FabResult_CarteID = jsonobject.getString("FabResult_CarteID");
                    int iFabResult_Result = Integer.parseInt(jsonobject.getString("FabResult_Result"));


                    FabResultResCount fabResultResCount = new FabResultResCount(iFabResult_ProcessID, FabResult_CarteID, iFabResult_Result);
                    fabResultRessCounts.add(fabResultResCount);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }


//    insert IGNORE into FabResult (FabResult_CodeOF,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
  //  SELECT Fab_CodeOF as DID, ProcessID as PID, 3 as Type, ProcessQRID as DetID, Fab_CarteID as CarteID FROM Fab as f3, Process as p3, ProcessQR as t3 where ProcessQR_ProcessID = ProcessID AND Fab_CodeOF = aFabResult_CodeOF;
    //insert IGNORE into FabResult (FabResult_CodeOF,FabResult_ProcessID,FabResult_Type,FabResult_ProcessDetID,FabResult_CarteID)
    //SELECT FabResult_CodeOF,FabResult_ProcessID,0,FabResult_ProcessDetID,FabResult_CarteID FROM FabResult WHERE FabResult_CodeOF = aFabResult_CodeOF Group by FabResult_CodeOF,FabResult_ProcessID,FabResult_Type,FabResult_CarteID;



//    SELECT * FROM `fabresult` WHERE FabResult_CodeOF = '09072021' AND FabResult_ProcessID = 1  AND FabResult_CarteID = 'SNSE_36BA www.snselec.com'


    public static boolean GenServer_FabResult(String FabResult_CodeOF) {
        final String aSQL = "CALL GenFabResult('"+FabResult_CodeOF+ "')";

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("GenServer_FabResult " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }


    //***************************************************************
    //***************************************************************
    //**************************  FABRESULT  ************************
    //***************************************************************
    //***************************************************************

    public static boolean ReadServer_FabResult(ArrayList<FabResult> FabResults, String aFabResult_CodeOF, int ProcessID, String Fab_CarteID) {


        FabResults.clear();
        final String aSQL = "SELECT  * FROM FabResult WHERE FabResult_CodeOF = '" + aFabResult_CodeOF +
                "' AND FabResult_ProcessID = " + ProcessID +
                " AND FabResult_CarteID = '" + Fab_CarteID+ "'";
        final StringBuilder sbReturn = new StringBuilder();
//        System.out.println("ReadServer_Fab > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

//                System.out.println("sbReturn > " + sbReturn.toString());

                json = new JSONObject(sbReturn.toString());
              int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);

                    int iFabResultID = Integer.parseInt(jsonobject.getString("FabResultID"));
                    String FabResult_CodeOF = jsonobject.getString("FabResult_CodeOF");


                    int iFabResult_ProcessID = Integer.parseInt(jsonobject.getString("FabResult_ProcessID"));
                    int iFabResult_Type = Integer.parseInt(jsonobject.getString("FabResult_Type"));
                    int iFabResult_ProcessDetID = Integer.parseInt(jsonobject.getString("FabResult_ProcessDetID"));
                    String FabResult_CarteID = jsonobject.getString("FabResult_CarteID");
                    int iFabResult_Result = Integer.parseInt(jsonobject.getString("FabResult_Result"));
                    String FabResult_ResultCommentaire = jsonobject.getString("FabResult_ResultCommentaire");

                    FabResult fabResult = new FabResult(iFabResultID,FabResult_CodeOF, iFabResult_ProcessID, iFabResult_Type, iFabResult_ProcessDetID, FabResult_CarteID,iFabResult_Result,FabResult_ResultCommentaire);
                    FabResults.add(fabResult);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean UpdateServer_FabResult( String FabResult_CodeOF,int ProcessID, String Fab_CarteID, int iType, int  DetID, int Result, String Comm) {
        final String aSQL = "UPDATE FabResult SET FabResult_Result = " + Result + ", FabResult_ResultCommentaire = '" + Comm +
                "' WHERE FabResult_CodeOF = '" + FabResult_CodeOF +
                "' AND FabResult_ProcessID = " + ProcessID +
                " AND FabResult_Type = " + iType +
                " AND FabResult_ProcessDetID = " + DetID+
                " AND FabResult_CarteID = '" + Fab_CarteID+ "'";
        final StringBuilder sbReturn = new StringBuilder();

//        System.out.println("UpdateServer_FabResult " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());
                System.out.println("json " + json);


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println(" UpdateServer_FabResult fin");


            return true;

        }
        return false;

    }

    //***************************************************************
    //***************************************************************
    //***********************  FABRESULTBOM  ************************
    //***************************************************************
    //***************************************************************

    public static boolean ReadServer_FabResultBom(ArrayList<FabResultBom> FabResultBoms, int FabResultBom_FabResultID, int FabResultBom_DossierID, int FabResultBom_LIGNE) {


        FabResultBoms.clear();
        final String aSQL = "SELECT  * FROM FabResultBom WHERE FabResultBom_FabResultID = " + FabResultBom_FabResultID + " AND FabResultBom_DossierID = " + FabResultBom_DossierID + " AND FabResultBom_LIGNE = " + FabResultBom_LIGNE ;
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("ReadServer_FabResultBom > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

                 System.out.println("sbReturn > " + sbReturn.toString());


                json = new JSONObject(sbReturn.toString());

//                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);

                    int iFabResultBomID = Integer.parseInt(jsonobject.getString("FabResultBomID"));
                    int iFabResultBom_FabResultID = Integer.parseInt(jsonobject.getString("FabResultBom_FabResultID"));
                    int iFabResultBom_DossierID = Integer.parseInt(jsonobject.getString("FabResultBom_DossierID"));
                    int iFabResultBom_LIGNE = Integer.parseInt(jsonobject.getString("FabResultBom_LIGNE"));
                    int iFabResultBom_ImportID = Integer.parseInt(jsonobject.getString("FabResultBom_ImportID"));
                    int iFabResultBom_Result = Integer.parseInt(jsonobject.getString("FabResultBom_Result"));
                    String FabResultBom_ResultCommentaire = jsonobject.getString("FabResultBom_ResultCommentaire");

                    FabResultBom FabResultBom = new FabResultBom(iFabResultBomID,iFabResultBom_FabResultID, iFabResultBom_DossierID, iFabResultBom_LIGNE, iFabResultBom_ImportID, iFabResultBom_Result, FabResultBom_ResultCommentaire);
                    FabResultBoms.add(FabResultBom);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean UpdateServer_FabResultBom( int FabResultBomID,  int Result, String Comm) {

        final String aSQL = "UPDATE FabResultBom SET FabResultBom_Result = " + Result + ", FabResultBom_ResultCommentaire = '" + Comm + "' WHERE FabResultBomID = " + FabResultBomID ;
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("UpdateServer_FabResultBom " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean AddServer_FabResultBom(int FabResultBom_FabResultID, int FabResultBom_DossierID, int FabResultBom_LIGNE, int FabResultBom_ImportID, int FabResultBom_Result , String FabResultBom_ResultCommentaire) {


        final String aSQL = "INSERT INTO FabResultBom (FabResultBom_FabResultID, FabResultBom_DossierID, FabResultBom_LIGNE, FabResultBom_ImportID , FabResultBom_Result, FabResultBom_ResultCommentaire) VALUES ( " + FabResultBom_FabResultID + ",  " + FabResultBom_DossierID + ",  " + FabResultBom_LIGNE + ", " + FabResultBom_ImportID + ", " + FabResultBom_Result + ", '" + FabResultBom_ResultCommentaire + "')";
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("AddServer_FabResultBom " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean DeleteServer_FabResultBom2( int FabResultBom_FabResultID) {

        final String aSQL = "DELETE FROM FabResultBom WHERE FabResultBom_FabResultID = " + FabResultBom_FabResultID   ;
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("DeleteServer_FabResultBom2 " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean DeleteServer_FabResultBom( int FabResultBom_FabResultID, int FabResultBom_DossierID, int FabResultBom_LIGNE) {

        final String aSQL = "DELETE FROM FabResultBom WHERE FabResultBom_FabResultID = " + FabResultBom_FabResultID + " AND FabResultBom_DossierID = " + FabResultBom_DossierID + " AND FabResultBom_LIGNE = " + FabResultBom_LIGNE + " AND FabResultBom_ImportID >= 0"  ;
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("DeleteServer_FabResultBom " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean CopyServer_FabResultBom(int FabResultBom_FabResultID_FROM, int FabResultBom_FabResultID_TO) {


        final String aSQL = "INSERT INTO FabResultBom (FabResultBom_FabResultID, FabResultBom_DossierID,FabResultBom_LIGNE,FabResultBom_ImportID,FabResultBom_Result,FabResultBom_ResultCommentaire)  SELECT " +  FabResultBom_FabResultID_TO + ", FabResultBom_DossierID,FabResultBom_LIGNE,FabResultBom_ImportID,FabResultBom_Result,FabResultBom_ResultCommentaire FROM FabResultBom where FabResultBom_FabResultID = " + FabResultBom_FabResultID_FROM;
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("CopyServer_FabResultBom " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    //***************************************************************
    //***************************************************************
    //**************  F e e d e r S t o c k  ************************
    //***************************************************************
    //***************************************************************

    public static boolean ReadServer_FeederStock(ArrayList<FeederStock> FeederStocks) {

        FeederStocks.clear();
        final String aSQL = "select * from FeederStock order by FeederStock_FeederID";
        final StringBuilder sbReturn = new StringBuilder();
//        System.out.println("ReadServer_Fab > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

//                System.out.println("sbReturn > " + sbReturn.toString());


                json = new JSONObject(sbReturn.toString());



                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);

                    int iFeederStockID = Integer.parseInt(jsonobject.getString("FeederStockID"));
                    int iFeederStock_FeederID = Integer.parseInt(jsonobject.getString("FeederStock_FeederID"));
                    int iFeederStock_ArtStockID = Integer.parseInt(jsonobject.getString("FeederStock_ArtStockID"));
                    int iFeederStock_Qte = Integer.parseInt(jsonobject.getString("FeederStock_Qte"));



                    FeederStock feederStock = new FeederStock(iFeederStockID, iFeederStock_FeederID, iFeederStock_ArtStockID, iFeederStock_Qte);
                    FeederStocks.add(feederStock);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }



    public static boolean AddServer_FeederStock(int FeederStock_FeederID, int FeederStock_ArtStockID, int FeederStock_Qte) {


        final String aSQL = "INSERT INTO FeederStock (FeederStock_FeederID, FeederStock_ArtStockID, FeederStock_Qte ) VALUES ( " + FeederStock_FeederID + ", " + FeederStock_ArtStockID + ", " + FeederStock_Qte + " )";
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("AddServer_FAB " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean UpdateServer_FeederStock( int FeederStockID,  int Qte) {

        final String aSQL = "UPDATE FeederStock SET FeederStock_Qte = " + Qte + " WHERE FeederStockID = " + FeederStockID;
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("UpdateServer_FabResultBom " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean DeleteServer_FeederStock(int FeederStockID, int FeederStock_FeederID) {
        final String aSQL = "DELETE FROM FeederStock WHERE FeederStock_ArtStockID = " + FeederStockID + " AND FeederStock_FeederID = " + FeederStock_FeederID;

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("DeleteServer_FAB " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static String ReadServer_FeederStock_From_ArticleID(int ArticleID, int aQte ) {


        String wRetValueText = "";



        final String aSQL = "SELECT ValueText, FeederStock_Qte, ArtStock_NoEmbID FROM FeederStock, ArtStocks, ParamsFams WHERE FeederStock_ArtStockID = ArtStockID AND FeederStock_FeederID = ParamID AND ArtStock_ArticleID = " + ArticleID;
        final StringBuilder sbReturn = new StringBuilder();
        //System.out.println("ReadServer_FeederStock_From_ArticleID > " + aSQL);
        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {



                json = new JSONObject(sbReturn.toString());



                int success = json.getInt("success");
                if (success != 1)
                    return "";
                aQte = 0;
                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);
                    String ValueText = jsonobject.getString("ValueText");
                    String ArtStock_NoEmbID = jsonobject.getString("ArtStock_NoEmbID");
                    wRetValueText = wRetValueText + ValueText + "(" + ArtStock_NoEmbID + "), ";

                    int FeederStock_Qte = Integer.parseInt(jsonobject.getString("FeederStock_Qte"));
                    aQte += FeederStock_Qte;
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return "";
            }

//            System.out.println("con fin");

            return wRetValueText;
        }
        return "";

    }


    //***************************************************************
    //***************************************************************
    //******************  C D E H E A D E R  ************************
    //***************************************************************
    //***************************************************************

    public static boolean ReadServer_CdeHeaders(ArrayList<CdeHeader> CdeHeaders) {




        CdeHeaders.clear();
//        final String aSQL = "select * from CdeHeaders";
        final String aSQL = "SELECT CdeHeaders.* FROM CdeHeaders,CdeLines WHERE CdeLigne_CdeHeaderID = CdeHeaderID AND CdeHeader_Type = 1 AND CdeLigne_Type = 0";
        System.out.println("CdeHeader > " + aSQL);

        final StringBuilder sbReturn = new StringBuilder();

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {

            JSONObject json = null;
            try {

                System.out.println("sbReturn > " + sbReturn.toString());
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());
                int success = json.getInt("success");
                if (success != 1)
                    return false;

                //System.out.println("data >");




                JSONArray data = json.getJSONArray("data");



                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);


                    String CdeHeaderID = jsonobject.getString("CdeHeaderID");
                    int iCdeHeaderID = Integer.parseInt(CdeHeaderID);

                    String CdeHeader_ClientID = jsonobject.getString("CdeHeader_ClientID");
                    int iCdeHeader_ClientID = Integer.parseInt(CdeHeader_ClientID);

                    String Cdeheader_Date = jsonobject.getString("Cdeheader_Date");

                    String CdeHeader_Type = jsonobject.getString("CdeHeader_Type");
                    int iCdeHeader_Type = Integer.parseInt(CdeHeader_Type);

                    String CdeHeader_Status = jsonobject.getString("CdeHeader_Status");
                    int iCdeHeader_Status = Integer.parseInt(CdeHeader_Status);

                    String CdeHeader_Rem = jsonobject.getString("CdeHeader_Rem");

                    String Cdeheader_Livr = jsonobject.getString("Cdeheader_Livr");

                    String Cdeheader_CodeCde = jsonobject.getString("Cdeheader_CodeCde");


                    CdeHeader wBequille = new CdeHeader(iCdeHeaderID, iCdeHeader_ClientID, Cdeheader_Date, iCdeHeader_Type, iCdeHeader_Status, CdeHeader_Rem, Cdeheader_Livr, Cdeheader_CodeCde);
                    CdeHeaders.add(wBequille);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* CdeLine ***************
    //*************************************
    //*************************************

    public static boolean ReadServer_CdeLines(ArrayList<CdeLine> CdeLines, int CdeHeadersCurID) {

        CdeLines.clear();


        final String aSQL = "select * from CdeLines where CdeLigne_CdeHeaderID = " + CdeHeadersCurID + " order by CdeLigneID";


        final StringBuilder sbReturn = new StringBuilder();


        System.out.println("CdeLine > " + aSQL);



        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {

                System.out.println("sbReturn > " + sbReturn.toString());


                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {

                    JSONObject jsonobject = data.getJSONObject(i);


                    String CdeLigneID = jsonobject.getString("CdeLigneID");
                    int iCdeLigneID = Integer.parseInt(CdeLigneID);

                    String CdeLine_Type = jsonobject.getString("CdeLigne_Type");
                    int iCdeLine_Type = Integer.parseInt(CdeLine_Type);

                    String CdeLigne_ProduitID = jsonobject.getString("CdeLigne_ProduitID");
                    int iCdeLigne_ProduitID = Integer.parseInt(CdeLigne_ProduitID);

                    String CdeLigne_Nom = jsonobject.getString("CdeLigne_Nom");

                    String CdeLigne_Qte = jsonobject.getString("CdeLigne_Qte");
                    int iCdeLigne_Qte = Integer.parseInt(CdeLigne_Qte);

                    String CdeLigne_CodeOF = jsonobject.getString("CdeLigne_CodeOF");


                    CdeLine wBequille = new CdeLine(iCdeLigneID, CdeHeadersCurID,  iCdeLine_Type, iCdeLigne_ProduitID, CdeLigne_Nom, iCdeLigne_Qte, CdeLigne_CodeOF);
                    CdeLines.add(wBequille);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

//            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* DOSSIERS **************
    //*************************************
    //*************************************

    public static boolean ReadServer_DossiersImport(ArrayList<ImportRes> Imports, int DossierID,int LIGNE) {

        Imports.clear();



//        String aSQL = "SELECT i.*, FabResultBom_Result, FabResultBom_ResultCommentaire FROM Import as i LEFT JOIN FabResultBom ON i.ImportID = FabResultBom_ImportID WHERE DossierID = " + DossierID + " AND LIGNE = " + LIGNE + " AND FabResultBom_FabResultID = " + Global.FabResultID + " order by LIGNE";
        String aSQL = "SELECT i.*, FabResultBom_Result, FabResultBom_ResultCommentaire FROM Import as i LEFT JOIN FabResultBom ON i.ImportID = FabResultBom_ImportID  AND FabResultBom_FabResultID = " + Global.FabResultID + " WHERE DossierID = " + DossierID + " AND LIGNE = " + LIGNE + " order by LIGNE";

        StringBuilder sbReturn = new StringBuilder();
        System.out.println("ReadServer_DossiersImport > " +aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());

                int success = json.getInt("success");
                if (success != 1)
                    return false;
                JSONArray data = json.getJSONArray("data");
                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);


                    int iImportID = Integer.parseInt(jsonobject.getString("ImportID"));
                    int iDossierID = Integer.parseInt(jsonobject.getString("DossierID"));

                    int iCROSS_ID = Integer.parseInt(jsonobject.getString("CROSS_ID"));
                    int iLIGNE = Integer.parseInt(jsonobject.getString("LIGNE"));


                    double iPANDP_FINAL_X = Double.parseDouble(jsonobject.getString("PANDP_FINAL_X"));
                    double iPANDP_FINAL_Y = Double.parseDouble(jsonobject.getString("PANDP_FINAL_Y"));
                    double iPANDP_FINAL_R = Double.parseDouble(jsonobject.getString("PANDP_FINAL_R"));
                    String LIBRAIRIE = jsonobject.getString("LIBRAIRIE");
                    String NOM_COMPOSANT = jsonobject.getString("NOM_COMPOSANT");
                    double iBOM_FINAL_QTTE = Double.parseDouble(jsonobject.getString("BOM_FINAL_QTTE"));

                    String BOM_FINAL_AUTRE_1 = jsonobject.getString("BOM_FINAL_AUTRE_1");
                    String BOM_FINAL_AUTRE_2 = jsonobject.getString("BOM_FINAL_AUTRE_2");
                    String BOM_FINAL_AUTRE_3 = jsonobject.getString("BOM_FINAL_AUTRE_3");
                    String BOM_FINAL_AUTRE_4 = jsonobject.getString("BOM_FINAL_AUTRE_4");
                    String BOM_FINAL_AUTRE_5 = jsonobject.getString("BOM_FINAL_AUTRE_5");
                    String BOM_FINAL_AUTRE_6 = jsonobject.getString("BOM_FINAL_AUTRE_6");
                    String BOM_FINAL_AUTRE_7 = jsonobject.getString("BOM_FINAL_AUTRE_7");
                    String BOM_FINAL_AUTRE_8 = jsonobject.getString("BOM_FINAL_AUTRE_8");
                    String BOM_FINAL_AUTRE_9 = jsonobject.getString("BOM_FINAL_AUTRE_9");
                    String PANDP_FINAL_AUTRE_1 = jsonobject.getString("PANDP_FINAL_AUTRE_1");
                    String PANDP_FINAL_AUTRE_2 = jsonobject.getString("PANDP_FINAL_AUTRE_2");
                    String PANDP_FINAL_AUTRE_3 = jsonobject.getString("PANDP_FINAL_AUTRE_3");
                    String PANDP_FINAL_AUTRE_4 = jsonobject.getString("PANDP_FINAL_AUTRE_4");
                    String PANDP_FINAL_AUTRE_5 = jsonobject.getString("PANDP_FINAL_AUTRE_5");
                    String PANDP_FINAL_AUTRE_6 = jsonobject.getString("PANDP_FINAL_AUTRE_6");
                    String PANDP_FINAL_AUTRE_7 = jsonobject.getString("PANDP_FINAL_AUTRE_7");
                    String PANDP_FINAL_AUTRE_8 = jsonobject.getString("PANDP_FINAL_AUTRE_8");
                    String PANDP_FINAL_AUTRE_9 = jsonobject.getString("PANDP_FINAL_AUTRE_9");

                    String CROSS_ERREUR = jsonobject.getString("CROSS_ERREUR");
                    String CROSS_EXPORT = jsonobject.getString("CROSS_EXPORT");
                    int CROSS_MONTER = Integer.parseInt(jsonobject.getString("CROSS_MONTER"));
                    String CROSS_T_P = jsonobject.getString("CROSS_T_P");

                    String BOITER = jsonobject.getString("BOITER");
                    String SYNTHESE = jsonobject.getString("SYNTHESE");
                    String COMMENTAIRE_VERSION = jsonobject.getString("COMMENTAIRE_VERSION");


                    int FabResultBom_Result = 0;
                    String FabResultBom_ResultCommentaire = "";

                    String wtmp = jsonobject.getString("FabResultBom_Result");

                    if (!wtmp.contains("null"))
                    {
                        FabResultBom_Result = Integer.parseInt(jsonobject.getString("FabResultBom_Result"));
                        FabResultBom_ResultCommentaire = jsonobject.getString("FabResultBom_ResultCommentaire");
                    }

                    ImportRes wImport = new ImportRes(iImportID, iDossierID, iCROSS_ID,  iPANDP_FINAL_X,iPANDP_FINAL_Y, iPANDP_FINAL_R,iLIGNE,LIBRAIRIE , NOM_COMPOSANT,iBOM_FINAL_QTTE, BOM_FINAL_AUTRE_1, BOM_FINAL_AUTRE_2, BOM_FINAL_AUTRE_3, BOM_FINAL_AUTRE_4, BOM_FINAL_AUTRE_5, BOM_FINAL_AUTRE_6, BOM_FINAL_AUTRE_7, BOM_FINAL_AUTRE_8, BOM_FINAL_AUTRE_9, BOM_FINAL_AUTRE_1, BOM_FINAL_AUTRE_2, BOM_FINAL_AUTRE_3, BOM_FINAL_AUTRE_4, BOM_FINAL_AUTRE_5, BOM_FINAL_AUTRE_6, BOM_FINAL_AUTRE_7, BOM_FINAL_AUTRE_8, BOM_FINAL_AUTRE_9, CROSS_ERREUR, CROSS_EXPORT, CROSS_MONTER, CROSS_T_P,BOITER, SYNTHESE, COMMENTAIRE_VERSION, FabResultBom_Result, FabResultBom_ResultCommentaire);
                    Imports.add(wImport);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }
            System.out.println("con fin");
            return true;
        }
        return false;
    }

    public static boolean ReadServer_DossiersImportHA(ArrayList<ImportHA> importHAs, int DossierID) {

        importHAs.clear();
        final String aSQL = "SELECT DossierID, LIGNE, Traiter, GROUP_CONCAT(NOM_COMPOSANT) AS DESIGNATION, SUM(BOM_FINAL_QTTE) AS QUANTITE, BOITER, SYNTHESE, COMMENTAIRE_VERSION, SUM(CROSS_MONTER) AS QTE_IMPACTEE, QTE_AJUSTEE, QTE_LIGNE, QTE_STOCK, QTE_NECESSAIRE , ACOMMANDER, QTE_REC , MOQ, MULTIPLE, PX_UNITAIRE, ArticleID, REF_FABRICANT,FABRICANT,DESCRIPTION,FOURNISSEUR,REF_FOURNISSEUR , MOQ, MULTIPLE, PX_UNITAIRE, TYPE_POSE,POLARISE,LIBRAIRIE, MONTESUR, COMMENTAIREFAB, PtStock, GROUP_CONCAT(IF(CROSS_MONTER = 0, NOM_COMPOSANT, null) SEPARATOR ',') AS NONMONTEES FROM Import WHERE DossierID = " + DossierID + " GROUP BY LIGNE";

        final StringBuilder sbReturn = new StringBuilder();

//        System.out.println("ReadServer_DossiersImportHA > " +aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

//                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");

                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    int iDossierID = Integer.parseInt(jsonobject.getString("DossierID"));
                    int iLIGNE = Integer.parseInt(jsonobject.getString("LIGNE"));
                    String DESIGNATION = jsonobject.getString("DESIGNATION");

                    String NONMONTEES = "";
                    if (!jsonobject.isNull("NONMONTEES"))
                        NONMONTEES = jsonobject.getString("NONMONTEES");

                    int iQUANTITE = Integer.parseInt(jsonobject.getString("QUANTITE"));


                    String BOITER = jsonobject.getString("BOITER");
                    String SYNTHESE = jsonobject.getString("SYNTHESE");
                    String COMMENTAIRE_VERSION = jsonobject.getString("COMMENTAIRE_VERSION");

                    int ArticleID = Integer.parseInt(jsonobject.getString("ArticleID"));

                    String REF_FABRICANT = jsonobject.getString("REF_FABRICANT");
                    String FABRICANT = jsonobject.getString("FABRICANT");
                    String DESCRIPTION = jsonobject.getString("DESCRIPTION");
                    String FOURNISSEUR = jsonobject.getString("FOURNISSEUR");
                    String REF_FOURNISSEUR = jsonobject.getString("REF_FOURNISSEUR");



                    int iQTE_IMPACTEE = Integer.parseInt(jsonobject.getString("QTE_IMPACTEE"));
                    int iACOMMANDER = Integer.parseInt(jsonobject.getString("ACOMMANDER"));
                    int iQTE_AJUSTEE = Integer.parseInt(jsonobject.getString("QTE_AJUSTEE"));
                    int iQTE_LIGNE = Integer.parseInt(jsonobject.getString("QTE_LIGNE"));

                    int iQTE_STOCK = Integer.parseInt(jsonobject.getString("QTE_STOCK"));
                    int iQTE_NECESSAIRE = Integer.parseInt(jsonobject.getString("QTE_NECESSAIRE"));
                    int iQTE_REC = Integer.parseInt(jsonobject.getString("QTE_REC"));


                    int POLARISE = Integer.parseInt(jsonobject.getString("POLARISE"));
                    String LIBRAIRIE = jsonobject.getString("LIBRAIRIE");
                    String MONTESUR = jsonobject.getString("MONTESUR");
                    String COMMENTAIREFAB = jsonobject.getString("COMMENTAIREFAB");

                    int Traiter = Integer.parseInt(jsonobject.getString("Traiter"));
                    int MOQ = Integer.parseInt(jsonobject.getString("MOQ"));
                    int MULTIPLE = Integer.parseInt(jsonobject.getString("MULTIPLE"));
                    double PX_UNITAIRE = Double.parseDouble(jsonobject.getString("PX_UNITAIRE"));
                    int TYPE_POSE = Integer.parseInt(jsonobject.getString("TYPE_POSE"));

                    String PtStock = jsonobject.getString("PtStock");



                    ImportHA wImportHA = new ImportHA(iDossierID, iLIGNE,DESIGNATION ,NONMONTEES, iQUANTITE,BOITER, SYNTHESE, COMMENTAIRE_VERSION,ArticleID, REF_FABRICANT, FABRICANT, DESCRIPTION, FOURNISSEUR, REF_FOURNISSEUR, iQTE_IMPACTEE, iACOMMANDER, iQTE_AJUSTEE, iQTE_LIGNE, iQTE_STOCK, iQTE_NECESSAIRE, iQTE_REC,POLARISE,LIBRAIRIE, MONTESUR, COMMENTAIREFAB , Traiter, MOQ, MULTIPLE, PX_UNITAIRE, TYPE_POSE, PtStock);
                    importHAs.add(wImportHA);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* FOURNISSEURS **********
    //*************************************
    //*************************************

    public static boolean ReadServer_Fournisseurs(ArrayList<Fournisseur> Fournisseurs) {

        Fournisseurs.clear();

        System.out.println("ReadServer_Fournisseurs >");

        final String aSQL = "select * from Fournisseurs order by Fournisseur_Nom";

        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;

                JSONArray data = json.getJSONArray("data");

                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);

                    String FournisseurID = jsonobject.getString("FournisseurID");
                    int iFournisseurID = Integer.parseInt(FournisseurID);
                    String Fournisseur_Nom = jsonobject.getString("Fournisseur_Nom");
                    String Fournisseur_Address = jsonobject.getString("Fournisseur_Address");

                    String Fournisseur_Tel = jsonobject.getString("Fournisseur_Tel");
                    String Fournisseur_Mail = jsonobject.getString("Fournisseur_Mail");

                    String Fournisseur_Rem = jsonobject.getString("Fournisseur_Rem");
                    String Fournisseur_URL = jsonobject.getString("Fournisseur_URL");

                    String Fournisseur_OPUid = jsonobject.getString("Fournisseur_OPUid");




                    Fournisseur wFournisseur = new Fournisseur(iFournisseurID, Fournisseur_Nom, Fournisseur_Address,  Fournisseur_Tel, Fournisseur_Mail,  Fournisseur_Rem, Fournisseur_URL, Fournisseur_OPUid);
                    Fournisseurs.add(wFournisseur);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }

    //*************************************
    //*************************************
    //************* ArtFournS ***************
    //*************************************
    //*************************************

    public static boolean ReadServer_ArtFourns(ArrayList<ArtFourn> ArtFourns, int ArtID) {

        ArtFourns.clear();

        final String aSQL = "SELECT ArtFourns.* FROM ArtFourns,Fournisseurs  WHERE ArtFourns.ArtFourn_FournisseurID = Fournisseurs.FournisseurID  AND ArtFourn_ArticleID = " + ArtID + " order by Fournisseur_Nom, ArtFourn_Ref";

        System.out.println("ReadServer_ArtFourns > " + aSQL);



        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;



                JSONArray data = json.getJSONArray("data");



                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    String ArtFournID = jsonobject.getString("ArtFournID");
                    int iArtFournID = Integer.parseInt(ArtFournID);


                    String ArtFourn_ArticleID = jsonobject.getString("ArtFourn_ArticleID");
                    int iArtFourn_ArticleID = Integer.parseInt(ArtFourn_ArticleID);
                    String ArtFourn_FournisseurID = jsonobject.getString("ArtFourn_FournisseurID");
                    int iArtFourn_FournisseurID = Integer.parseInt(ArtFourn_FournisseurID);
                    String ArtFourn_Ref = jsonobject.getString("ArtFourn_Ref");

                    String ArtFourn_Docs = jsonobject.getString("ArtFourn_Docs");

                    String ArtFourn_Tarifs = jsonobject.getString("ArtFourn_Tarifs");

                    String ArtFourn_Stock = jsonobject.getString("ArtFourn_Stock");
                    int iArtFourn_Stock = Integer.parseInt(ArtFourn_Stock);
                    String ArtFourn_Moq = jsonobject.getString("ArtFourn_Moq");
                    int iArtFourn_Moq = Integer.parseInt(ArtFourn_Moq);

                    ArtFourn wArtFourn = new ArtFourn(iArtFournID, iArtFourn_ArticleID, iArtFourn_FournisseurID,  ArtFourn_Ref, ArtFourn_Docs, ArtFourn_Tarifs, iArtFourn_Stock, iArtFourn_Moq);
                    ArtFourns.add(wArtFourn);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean ReadServer_ArtFourns2(ArrayList<ArtFourn> ArtFourns, int aArtFourn_FournisseurID) {

        ArtFourns.clear();

        final String aSQL = "SELECT ArtFourns.* FROM ArtFourns  WHERE ArtFourns.ArtFourn_FournisseurID = " + aArtFourn_FournisseurID + " order by  ArtFourn_Ref";

        System.out.println("ReadServer_ArtFourns > " + aSQL);



        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;



                JSONArray data = json.getJSONArray("data");



                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    String ArtFournID = jsonobject.getString("ArtFournID");
                    int iArtFournID = Integer.parseInt(ArtFournID);


                    String ArtFourn_ArticleID = jsonobject.getString("ArtFourn_ArticleID");
                    int iArtFourn_ArticleID = Integer.parseInt(ArtFourn_ArticleID);
                    String ArtFourn_FournisseurID = jsonobject.getString("ArtFourn_FournisseurID");
                    int iArtFourn_FournisseurID = Integer.parseInt(ArtFourn_FournisseurID);
                    String ArtFourn_Ref = jsonobject.getString("ArtFourn_Ref");

                    String ArtFourn_Docs = jsonobject.getString("ArtFourn_Docs");

                    String ArtFourn_Tarifs = jsonobject.getString("ArtFourn_Tarifs");

                    String ArtFourn_Stock = jsonobject.getString("ArtFourn_Stock");
                    int iArtFourn_Stock = Integer.parseInt(ArtFourn_Stock);
                    String ArtFourn_Moq = jsonobject.getString("ArtFourn_Moq");
                    int iArtFourn_Moq = Integer.parseInt(ArtFourn_Moq);

                    ArtFourn wArtFourn = new ArtFourn(iArtFournID, iArtFourn_ArticleID, iArtFourn_FournisseurID,  ArtFourn_Ref, ArtFourn_Docs, ArtFourn_Tarifs, iArtFourn_Stock, iArtFourn_Moq);
                    ArtFourns.add(wArtFourn);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }


    //*************************************
    //*************************************
    //************* ArtStockS ***************
    //*************************************
    //*************************************

    public static boolean ReadServer_ArtStocks(ArrayList<ArtStock> ArtStocks, int ArtID) {

//        SELECT *, Article_PKU, `Article_Lib` FROM ArtStocks, Articles WHERE ArtStock_ArticleID = ArticleID

        ArtStocks.clear();

        final String aSQL = "SELECT ArtStocks.*, Article_PKU, Article_Lib FROM ArtStocks,Articles WHERE ArtStock_ArticleID = ArticleID AND ArtStock_ArticleID = " + ArtID + " order by ArtStock_ArticleID, " +
                "ArtStock_ParamStock_TYPEID  ," +
                "ArtStock_ParamStock_TAILLEID," +
                "ArtStock_ParamStock_PASXID  ," +
                "ArtStock_ParamStock_PASYID  ," +
                "ArtStock_ParamStock_POLARITEID," +
                "ArtStock_ParamEmbID        ," +
                "ArtStock_ParamRayID        ," +
                "ArtStock_NoEmbID";

        System.out.println("ReadServer_ArtStocks > " + aSQL);


        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;



                JSONArray data = json.getJSONArray("data");



                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    String ArtStockID = jsonobject.getString("ArtStockID");
                    int iArtStockID = Integer.parseInt(ArtStockID);
                    String Article_PKU = jsonobject.getString("ArtStockID");
                    String Article_Lib = jsonobject.getString("ArtStockID");

                    String ArtStock_ArticleID = jsonobject.getString("ArtStock_ArticleID");
                    int iArtStock_ArticleID = Integer.parseInt(ArtStock_ArticleID);
                    int ArtStock_ParamStock_TYPEID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_TYPEID"));
                    int ArtStock_ParamStock_TAILLEID = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_TAILLEID"));
                    int ArtStock_ParamStock_PASXID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_PASXID"));
                    int ArtStock_ParamStock_PASYID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_PASYID"));
                    int ArtStock_ParamStock_POLARITEID = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_POLARITEID"));
                    int ArtStock_ParamEmbID         = Integer.parseInt(jsonobject.getString("ArtStock_ParamEmbID"));
                    int ArtStock_ParamRayID         = Integer.parseInt(jsonobject.getString("ArtStock_ParamRayID"));
                    String ArtStock_NoEmbID = jsonobject.getString("ArtStock_NoEmbID");
                    int ArtStock_Stock         = Integer.parseInt(jsonobject.getString("ArtStock_Stock"));
                    ArtStock wArtStock = new ArtStock(iArtStockID, iArtStock_ArticleID, ArtStock_ParamStock_TYPEID, ArtStock_ParamStock_TAILLEID, ArtStock_ParamStock_PASXID  , ArtStock_ParamStock_PASYID  , ArtStock_ParamStock_POLARITEID, ArtStock_ParamEmbID        , ArtStock_ParamRayID        , ArtStock_NoEmbID           , ArtStock_Stock, Article_PKU, Article_Lib);
                    ArtStocks.add(wArtStock);
                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }
    public static boolean ReadServer_ArtStocksAll(ArrayList<ArtStock> ArtStocks) {

        ArtStocks.clear();

        final String aSQL = "SELECT ArtStocks.*, Article_PKU, Article_Lib FROM ArtStocks,Articles WHERE ArtStock_ArticleID = ArticleID  order by ArtStock_ArticleID, " +
                "ArtStock_ParamStock_TYPEID  ," +
                "ArtStock_ParamStock_TAILLEID," +
                "ArtStock_ParamStock_PASXID  ," +
                "ArtStock_ParamStock_PASYID  ," +
                "ArtStock_ParamStock_POLARITEID," +
                "ArtStock_ParamEmbID        ," +
                "ArtStock_ParamRayID        ," +
                "ArtStock_NoEmbID";

        System.out.println("ReadServer_ArtStocks > " + aSQL);



        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;



                JSONArray data = json.getJSONArray("data");



                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    String ArtStockID = jsonobject.getString("ArtStockID");

                    String Article_PKU = jsonobject.getString("Article_PKU");
                    String Article_Lib = jsonobject.getString("Article_Lib");

                    int iArtStockID = Integer.parseInt(ArtStockID);
                    String ArtStock_ArticleID = jsonobject.getString("ArtStock_ArticleID");
                    int iArtStock_ArticleID = Integer.parseInt(ArtStock_ArticleID);
                    int ArtStock_ParamStock_TYPEID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_TYPEID"));
                    int ArtStock_ParamStock_TAILLEID = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_TAILLEID"));
                    int ArtStock_ParamStock_PASXID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_PASXID"));
                    int ArtStock_ParamStock_PASYID   = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_PASYID"));
                    int ArtStock_ParamStock_POLARITEID = Integer.parseInt(jsonobject.getString("ArtStock_ParamStock_POLARITEID"));
                    int ArtStock_ParamEmbID         = Integer.parseInt(jsonobject.getString("ArtStock_ParamEmbID"));
                    int ArtStock_ParamRayID         = Integer.parseInt(jsonobject.getString("ArtStock_ParamRayID"));
                    String ArtStock_NoEmbID = jsonobject.getString("ArtStock_NoEmbID");

                    int ArtStock_Stock         = 0;
                    if (jsonobject.getString("ArtStock_Stock") != "null")
                         ArtStock_Stock = Integer.parseInt(jsonobject.getString("ArtStock_Stock"));

                    ArtStock wArtStock = new ArtStock(iArtStockID, iArtStock_ArticleID, ArtStock_ParamStock_TYPEID, ArtStock_ParamStock_TAILLEID, ArtStock_ParamStock_PASXID  , ArtStock_ParamStock_PASYID  , ArtStock_ParamStock_POLARITEID, ArtStock_ParamEmbID        , ArtStock_ParamRayID        , ArtStock_NoEmbID           , ArtStock_Stock, Article_PKU, Article_Lib);
                    ArtStocks.add(wArtStock);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean AddServer_ArtStocks(  int ArtID) {


        final String aSQL = "INSERT INTO ArtStocks (ArtStock_ArticleID ) VALUES ( " + ArtID + " )";
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("AddServer_ArtStocks " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
                public void run() {
                    API_Post("insert", aSQL, sbReturn);
                }
            });
            wAPI_Post.start();
            try {
                wAPI_Post.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean UpdateServer_ArtStocks(ArtStock artStock) {
        final String aSQL = "UPDATE ArtStocks SET ArtStock_ArticleID = " + artStock.ArtStock_ArticleID +
                ", ArtStock_ParamStock_TYPEID = " + artStock.ArtStock_ParamStock_TYPEID +
                ", ArtStock_ParamStock_TAILLEID = " + artStock.ArtStock_ParamStock_TAILLEID +
                ", ArtStock_ParamStock_PASXID = " + artStock.ArtStock_ParamStock_PASXID +
                ", ArtStock_ParamStock_PASYID = " + artStock.ArtStock_ParamStock_PASYID +
                ", ArtStock_ParamStock_POLARITEID = " + artStock.ArtStock_ParamStock_POLARITEID +
                ", ArtStock_ParamEmbID = " + artStock.ArtStock_ParamEmbID +
                ", ArtStock_ParamRayID = " + artStock.ArtStock_ParamRayID +
                ", ArtStock_NoEmbID = '" + artStock.ArtStock_NoEmbID +
                "',ArtStock_Stock = " + artStock.ArtStock_Stock + " WHERE ArtStockID = " + artStock.ArtStockID;
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("UpdateServer_ArtStocks " + aSQL);

            Thread wAPI_Post = new Thread(new Runnable() {
                public void run() {
                    API_Post("upddel", aSQL, sbReturn);
                }
            });
            wAPI_Post.start();
            try {
                wAPI_Post.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }





    public static boolean UpdateServer_ArtStocks_Stock1(int ArtStockID) {
        final String aSQL = "UPDATE ArtStocks SET ArtStock_Stock = (SELECT SUM(b.ArtStockMvt_Qte) FROM ArtStockMvts AS b WHERE ArtStockID = ArtStockMvt_ArtStockID) Where ArtStock_ArticleID = " + ArtStockID;

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("UpdateServer_ArtStocks_Stock1 " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static boolean UpdateServer_ArtStocks_Stock2(int ArtStockID) {
        final String aSQL = "UPDATE ArtStocks SET ArtStock_Stock = 0 Where ArtStock_Stock = 'NULL' AND ArtStock_ArticleID = " + ArtStockID;

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("UpdateServer_ArtStocks_Stock2 " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }


    public static boolean DeleteServer_ArtStocks(int ArtStockID) {
        final String aSQL = "DELETE FROM ArtStocks WHERE ArtStockID = " + ArtStockID;

        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("DeleteServer_ArtStocks " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }


    //*************************************
    //*************************************
    //************* ArtStockMvtS **********
    //*************************************
    //*************************************

    public static boolean ReadServer_ArtStockMvts(ArrayList<ArtStockMvt> ArtStockMvts, int ArtStockID) {

        ArtStockMvts.clear();
        final String aSQL = "SELECT ArtStockMvts.* FROM ArtStockMvts WHERE ArtStockMvt_ArtStockID = " + ArtStockID + " ORDER BY ArtStockMvt_Date DESC";
        System.out.println("ReadServer_ArtStockMvts > " + aSQL);
        final StringBuilder sbReturn = new StringBuilder();


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return false;



                JSONArray data = json.getJSONArray("data");


                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    String ArtStockMvtID = jsonobject.getString("ArtStockMvtID");
                    int iArtStockMvtID = Integer.parseInt(ArtStockMvtID);
                    int ArtStockMvt_ArtStockID   = Integer.parseInt(jsonobject.getString("ArtStockMvt_ArtStockID"));
                    int ArtStockMvt_ParamStock_TYPEMVTID = Integer.parseInt(jsonobject.getString("ArtStockMvt_ParamStock_TYPEMVTID"));
                    String ArtStockMvt_Origine = jsonobject.getString("ArtStockMvt_Origine");
                    String ArtStockMvt_Date = jsonobject.getString("ArtStockMvt_Date");
                    String ArtStockMvt_Libelle = jsonobject.getString("ArtStockMvt_Libelle");
                    int ArtStockMvt_Qte   = Integer.parseInt(jsonobject.getString("ArtStockMvt_Qte"));

                    ArtStockMvt wArtStockMvt = new ArtStockMvt(iArtStockMvtID, ArtStockMvt_ArtStockID, ArtStockMvt_ParamStock_TYPEMVTID, ArtStockMvt_Origine, ArtStockMvt_Date, ArtStockMvt_Libelle, ArtStockMvt_Qte);
                    ArtStockMvts.add(wArtStockMvt);

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            System.out.println("con fin");


            return true;

        }
        return false;

    }

    public static int ReadServer_ArtStockGet( int ArtStockID) {


        final String aSQL = "SELECT Sum(ArtStockMvt_Qte) Stock FROM ArtStockMvts WHERE ArtStockMvt_ArtStockID = " + ArtStockID ;

        System.out.println("ReadServer_ArtStockGet > " + aSQL);

        int Stock = 0;

        final StringBuilder sbReturn = new StringBuilder();

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return 0;



                JSONArray data = json.getJSONArray("data");


                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    if (!jsonobject.isNull("Stock")) {
                        if (jsonobject.has("Stock")) {
                            Stock = Integer.parseInt(jsonobject.getString("Stock"));
                        }
                    }

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return 0;
            }

            System.out.println("con fin");


            return Stock;

        }
        return 1;

    }


    public static boolean AddServer_ArtStockMvts(  int ArtStockMvt_ArtStockID, int ArtStockMvt_ParamStock_TYPEMVTID, String ArtStockMvt_Origine, String ArtStockMvt_Date, String ArtStockMvt_Libelle,  int ArtStockMvt_Qte) {

        final String aSQL = "INSERT INTO ArtStockMvts (ArtStockMvt_ArtStockID, ArtStockMvt_ParamStock_TYPEMVTID, ArtStockMvt_Origine, ArtStockMvt_Date ,ArtStockMvt_Libelle , ArtStockMvt_Qte) VALUES ( " + ArtStockMvt_ArtStockID + ", " + ArtStockMvt_ParamStock_TYPEMVTID + ", '" + ArtStockMvt_Origine + "', '" + ArtStockMvt_Date + "' , '" + ArtStockMvt_Libelle + "' , " + ArtStockMvt_Qte + ")";
        final StringBuilder sbReturn = new StringBuilder();

        System.out.println("AddServer_ArtStockMvts " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                //System.out.println("success " + success);

                if (success != 1)
                    return false;
                gLast_id = json.getInt("last_id");


            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }
            //System.out.println("con fin");
            return true;
        }
        return false;
    }

    public static boolean UpdateServer_ImportHA(ImportHA wImport) {

        String aSQL = "UPDATE Import SET QTE_REC = " + wImport.QTE_REC + " WHERE DossierID = " + wImport.DossierID + " AND LIGNE = " + wImport.LIGNE;
        StringBuilder sbReturn = new StringBuilder();
        System.out.println("UpdateServer_ImportHA " + aSQL);

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("insert", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());
                System.out.println(json.toString());
                int success = json.getInt("success");
                System.out.println("success " + success);
                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            ////System.out.println("con fin");


            return true;

        }
        return false;

    }




    //***************************************************************
    //***************************************************************
    //******************  Params  ************************************
    //***************************************************************
    //***************************************************************

    public static int ReadServer_Params_NoEmb() {


        final String aSQL = "SELECT * FROM Params WHERE Param = 'NoEmb'" ;

        System.out.println("ReadServer_Params > " + aSQL);

        int ValueNumber = 0;

        final StringBuilder sbReturn = new StringBuilder();

        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("select", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                System.out.println(json.toString());


                int success = json.getInt("success");
                if (success != 1)
                    return 0;



                JSONArray data = json.getJSONArray("data");


                for (int i = 0; i < data.length(); i++) {
                    JSONObject jsonobject = data.getJSONObject(i);
                    if (!jsonobject.isNull("ValueNumber")) {
                        if (jsonobject.has("ValueNumber")) {
                            ValueNumber = Integer.parseInt(jsonobject.getString("ValueNumber"));
                        }
                    }

                }

                //System.out.println("success " + success);
                //System.out.println("data " + data);

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return 0;
            }

            System.out.println("con fin");


            return ValueNumber;

        }
        return 1;

    }


    public static boolean UpdateServer_Params_NoEmb(  int ValueNumber) {

        final String aSQL = "UPDATE Params SET ValueNumber = " + ValueNumber + " WHERE Param = 'NoEmb'";
        final StringBuilder sbReturn = new StringBuilder();
        System.out.println("UpdateServer_Params_NoEmb " + aSQL);


        Thread wAPI_Post = new Thread(new Runnable() {
            public void run() {
                API_Post("upddel", aSQL, sbReturn);
            }
        });
        wAPI_Post.start();
        try {
            wAPI_Post.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (sbReturn.length() > 0) {
            JSONObject json = null;
            try {
                json = new JSONObject(sbReturn.toString());

                //System.out.println(json.toString());


                int success = json.getInt("success");
//                System.out.println("success " + success);

                if (success != 1)
                    return false;

            } catch (JSONException e) {
                System.err.println(">>>> ERROR JSONException");
                return false;
            }

            //System.out.println("con fin");


            return true;

        }
        return false;

    }




    //***************************************************************
    //***************************************************************
    //******************  S E R V E U R  ****************************
    //***************************************************************
    //***************************************************************

//    static public String Url = "31.207.36.95";
//    static public String Url = "82.66.63.57:6984/SNSE";
//    static public String SrvUrl = "http://" + Url + "/API_SNSE.php";

    static String Url = "https://gpao.snselec.com";
    static String SrvUrl = Url + "/API_SNSE.php";

//

//    http://82.66.63.57:6984
//    http://82.66.63.57:6984//API_SNSE.php



    public static boolean API_Post(String aType, String aSQL, StringBuilder sbReturn) {

        URL url = null;
        try {
            url = new URL(SrvUrl);
        } catch (MalformedURLException e) {
            System.err.println(">>>> ERROR MalformedURL " + SrvUrl);
            return false;
        }


        System.out.println(">>>> url " + url);



        URLConnection conn = null;
        try {
            conn = url.openConnection();
        } catch (IOException e) {
            System.err.println(">>>> ERROR openConnection");
            return false;
        }
        conn.setDoOutput(true);
        OutputStreamWriter writer = null;
        try {
            writer = new OutputStreamWriter(conn.getOutputStream());
        } catch (IOException e) {
            System.err.println(">>>> ERROR OutputStreamWriter");
            return false;
        }


        try {
            writer.write("type=" + aType + "&sql=" + aSQL);
            writer.flush();

        } catch (IOException e) {
            System.err.println(">>>> ERROR write SQL");
            return false;
        }


        BufferedReader reader = null;
        String line = null;


        try {
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

            while ((line = reader.readLine()) != null) {
                //System.out.println(line);
                sbReturn.append(line);
            }


        } catch (IOException e) {
            System.err.println(">>>> ERROR BufferedReader");
            return false;
        }

        try {
            reader.close();
            writer.close();
        } catch (IOException e) {
            System.err.println(">>>> ERROR Close");
            return false;
        }


        //System.out.println(sbReturn.toString());


        return true;
    }

    public static  String saveToInternalStorage(Context context, Bitmap bitmapImage, String Dir, String name){
        ContextWrapper cw = new ContextWrapper(context);
        File directory = cw.getDir(Dir, Context.MODE_PRIVATE);
        File mypath=new File(directory,name);


        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(mypath);
            bitmapImage.compress(Bitmap.CompressFormat.JPEG, 100, fos);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return directory.getAbsolutePath();
    }

    public static  Bitmap loadImageFromStorage(Context context, String Dir, String name)
    {
        Bitmap b = null;
        try {

            ContextWrapper cw = new ContextWrapper(context);
            File directory = cw.getDir(Dir, Context.MODE_PRIVATE);
            File f=new File(directory,name);
            b = BitmapFactory.decodeStream(new FileInputStream(f));
        }
        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        }
        return b;
    }

}
