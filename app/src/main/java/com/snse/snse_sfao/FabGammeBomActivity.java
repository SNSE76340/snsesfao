package com.snse.snse_sfao;

import android.content.Intent;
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
import com.snse.snse_sfao.Data.ImportHA;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;


/*

Si OK ligne
    > all bomdet = OK
    > Del all bomdet
    




 */




public class FabGammeBomActivity extends AppCompatActivity {

    TextView tvTitle, tvTitle2, tvProcess, tvCard;
    ListView lfDetail, lfEnt;
    LinearLayout llSaisie;
    Button buttonOK, buttonNOK, buttonMem, buttonRest;
    EditText edRes,edRech;



    ArrayList<HashMap<String,String>> lf2lEnt = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter saEnt;

    ArrayList<FabResultBom> FabResultBoms = new ArrayList<>();
    ArrayList<FabResultBom> FabResultBomsMR = new ArrayList<>();

    public static ArrayList<ImportHA> ImportHAsAff = new ArrayList<>();

    ArrayList<HashMap<String,String>> lf2l = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter sa;

    boolean AffRST = false;
    int fOKNOK = 0;
    int FabResultBomID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fabgamme_bom);

        DbTools.SelLine = -1;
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

        buttonMem = findViewById(R.id.buttonMem);
        buttonRest = findViewById(R.id.buttonRest);


        buttonOK = findViewById(R.id.buttonOK);
        buttonNOK = findViewById(R.id.buttonNOK);


        DbTools.ReadServer_FabResultBom( FabResultBomsMR, Global.FabResultID, Global.dossier.DossierID, -1) ;
        AffRST = (FabResultBomsMR.size() > 0);




        edRes = findViewById(R.id.edRes);
        edRes.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER))
                {
                    AffOKNOK();
                    System.out.println("edRes FabResultBomID " + FabResultBomID);

                    if (FabResultBomID ==-1)
                    {
                        System.out.println("AddServer_FabResultBom ");
                        DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE, -1, fOKNOK, edRes.getText().toString()) ;
                    }
                    else
                    {
                        System.out.println("UpdateServer_FabResultBom ");
                        DbTools.UpdateServer_FabResultBom( FabResultBomID, fOKNOK, edRes.getText().toString());
                    }
                    DbTools.DeleteServer_FabResultBom( Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE);

                    AlimList();
                return true;
                }
                return false;
            }
        });



        edRech = findViewById(R.id.edRech);
        edRech.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER))
                {
                    onResume();
                    return true;
                }
                return false;
            }
        });


        HashMap<String,String> item;
        item = new HashMap<String,String>();
        item.put( "col1", "LIGNE");
        item.put( "col2", "DESIGNATION");
        item.put( "col3", "REF FAB" );
        item.put( "col4", "REF FOURN" );
        item.put( "col5", "FOURN." );
        item.put( "col6", "N.M." );
        item.put( "col7", "QTE" );
        item.put( "col8", "FEEDER" );
        item.put( "col9", "QTE" );
        item.put( "col10", "SYNTHESE COMPOSANT" );
        item.put( "col11", "OK / NON OK" );
        item.put( "col12", "QTE" );

        lf2lEnt.add( item );

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.entfabbom,
                new String[] { "col1","col2","col3","col4" ,"col5","col6","col7","col8","col9","col10","col11","col12" },
                new int[] {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF, R.id.ColG, R.id.ColH, R.id.ColI, R.id.ColJ, R.id.ColK, R.id.ColL});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);



        lfDetail = (ListView) findViewById(R.id.lfDetail);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.detfabbom,
                new String[] { "col1",   "col2",   "col3",     "col4" ,   "col5",    "col6",    "col7",    "col8",    "col9",    "col10","col11","col12","col13","col14", "SelLine" , "warning" },
                new int[]    {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF, R.id.ColG, R.id.ColH, R.id.ColI, R.id.ColJ, R.id.ColK, R.id.ColL, R.id.ColM, R.id.ColN, R.id.SelLine, R.id.warning});
        lfDetail.setAdapter(sa);

        lfDetail.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id) {

                DbTools.SelLine = position;

                int iCde = position;
                Global.importHA = ImportHAsAff.get(iCde);
                llSaisie.setVisibility(View.VISIBLE);

                DbTools.ReadServer_FabResultBom( FabResultBoms, Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE ) ;

                FabResultBomID =-1;
                fOKNOK = 0;
                edRes.setText("");

                System.out.println("FabResultBoms.Size  " + FabResultBoms.size() + " FabResultBomID " + FabResultBomID );


                for (FabResultBom fabResultBom : FabResultBoms)
                    {

                        System.out.println("fabResultBom.FabResultBom_ImportID  " + fabResultBom.FabResultBom_ImportID );



                        if (fabResultBom.FabResultBom_ImportID == -1)
                        {
                            fOKNOK = fabResultBom.FabResultBom_Result;
                            edRes.setText(fabResultBom.FabResultBom_ResultCommentaire);
                            FabResultBomID = fabResultBom.FabResultBomID;
                            break;
                        }


                    }
                System.out.println("ReadServer_FabResultBom " + FabResultBomID + " " + fOKNOK);
                AffOKNOK();
                AlimList();
                }

        });

        lfDetail.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adpterView, View view, int position, long id) {
                System.out.println("setOnItemLongClickListener " );
                int iCde = position;
                System.out.println("setOnItemLongClickListener " + iCde );
                Global.importHA = ImportHAsAff.get(iCde);
                System.out.println("setOnItemLongClickListener DossierID " + Global.importHA.DossierID );
                System.out.println("setOnItemLongClickListener LIGNE " + Global.importHA.LIGNE );
                Intent intent = new Intent(getApplicationContext(), FabGammeBomDetActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                return true;
            }
        });

        AffMR();
    }



    void AffOKNOK()
    {
        System.out.println("AffOKNOK " +  fOKNOK);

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
        AffMR();
    }

    void AlimList() {
        try {
            DbTools.ReadServer_DossiersImportHA(DbTools.ImportHAs,  Global.dossier.DossierID);
            ImportHAsAff.clear();

            FabGammeBomActivity.this.runOnUiThread(new Runnable() {
                public void run() {
                    lf2l.clear();
                    int i = 0;
                    for (ImportHA importHA : DbTools.ImportHAs) {
                        HashMap<String,String> item;
                        item = new HashMap<String,String>();
                        if (importHA.Traiter == 1)
                            item.put( "col1", "[" + String.valueOf(importHA.LIGNE) + "]");
                        else
                            item.put( "col1", "" + String.valueOf(importHA.LIGNE) + "");

                        item.put( "col2", importHA.DESIGNATION);

                        item.put( "col3", importHA.REF_FABRICANT);
                        item.put( "col4", importHA.REF_FOURNISSEUR + " " + importHA.DESCRIPTION);
                        item.put( "col5", importHA.FOURNISSEUR);

                        item.put( "col6", importHA.NONMONTEES); //F
                        item.put( "col7", String.valueOf(importHA.QUANTITE - importHA.QTE_IMPACTEE)); //G

                        int FeederStock_Qte = 0;
                        String Feeders = DbTools.ReadServer_FeederStock_From_ArticleID(importHA.ArticleID, FeederStock_Qte);


                        item.put( "col8", Feeders); //H
                        item.put( "col9", String.valueOf(FeederStock_Qte)); //I
                        item.put( "col10", importHA.SYNTHESE);



                        item.put( "col14", String.valueOf(importHA.QUANTITE));

                        int wfOKNOK = 0;



                        DbTools.ReadServer_FabResultBom( FabResultBoms, Global.FabResultID, Global.dossier.DossierID, importHA.LIGNE ) ;

                        item.put( "col11", "");
                        item.put( "warning", "");
                        for (FabResultBom fabResultBom : FabResultBoms)
                        {
                            System.out.println("FabResultBoms " + importHA.LIGNE + " - " + fabResultBom.FabResultBom_ResultCommentaire);


                            if (fabResultBom.FabResultBom_ImportID == -1)
                            {
                                wfOKNOK = fabResultBom.FabResultBom_Result;
                                item.put( "col11", fabResultBom.FabResultBom_ResultCommentaire);


                            } else if (fabResultBom.FabResultBom_ImportID >= 0)
                            {
                                item.put( "warning", "   ");


                            }

                        }



                        if (wfOKNOK == 1)
                        {
                            item.put( "col12", "          ");
                            item.put( "col13", "");

                        }
                        else if (wfOKNOK == 2)
                        {
                            item.put( "col12", "");
                            item.put( "col13", "          ");
                        }
                        else
                        {
                            item.put( "col12", "");
                            item.put( "col13", "");
                        }

                        if (i == DbTools.SelLine)
                        {
                            item.put( "SelLine", "   ");

                        }
                        else
                        {
                            item.put( "SelLine", "");

                        }

                        if (edRech.getText().toString().isEmpty())
                        {
                            lf2l.add( item );
                            ImportHAsAff.add(importHA);
                            i++;
                        }
                        else if (importHA.DESIGNATION.toLowerCase().contains(edRech.getText().toString().toLowerCase()))
                        {
                            System.out.println("KEYCODE_ENTER " + importHA.DESIGNATION);

                            lf2l.add( item );
                            ImportHAsAff.add(importHA);
                            i++;
                        }
                    }
                    System.out.println("lf2l " + lf2l.size());
                    lfDetail.refreshDrawableState();
                    lfDetail.setAdapter(sa);

                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }


        lfDetail.setSelection(DbTools.SelLine);
    }
        @Override
    public void onResume() {
        super.onResume();


            AlimList();
    }

    public void BtnClick(View view) {
        Button wBtn = (Button)view;
        System.out.println("BtnClick " + wBtn.getTag());

        if (wBtn.getTag().toString().equals("1"))
        {
            fOKNOK = 1;
        }
        else if (wBtn.getTag().toString().equals("2"))
        {
            fOKNOK = 2;
        }
        AffOKNOK();

        System.out.println("BtnClick FabResultBomID " + FabResultBomID);

        if (FabResultBomID ==-1)
        {
            System.out.println("AddServer_FabResultBom ");
            DbTools.AddServer_FabResultBom(Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE, -1, fOKNOK, edRes.getText().toString()) ;
            FabResultBomID = DbTools.gLast_id;
        }
        else
        {
            System.out.println("UpdateServer_FabResultBom ");
            DbTools.UpdateServer_FabResultBom( FabResultBomID, fOKNOK, edRes.getText().toString());
        }

        DbTools.DeleteServer_FabResultBom( Global.FabResultID, Global.dossier.DossierID, Global.importHA.LIGNE);
        AlimList();


    }

    public void BtnClickMR(View view) {
//                 Global.CardIDMem = Global.CardID;
        Button wBtn = (Button)view;
        System.out.println("BtnClickMR " + wBtn.getTag());

        if (wBtn.getTag().toString().equals("1")) // buttonMem
        {
            Global.FabResultIDMem = Global.FabResultID;
        }
        else if (wBtn.getTag().toString().equals("2")) //buttonRest
        {
            DbTools.DeleteServer_FabResultBom2( Global.FabResultID);

            DbTools.CopyServer_FabResultBom( Global.FabResultIDMem, Global.FabResultID);
            finish();


        }

        AffMR();
    }

    void AffMR()
    {
        if (Global.FabResultIDMem == 0 || Global.FabResultIDMem == Global.FabResultID)
            buttonRest.setVisibility(View.INVISIBLE);
        else
            buttonRest.setVisibility(View.VISIBLE);


        if (Global.FabResultIDMem == 0)
        {
            buttonMem.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
        }
        else
        {
            buttonMem.setBackgroundColor(getResources().getColor(android.R.color.holo_purple));
        }


    }

}
