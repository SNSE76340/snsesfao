package com.snse.snse_sfao;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.Fab;
import com.snse.snse_sfao.Data.ImportHA;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

public class EntreeActivity extends AppCompatActivity  implements View.OnFocusChangeListener {

    TextView tvTitle, tvTitle2;
    ListView lfEntree, lfEnt;
    EditText etRefFourn;


    ArrayList<HashMap<String,String>> lf2lEnt = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter saEnt;



    ArrayList<HashMap<String,String>> lf2l = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter sa;

    boolean OnLoadCdeHeader = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entree);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom );

        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant );

        etRefFourn = findViewById(R.id.etRefFourn);
        etRefFourn.setOnFocusChangeListener(this);
        etRefFourn.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER)) {
                    System.out.println("onKey Enter");

                    int i = 0;
                    for (ImportHA importHA : DbTools.ImportHAs) {
                        if (importHA.REF_FOURNISSEUR.toLowerCase().equals(etRefFourn.getText().toString().toLowerCase())) {

                            Global.importHA_iCde= i;
                            Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);
                            Intent intent = new Intent(getApplicationContext(), EntreeDetActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            etRefFourn.setText("");
                            return true;

                        }
                        i++;
                    }

                    i = 0;
                    for (ImportHA importHA : DbTools.ImportHAs) {
                        if (importHA.REF_FABRICANT.toLowerCase().equals(etRefFourn.getText().toString().toLowerCase())) {
                            Global.importHA_iCde= i;
                            Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);
                            Intent intent = new Intent(getApplicationContext(), EntreeDetActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            etRefFourn.setText("");
                            return true;

                        }
                        i++;
                    }


                    i = 0;
                    for (ImportHA importHA : DbTools.ImportHAs) {
                        if (importHA.DESIGNATION.toLowerCase().equals(etRefFourn.getText().toString().toLowerCase())) {
                            Global.importHA_iCde= i;
                            Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);
                            Intent intent = new Intent(getApplicationContext(), EntreeDetActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            etRefFourn.setText("");
                            return true;

                        }
                        i++;
                    }

                    readLine(etRefFourn.getText().toString());



                    return false;
                }
                return false;
            }
        });

        HashMap<String,String> item;
        item = new HashMap<String,String>();
        item.put( "col1", "Ligne");
        item.put( "col2", "Ref");
        item.put( "col3", "Fournisseur" );
        item.put( "col4", "Ref Fournisseur" );
        item.put( "col5", "Qte Nec." );
        item.put( "col6", "Qte Rec." );
        lf2lEnt.add( item );
        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent6cols,
                new String[] { "col1","col2","col3","col4" ,"col5","col6" },
                new int[] {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);
        lfEntree = (ListView) findViewById(R.id.lfEntree);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det7cols,

                new String[] { "col1","col2","col3","col4" ,"col5","col6","col7" },
                new int[] {R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD, R.id.ColE, R.id.ColF, R.id.ColG});
        lfEntree.setAdapter(sa);
        lfEntree.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position, long id) {
                Global.importHA_iCde= position;
                Global.importHA = DbTools.ImportHAs.get(Global.importHA_iCde);

                Intent intent = new Intent(getApplicationContext(), EntreeDetActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });


        new Thread(() -> {
            int oldId = -1;
            while (true) {
                View newView= this.getCurrentFocus();
                if (newView!= null && newView.getId() != oldId) {
                    oldId = newView.getId();
                    String idName = "";
                    try {
                        idName = getResources().getResourceEntryName(newView.getId());
                    } catch (Resources.NotFoundException e) {
                        idName = String.valueOf(newView.getId());
                    }
                    if (!idName.equals("etRefFourn"))
                    {
                        EntreeActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                etRefFourn.requestFocus();
                            }
                        });

                    }
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();


        readLine("");

    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
    }

    @Override
    public void onResume() {
        super.onResume();
        readLine(etRefFourn.getText().toString());

    }


    void readLine(String Ref) {

        try {
            lf2l.clear();
            DbTools.ReadServer_DossiersImportHA(DbTools.ImportHAs,  Global.cdeLine.CdeLigne_ProduitID);

            EntreeActivity.this.runOnUiThread(new Runnable() {
                public void run() {
                    lf2l.clear();
                    for (ImportHA importHA : DbTools.ImportHAs) {
                        Boolean Add = false;
                        if (Ref.isEmpty() )
                        {
                            System.out.println("A > " + Ref);
                            Add = true;
                        }
                        else
                        if ( importHA.REF_FOURNISSEUR.toLowerCase().contains(Ref.toLowerCase()) )
                        {
                            System.out.println("B > " + Ref);
                            Add = true;
                        }
                        else if ( importHA.REF_FABRICANT.toLowerCase().contains(Ref.toLowerCase()) )
                        {
                            System.out.println("C > " + Ref);
                            Add = true;
                        }
                        else
                        {
                            if ( Global.Feeders.toLowerCase().contains(Ref.toLowerCase()) )
                            {
                                System.out.println("C > " + Ref);
                                Add = true;
                            }
                        }

                        if (Add) {
                            HashMap<String,String> item;
                            item = new HashMap<String,String>();
                            if (importHA.Traiter == 1)
                                item.put( "col1", "[" + String.valueOf(importHA.LIGNE) + "]");
                            else
                                item.put( "col1", "" + String.valueOf(importHA.LIGNE) + "");
                            item.put( "col2", importHA.REF_FABRICANT);
                            item.put( "col3", importHA.FOURNISSEUR);
                            item.put( "col4", importHA.REF_FOURNISSEUR );
                            item.put( "col5", importHA.DESCRIPTION);
                            item.put( "col6", String.valueOf(importHA.QTE_NECESSAIRE));
                            item.put( "col7", String.valueOf(importHA.QTE_REC));
                            lf2l.add( item );
                        }



                    }
                    System.out.println("lf2l " + lf2l.size());
                    lfEnt.refreshDrawableState();

                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
