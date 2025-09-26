package com.snse.snse_sfao;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.snse.snse_sfao.Data.CdeLine;
import com.snse.snse_sfao.Data.DbTools;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

public class OfActivity extends AppCompatActivity {

    TextView etOf, tvTitle;
    ListView lfOF, lfEnt;

    ArrayList<CdeLine> CdeLines = new ArrayList<>();
    ArrayList<HashMap<String,String>> lf2l = new ArrayList<HashMap<String,String>>();
    ArrayList<HashMap<String,String>> lf2lEnt = new ArrayList<HashMap<String,String>>();
    private SimpleAdapter sa;
    private SimpleAdapter saEnt;

    boolean OnLoadCdeHeader = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_of);
        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde);



        etOf = findViewById(R.id.etOf);
        SharedPreferences mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        etOf.setText(mSharedPreferences.getString("CdeLigne_CodeOF", ""));



        HashMap<String,String> item;
        item = new HashMap<String,String>();
        item.put( "col1", "ID");
        item.put( "col2", "Code OF");
        item.put( "col3", "Qte" );
        item.put( "col4", "Produit" );
        lf2lEnt.add( item );

        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent4cols,
                new String[] { "col1","col2","col3","col4" },
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);




        lfOF = (ListView) findViewById(R.id.lfOF);
        sa = new SimpleAdapter(this, lf2l,
                R.layout.det4cols,
                new String[] { "col1","col2","col3","col4" },
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});

        lfOF.setAdapter(sa);
        lfOF.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position,
                                    long id) {
                 int iCde = position;
                CdeLine cdeLine = CdeLines.get(iCde);
                    etOf.setText(cdeLine.CdeLigne_CodeOF);
            }
        });

        Button Val = (Button) findViewById(R.id.Val);
        Val.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                for (CdeLine cdeLine : CdeLines) {
                    if (cdeLine.CdeLigne_CodeOF.endsWith(etOf.getText().toString()))
                    {
                        Global.cdeLine = cdeLine;

                        SharedPreferences mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                        SharedPreferences.Editor editor = mSharedPreferences.edit();
                        editor.putString("CdeLigne_CodeOF", cdeLine.CdeLigne_CodeOF);
                        editor.apply();

                        Intent intent = new Intent(getApplicationContext(), MenuActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                    }
                }
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();

                try  {

                    DbTools.ReadServer_CdeLines(CdeLines, Global.CdeHeaderID);

                    OfActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            lf2l.clear();
                            for (CdeLine cdeLine : CdeLines) {
                                HashMap<String,String> item;
                                item = new HashMap<String,String>();
                                item.put( "col1", String.valueOf(cdeLine.CdeLineID));
                                item.put( "col2", cdeLine.CdeLigne_CodeOF);
                                item.put( "col3", String.valueOf(cdeLine.CdeLigne_Qte));
                                item.put( "col4", cdeLine.CdeLigne_Nom );
                                lf2l.add( item );
                            }
                            System.out.println("lf2l " + lf2l.size());

                        }
                    });


                } catch (Exception e) {
                    e.printStackTrace();
                }
    }


}
