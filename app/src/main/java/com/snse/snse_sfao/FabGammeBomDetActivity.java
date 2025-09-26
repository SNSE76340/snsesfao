package com.snse.snse_sfao;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.FabResultBom;
import com.snse.snse_sfao.Data.Import;
import com.snse.snse_sfao.Data.ImportHA;
import com.snse.snse_sfao.Data.ImportRes;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

/*
RnClick MANQUE ?  1 R2
json {"success":1,"sql":"UPDATE FabResult SET FabResult_Result = 2, FabResult_ResultCommentaire = '' WHERE FabResult_CodeOF = '09072021' AND FabResult_ProcessID = 1 AND FabResult_Type = 3 AND FabResult_ProcessDetID = 8 AND FabResult_CarteID = 'SNSE_36BA www.snselec.com'"}

RnClick CARTE EFFACEE ?  0 R1
json {"success":1,"sql":"UPDATE FabResult SET FabResult_Result = 1, FabResult_ResultCommentaire = '' WHERE FabResult_CodeOF = '09072021' AND FabResult_ProcessID = 1 AND FabResult_Type = 3 AND FabResult_ProcessDetID = 1 AND FabResult_CarteID = 'SNSE_36BA www.snselec.com'"}
*/

public class FabGammeBomDetActivity extends AppCompatActivity {

    TextView tvTitle, tvTitle2, tvProcess, tvCard, tvLigne;
    ListView lfEntree, lfEnt;
    LinearLayout llSaisie;
    Button buttonOK, buttonNOK, buttonMem, buttonRest;
    EditText edRes;
    private ArrayList<ImportRes> Imports = new ArrayList<>();
    int ImportID = -1;

    ArrayList<HashMap<String,String>> lf2lEnt = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter saEnt;

    ArrayList<FabResultBom> FabResultBoms = new ArrayList<>();
    ArrayList<FabResultBom> FabResultBomsMR = new ArrayList<>();


    ArrayList<HashMap<String,String>> lf2l = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter sa;

    boolean AffRST = false;
    int fOKNOK = 0;
    int FabResultBomID;
    int SelImport = -1;

    ArrayList<ImportHA> wImportHAs = new ArrayList<>();


    AdapterView wAdapterView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fabgamme_bomdet);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom );

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant );

        tvProcess = findViewById(R.id.tvProcess);
        tvProcess.setText(Global.dprocess.Process_Nom);

        tvCard = findViewById(R.id.tvCard);
        tvCard.setText(Global.CardID);

        llSaisie = findViewById(R.id.llSaisie);
        llSaisie.setVisibility(View.INVISIBLE);
        tvLigne = findViewById(R.id.tvLigne);

        buttonMem = findViewById(R.id.buttonMem);
        buttonRest = findViewById(R.id.buttonRest);

        buttonOK = findViewById(R.id.buttonOK);
        buttonNOK = findViewById(R.id.buttonNOK);


        DbTools.ReadServer_FabResultBom( FabResultBomsMR, Global.FabResultID, Global.dossier.DossierID, -1) ;


        AffRST = (FabResultBomsMR.size() > 0);


        DbTools.ReadServer_DossiersImportHA(wImportHAs,  Global.dossier.DossierID);

        edRes = findViewById(R.id.edRes);
        edRes.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER))
                {
                    if (FabResultBomID ==-1)
                    {
                        DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE, ImportID, fOKNOK, edRes.getText().toString()) ;
                    }
                    else
                    {
                        DbTools.UpdateServer_FabResultBom( FabResultBomID, fOKNOK, edRes.getText().toString());
                    }

                    Imports.get(SelImport).FabResultBom_ResultCommentaire = edRes.getText().toString();
                    Imports.get(SelImport).FabResultBom_Result = fOKNOK;
                    llSaisie.setVisibility(View.VISIBLE);

                    AlimList();
                    return true;
                }
                return false;
            }
        });


        HashMap<String,String> item;
        item = new HashMap<String,String>();
        item.put( "col1", "XYR");
        item.put( "col2", "Nom");
        item.put( "col3", "Qte" );
        item.put( "col4", "Boitier" );
        item.put( "col5", "Synth." );
        item.put( "col6", "Résultat" );
        lf2lEnt.add( item );

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent6colsb,
                new String[] { "col1","col2","col3","col4" ,"col5","col6" },
                new int[] {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);



        lfEntree = (ListView) findViewById(R.id.lfEntree);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.detfabbomdet,
                new String[] { "col1","col2","col3","col4" ,"col5","col6","col7","col8" },
                new int[] {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF, R.id.ColG, R.id.ColH});
        lfEntree.setAdapter(sa);

        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id) {
                wAdapterView = adpterView;
                for(int a = 0; a < adpterView.getChildCount(); a++)
                {
                    adpterView.getChildAt(a).setBackgroundColor(Color.TRANSPARENT);
                }
                view.setBackgroundColor(0xFF660066);

                SelImport = position;
                ImportRes wImport = Imports.get(SelImport);

                ImportID = wImport.ImportID;
                llSaisie.setVisibility(View.VISIBLE);


                DbTools.ReadServer_FabResultBom( FabResultBoms, Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE ) ;

                FabResultBomID =-1;
                fOKNOK = 0;
                edRes.setText("");

                for (FabResultBom fabResultBom : FabResultBoms)
                    {
                        if (fabResultBom.FabResultBom_ImportID == ImportID)
                        {
                            fOKNOK = fabResultBom.FabResultBom_Result;
                            edRes.setText(fabResultBom.FabResultBom_ResultCommentaire);
                            FabResultBomID = fabResultBom.FabResultBomID;
                            System.out.println("ImportID " + ImportID + " " + fOKNOK + " " + fabResultBom.FabResultBom_ResultCommentaire);
                            break;
                        }
                    }
                System.out.println("ImportID " + ImportID + " " + fOKNOK + " " + edRes.getText().toString());
                System.out.println("ReadServer_FabResultBom " + FabResultBomID);
                AffOKNOK();
                }
        });
    }

    void AffOKNOK()
    {
        if (fOKNOK == 1)
        {
            buttonOK.setBackgroundColor(0xFF00BB00);
            buttonNOK.setBackgroundColor(0xFF660000);
        }
        else if (fOKNOK == 2)
        {
            buttonOK.setBackgroundColor(0xFF006600);
            buttonNOK.setBackgroundColor(0xFFBB0000);
        }
        else
        {
            buttonOK.setBackgroundColor(0xFF006600);
            buttonNOK.setBackgroundColor(0xFF660000);
        }
    }

    void AlimList(){

        tvLigne.setText(" : "+ Global.importHA.LIGNE );

        FabGammeBomDetActivity.this.runOnUiThread(new Runnable() {
            public void run() {


                int wSelImport =  lfEntree.getSelectedItemPosition();

                lf2l.clear();
                for (ImportRes Import : Imports) {

                    String XYR = Import.PANDP_FINAL_X + "/" +Import.PANDP_FINAL_Y + "/" + Import.PANDP_FINAL_R;
                    String Mont = String.valueOf(Import.CROSS_MONTER);
                    String Comm = Import.FabResultBom_ResultCommentaire;


                    System.out.println("Comm " + Comm);


                    HashMap<String,String> item;
                    item = new HashMap<String,String>();

                    item.put( "col1", XYR);
                    item.put( "col2", Import.NOM_COMPOSANT);
                    item.put( "col3", Mont);
                    item.put( "col4", Import.BOITER);
                    item.put( "col5", Import.SYNTHESE);
                    item.put( "col6", Comm);

                    if (Import.FabResultBom_Result == 1)
                    {
                        item.put( "col7", "          ");
                        item.put( "col8", "");

                    }
                    else if (Import.FabResultBom_Result == 2)
                    {
                        item.put( "col7", "");
                        item.put( "col8", "          ");
                    }
                    else
                    {
                        item.put( "col7", "");
                        item.put( "col8", "");
                    }





                    lf2l.add( item );

                }
                System.out.println("lf2l " + lf2l.size());
                lfEntree.setAdapter(sa);

                lfEntree.refreshDrawableState();
                lfEntree.setSelection(wSelImport);





                for(int a = 0; a < wAdapterView.getChildCount(); a++)
                {
                    if (a == wSelImport)
                        wAdapterView.getChildAt(a).setBackgroundColor(0xFF660066);
                    else
                       wAdapterView.getChildAt(a).setBackgroundColor(Color.TRANSPARENT);
                }





            }
        });



    }


    @Override
    public void onResume() {
        super.onResume();

        System.out.println("CALL RefreshScreen "  );

        RefreshScreen();
    }

    void RefreshScreen() {
        try {
            System.out.println("CALL ReadServer_DossiersImport "  );
            DbTools.ReadServer_DossiersImport(Imports,  Global.dossier.DossierID, Global.importHA.LIGNE);
            AlimList();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


        public void BtnClick(View view) {
        Button wBtn = (Button)view;
        System.out.println("BtnClick " + wBtn.getTag());

        String Comm = "";

        if (wBtn.getTag().toString().equals("1"))
        {
            fOKNOK = 1;
            Comm = "[OK]  " + edRes.getText().toString();
        }
        else if (wBtn.getTag().toString().equals("2"))
        {
            fOKNOK = 2;
            Comm = "[NOK] " + edRes.getText().toString();
        }

        AffOKNOK();
        if (FabResultBomID ==-1)
        {
            DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE, ImportID, fOKNOK, edRes.getText().toString()) ;
        }
        else
        {
            DbTools.UpdateServer_FabResultBom( FabResultBomID, fOKNOK, edRes.getText().toString());
        }

        Imports.get(SelImport).FabResultBom_ResultCommentaire = edRes.getText().toString();
        Imports.get(SelImport).FabResultBom_Result = fOKNOK;
        llSaisie.setVisibility(View.VISIBLE);

        AlimList();

    }

    public void BtnClickMR(View view) {

        Button wBtn = (Button)view;
        System.out.println("BtnClickMR " + wBtn.getTag());

        if (wBtn.getTag().toString().equals("1")) // buttonMem
        {

            DbTools.ReadServer_FabResultBom( FabResultBomsMR, Global.FabResultID, Global.dossier.DossierID, -1) ;
            if (FabResultBomsMR.size() == 0)
            {
                System.out.println("AddServer_FabResultBom fOKNOK " + fOKNOK);
                DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, -1, -1, fOKNOK, edRes.getText().toString()) ;
            }
            else
            {
                System.out.println("UpdateServer_FabResultBom fOKNOK " + fOKNOK);
                DbTools.UpdateServer_FabResultBom( FabResultBomsMR.get(0).FabResultBomID, fOKNOK, edRes.getText().toString());
            }
            AffRST= true;
        }
        else if (wBtn.getTag().toString().equals("2")) //buttonRest
        {


            DbTools.ReadServer_FabResultBom( FabResultBomsMR, Global.FabResultID, Global.dossier.DossierID, -1) ;
            FabResultBom  fabResultBomsMR = FabResultBomsMR.get(0);

            int wOKNOK = fabResultBomsMR.FabResultBom_Result;
            edRes.setText(fabResultBomsMR.FabResultBom_ResultCommentaire);

            System.out.println("RST wOKNOK " + wOKNOK + " " + fOKNOK);


            if (FabResultBomID == -1)
            {
                System.out.println("AddServer_FabResultBom Global.importHA.LIGNE " + Global.importHA.LIGNE);
                DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE, ImportID, wOKNOK, edRes.getText().toString()) ;
            }
            else
            {
                System.out.println("UpdateServer_FabResultBom ");
                DbTools.UpdateServer_FabResultBom( FabResultBomID, wOKNOK, edRes.getText().toString());
            }

            fOKNOK = wOKNOK;
            AffOKNOK();
            Imports.get(SelImport).FabResultBom_ResultCommentaire = edRes.getText().toString();
            Imports.get(SelImport).FabResultBom_Result = fOKNOK;
            AlimList();

        }




    }



    void AffMR()
    {
        if (AffRST)
            buttonRest.setVisibility(View.VISIBLE);
        else
            buttonRest.setVisibility(View.INVISIBLE);

    }

    public void moinsClick(View view)
    {
        int wLigne = -1;
        int i = 0;
        for (ImportHA importHA : wImportHAs) {

            if (importHA.LIGNE == Global.importHA.LIGNE)
            {
                if (wLigne >= 0)
                {
                    Global.importHA.LIGNE = wLigne;
                    tvLigne.setText(" : "+ wLigne);
                    DbTools.SelLine = i;
                    RefreshScreen();
                }

                break;
            }
            wLigne =  importHA.LIGNE;
            i++;
        }
    }



    public void plusClick(View view)
    {
        boolean TRV = false;
        int i = 0;

        for (ImportHA importHA : wImportHAs) {

            if (TRV)
            {
                Global.importHA.LIGNE = importHA.LIGNE;
                tvLigne.setText(" : "+ importHA.LIGNE );
                DbTools.SelLine = i;

                RefreshScreen();

                break;
            }

            if (importHA.LIGNE == Global.importHA.LIGNE)
            {
                TRV = true;
            }
            i++;

        }





    }
}
