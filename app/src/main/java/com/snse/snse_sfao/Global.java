package com.snse.snse_sfao;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

import com.snse.snse_sfao.Data.CdeLine;
import com.snse.snse_sfao.Data.Dossier;
import com.snse.snse_sfao.Data.FeederStock;
import com.snse.snse_sfao.Data.ImportHA;
import com.snse.snse_sfao.Data.dProcess;

import java.util.prefs.Preferences;

public class Global {

    static public String Cdeheader_CodeCde = "";
    static public int CdeHeaderID = 0;
    static public CdeLine cdeLine;
    static public ImportHA importHA;
    static public int importHA_iCde;
    static public Dossier dossier;
    static public dProcess dprocess;
    static public String CardID = "";
    static public int FabResultID;
    static public int FabResultIDMem;
    static public int ArtStockID;
    static public int ArtFourn_ArticleID;
    static public int ArticleID;

    static public String CardIDMem = "";



    static public Preferences prefs = Preferences.userNodeForPackage(Global.class);

    static public String Feeders = "";

    static public FeederStock feederStocksSave;

    static public void DisplayError(Context context, String aTitle, String aHeader, String aContent) {

        new AlertDialog.Builder(context)
                .setTitle(aTitle + " " + aHeader)
                .setMessage(aContent)
                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // Continue with delete operation
                    }
                })
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }




}
