package com.snse.snse_sfao;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import com.snse.snse_sfao.Data.ArtStock;
import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.FeederStock;
import com.snse.snse_sfao.Data.ParamsFams;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;

public class VidMacDetActivity extends AppCompatActivity {

    TextView tvTitle;
    TextView tvStock1, tvStock2, tvStock3, tvStock4, tvStock5;
    EditText etQte1, etQte2, etQte3, etQte4, etQte5;
    Button BtnSuppr1, BtnSuppr2 ,BtnSuppr3 ,BtnSuppr4 ,BtnSuppr5;

    int TMPArtStockID = 0;
    int ArtStockID1, ArtStockID2, ArtStockID3, ArtStockID4, ArtStockID5;
    boolean ArtStockID1d = false;
    boolean ArtStockID2d = false;
    boolean ArtStockID3d = false;
    boolean ArtStockID4d = false;
    boolean ArtStockID5d = false;



    ArrayList<FeederStock> FeederStocks = new ArrayList<>();
    public static ArrayList<ParamsFams> paramsFamsFeeder = new ArrayList<>();
    public static ArrayList<ArtStock> ArtStocks = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vidmac_det);




        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Feeders);


        tvStock1 = findViewById(R.id.tvStock1);
        tvStock1.setVisibility(View.INVISIBLE);
        etQte1 = findViewById(R.id.etQte1);
        etQte1.setVisibility(View.INVISIBLE);
        BtnSuppr1 = findViewById(R.id.BtnSuppr1);
        BtnSuppr1.setVisibility(View.INVISIBLE);

        tvStock2 = findViewById(R.id.tvStock2);
        tvStock2.setVisibility(View.INVISIBLE);
        etQte2 = findViewById(R.id.etQte2);
        etQte2.setVisibility(View.INVISIBLE);
        BtnSuppr2 = findViewById(R.id.BtnSuppr2);
        BtnSuppr2.setVisibility(View.INVISIBLE);

        tvStock3 = findViewById(R.id.tvStock3);
        tvStock3.setVisibility(View.INVISIBLE);
        etQte3 = findViewById(R.id.etQte3);
        etQte3.setVisibility(View.INVISIBLE);
        BtnSuppr3 = findViewById(R.id.BtnSuppr3);
        BtnSuppr3.setVisibility(View.INVISIBLE);

        tvStock4 = findViewById(R.id.tvStock4);
        tvStock4.setVisibility(View.INVISIBLE);
        etQte4 = findViewById(R.id.etQte4);
        etQte4.setVisibility(View.INVISIBLE);
        BtnSuppr4 = findViewById(R.id.BtnSuppr4);
        BtnSuppr4.setVisibility(View.INVISIBLE);

        tvStock5 = findViewById(R.id.tvStock5);
        tvStock5.setVisibility(View.INVISIBLE);
        etQte5 = findViewById(R.id.etQte5);
        etQte5.setVisibility(View.INVISIBLE);
        BtnSuppr5 = findViewById(R.id.BtnSuppr5);
        BtnSuppr5.setVisibility(View.INVISIBLE);


        DbTools.ReadServer_ParamsFams(paramsFamsFeeder, "Feeder");
        DbTools.ReadServer_ArtStocksAll(ArtStocks);

        int FeederStock_ArtStockID = Global.feederStocksSave.FeederStock_ArtStockID;
        TMPArtStockID = 0;
        for (ArtStock artStock : ArtStocks) {
            if (artStock.ArtStockID == FeederStock_ArtStockID)
            {
                TMPArtStockID = artStock.ArtStock_ArticleID;
                break;
            }
        }

        LoadData();


        Button btnDismiss = (Button) findViewById(R.id.dismiss);
        btnDismiss.setOnClickListener(new Button.OnClickListener() {

            @Override
            public void onClick(View v) {

                finish();

            }
        });


        Button btcrt = (Button) findViewById(R.id.btcrt);
        btcrt.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View v) {



                if (etQte1.getVisibility() == View.VISIBLE && !etQte1.getText().toString().equals(""))
                    {
                    String tQte = etQte1.getText().toString();
                    int wArtStockID = ArtStockID1;

                    System.out.println("wArtStockID " + wArtStockID);
                    int iQte = Integer.parseInt(tQte);
                    String wRem = "VIDAGE MACHINE" ;
                    Date DateNow = new Date(System.currentTimeMillis());
                    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    String sDateNow = dateFormat.format(DateNow);
                    String wOri =  Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + " [" + Global.Feeders + "]";
                    DbTools.AddServer_ArtStockMvts(  wArtStockID,  49,   wOri ,  sDateNow, wRem , iQte);
                        if (ArtStockID1 > 0) DbTools.DeleteServer_FeederStock(ArtStockID1, Global.feederStocksSave.FeederStock_FeederID);
                        if (ArtStockID2 > 0) DbTools.DeleteServer_FeederStock(ArtStockID2, Global.feederStocksSave.FeederStock_FeederID);
                        if (ArtStockID3 > 0) DbTools.DeleteServer_FeederStock(ArtStockID3, Global.feederStocksSave.FeederStock_FeederID);
                        if (ArtStockID4 > 0) DbTools.DeleteServer_FeederStock(ArtStockID4, Global.feederStocksSave.FeederStock_FeederID);
                        if (ArtStockID5 > 0) DbTools.DeleteServer_FeederStock(ArtStockID5, Global.feederStocksSave.FeederStock_FeederID);
                    }

                if (etQte2.getVisibility() == View.VISIBLE && !etQte2.getText().toString().equals(""))
                {
                    String tQte = etQte2.getText().toString();
                    int wArtStockID = ArtStockID2;
                    System.out.println("wArtStockID " + wArtStockID);
                    int iQte = Integer.parseInt(tQte);
                    String wRem = "VIDAGE MACHINE" ;
                    Date DateNow = new Date(System.currentTimeMillis());
                    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    String sDateNow = dateFormat.format(DateNow);
                    String wOri =  Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + " [" + Global.Feeders + "]";
                    DbTools.AddServer_ArtStockMvts(  wArtStockID,  49,   wOri ,  sDateNow, wRem , iQte);
                    DbTools.DeleteServer_FeederStock(wArtStockID, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID1 > 0) DbTools.DeleteServer_FeederStock(ArtStockID1, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID2 > 0) DbTools.DeleteServer_FeederStock(ArtStockID2, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID3 > 0) DbTools.DeleteServer_FeederStock(ArtStockID3, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID4 > 0) DbTools.DeleteServer_FeederStock(ArtStockID4, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID5 > 0) DbTools.DeleteServer_FeederStock(ArtStockID5, Global.feederStocksSave.FeederStock_FeederID);
                }

                if (etQte3.getVisibility() == View.VISIBLE && !etQte3.getText().toString().equals(""))
                {
                    String tQte = etQte3.getText().toString();
                    int wArtStockID = ArtStockID3;
                    System.out.println("wArtStockID " + wArtStockID);
                    int iQte = Integer.parseInt(tQte);
                    String wRem = "VIDAGE MACHINE" ;
                    Date DateNow = new Date(System.currentTimeMillis());
                    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    String sDateNow = dateFormat.format(DateNow);
                    String wOri =  Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + " [" + Global.Feeders + "]";
                    DbTools.AddServer_ArtStockMvts(  wArtStockID,  49,   wOri ,  sDateNow, wRem , iQte);
                    DbTools.DeleteServer_FeederStock(wArtStockID, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID1 > 0) DbTools.DeleteServer_FeederStock(ArtStockID1, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID2 > 0) DbTools.DeleteServer_FeederStock(ArtStockID2, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID3 > 0) DbTools.DeleteServer_FeederStock(ArtStockID3, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID4 > 0) DbTools.DeleteServer_FeederStock(ArtStockID4, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID5 > 0) DbTools.DeleteServer_FeederStock(ArtStockID5, Global.feederStocksSave.FeederStock_FeederID);
                }

                if (etQte4.getVisibility() == View.VISIBLE && !etQte4.getText().toString().equals(""))
                {
                    String tQte = etQte4.getText().toString();
                    int wArtStockID = ArtStockID4;
                    System.out.println("wArtStockID " + wArtStockID);
                    int iQte = Integer.parseInt(tQte);
                    String wRem = "VIDAGE MACHINE" ;
                    Date DateNow = new Date(System.currentTimeMillis());
                    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    String sDateNow = dateFormat.format(DateNow);
                    String wOri =  Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + " [" + Global.Feeders + "]";
                    DbTools.AddServer_ArtStockMvts(  wArtStockID,  49,   wOri ,  sDateNow, wRem , iQte);
                    DbTools.DeleteServer_FeederStock(wArtStockID, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID1 > 0) DbTools.DeleteServer_FeederStock(ArtStockID1, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID2 > 0) DbTools.DeleteServer_FeederStock(ArtStockID2, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID3 > 0) DbTools.DeleteServer_FeederStock(ArtStockID3, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID4 > 0) DbTools.DeleteServer_FeederStock(ArtStockID4, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID5 > 0) DbTools.DeleteServer_FeederStock(ArtStockID5, Global.feederStocksSave.FeederStock_FeederID);
                }

                if (etQte5.getVisibility() == View.VISIBLE && !etQte5.getText().toString().equals(""))
                {
                    String tQte = etQte5.getText().toString();
                    int wArtStockID = ArtStockID5;

                    int iQte = Integer.parseInt(tQte);
                    String wRem = "VIDAGE MACHINE" ;
                    Date DateNow = new Date(System.currentTimeMillis());
                    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    String sDateNow = dateFormat.format(DateNow);
                    String wOri =  Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.dossier.Dossier_Ref + " [" + Global.Feeders + "]";
                    DbTools.AddServer_ArtStockMvts(  wArtStockID,  49,   wOri ,  sDateNow, wRem , iQte);
                    DbTools.DeleteServer_FeederStock(wArtStockID, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID1 > 0) DbTools.DeleteServer_FeederStock(ArtStockID1, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID2 > 0) DbTools.DeleteServer_FeederStock(ArtStockID2, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID3 > 0) DbTools.DeleteServer_FeederStock(ArtStockID3, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID4 > 0) DbTools.DeleteServer_FeederStock(ArtStockID4, Global.feederStocksSave.FeederStock_FeederID);
                    if (ArtStockID5 > 0) DbTools.DeleteServer_FeederStock(ArtStockID5, Global.feederStocksSave.FeederStock_FeederID);
                }

                if (ArtStockID1d) DbTools.DeleteServer_ArtStocks( ArtStockID1);LoadData();
                if (ArtStockID2d) DbTools.DeleteServer_ArtStocks( ArtStockID2);LoadData();
                if (ArtStockID3d) DbTools.DeleteServer_ArtStocks( ArtStockID3);LoadData();
                if (ArtStockID4d) DbTools.DeleteServer_ArtStocks( ArtStockID4);LoadData();
                if (ArtStockID5d) DbTools.DeleteServer_ArtStocks( ArtStockID5);LoadData();


                finish();


            }

        });
    }
    public void LoadData() {


        DbTools.UpdateServer_ArtStocks_Stock1(TMPArtStockID);
        DbTools.UpdateServer_ArtStocks_Stock2(TMPArtStockID);

        ArrayList<ArtStock> ArtStocksTmp = new ArrayList<>();
        DbTools.ReadServer_ArtStocks(ArtStocksTmp, TMPArtStockID);

        tvStock1.setVisibility(View.INVISIBLE);
        etQte1.setVisibility(View.INVISIBLE);
        BtnSuppr1.setVisibility(View.INVISIBLE);

        tvStock2.setVisibility(View.INVISIBLE);
        etQte2.setVisibility(View.INVISIBLE);
        BtnSuppr2.setVisibility(View.INVISIBLE);

        tvStock3.setVisibility(View.INVISIBLE);
        etQte3.setVisibility(View.INVISIBLE);
        BtnSuppr3.setVisibility(View.INVISIBLE);

        tvStock4.setVisibility(View.INVISIBLE);
        etQte4.setVisibility(View.INVISIBLE);
        BtnSuppr4.setVisibility(View.INVISIBLE);

        tvStock5.setVisibility(View.INVISIBLE);
        etQte5.setVisibility(View.INVISIBLE);
        BtnSuppr5.setVisibility(View.INVISIBLE);

        ArtStockID1 = 0;
        ArtStockID2 = 0;
        ArtStockID3 = 0;
        ArtStockID4 = 0;
        ArtStockID5 = 0;



        int i = 1;
        for (ArtStock artStock : ArtStocksTmp) {
            String wparamsFamsTYPEID = DbTools.getparamsFamsTYPEID(artStock.ArtStock_ParamStock_TYPEID);
            String wparamsFamsTAILLEID = DbTools.getparamsFamsTAILLEID(artStock.ArtStock_ParamStock_TAILLEID);
            String wparamsFamsPASXID = DbTools.getparamsFamsPASXID(artStock.ArtStock_ParamStock_PASXID);
            String wparamsFamsPASYID = DbTools.getparamsFamsPASYID(artStock.ArtStock_ParamStock_PASYID);
            String wparamsFamsPOLARITE = DbTools.getparamsFamsPOLARITE(artStock.ArtStock_ParamStock_POLARITEID);
            String wparamsFamsEmb = DbTools.getparamsFamsEmb(artStock.ArtStock_ParamEmbID);
            String wparamsFamsRay = DbTools.getparamsFamsRay(artStock.ArtStock_ParamRayID);
            String paramsFamsValue = wparamsFamsTYPEID + "_" +
                    wparamsFamsTAILLEID + "_" +
                    wparamsFamsPASXID + "_" +
                    wparamsFamsPASYID + "_" +
                    wparamsFamsPOLARITE + "_" +
                    wparamsFamsEmb + "_" +
                    wparamsFamsRay + "_" +
                    artStock.ArtStock_NoEmbID + "   (" +
                    artStock.ArtStock_Stock + ")";
            if (i == 1)
            {
                tvStock1.setText(paramsFamsValue);
                tvStock1.setVisibility(View.VISIBLE);
                etQte1.setVisibility(View.VISIBLE);
                if (artStock.ArtStock_Stock <= 0) BtnSuppr1.setVisibility(View.VISIBLE);
                ArtStockID1 = artStock.ArtStockID;
            }
            if (i == 2)
            {
                tvStock2.setText(paramsFamsValue);
                tvStock2.setVisibility(View.VISIBLE);
                etQte2.setVisibility(View.VISIBLE);
                if (artStock.ArtStock_Stock <= 0) BtnSuppr2.setVisibility(View.VISIBLE);
                ArtStockID2 = artStock.ArtStockID;
            }
            if (i == 3)
            {
                tvStock3.setText(paramsFamsValue);
                tvStock3.setVisibility(View.VISIBLE);
                etQte3.setVisibility(View.VISIBLE);
                if (artStock.ArtStock_Stock <= 0) BtnSuppr3.setVisibility(View.VISIBLE);
                ArtStockID3 = artStock.ArtStockID;
            }
            if (i == 4)
            {
                tvStock4.setText(paramsFamsValue);
                tvStock4.setVisibility(View.VISIBLE);
                etQte4.setVisibility(View.VISIBLE);
                if (artStock.ArtStock_Stock <= 0) BtnSuppr4.setVisibility(View.VISIBLE);
                ArtStockID4 = artStock.ArtStockID;
            }
            if (i == 5)
            {
                tvStock5.setText(paramsFamsValue);
                tvStock5.setVisibility(View.VISIBLE);
                etQte5.setVisibility(View.VISIBLE);
                if (artStock.ArtStock_Stock <= 0) BtnSuppr5.setVisibility(View.VISIBLE);
                ArtStockID5 = artStock.ArtStockID;
            }


            i++;

        }
    }


    @Override
    public void onResume() {
        super.onResume();
        LoadData();
    }

    public void AddonClick(View view) {
        Global.ArticleID = TMPArtStockID;
        Intent intent = new Intent(getApplicationContext(), CrtStockPointActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
    }

    public void Suppr1_onClick(View view) { ArtStockID1d = true; BtnSuppr1.setVisibility(View.INVISIBLE); }
    public void Suppr2_onClick(View view) { ArtStockID2d = true; BtnSuppr2.setVisibility(View.INVISIBLE); }
    public void Suppr3_onClick(View view) { ArtStockID3d = true; BtnSuppr3.setVisibility(View.INVISIBLE); }
    public void Suppr4_onClick(View view) { ArtStockID4d = true; BtnSuppr4.setVisibility(View.INVISIBLE); }
    public void Suppr5_onClick(View view) { ArtStockID5d = true; BtnSuppr5.setVisibility(View.INVISIBLE); }





}