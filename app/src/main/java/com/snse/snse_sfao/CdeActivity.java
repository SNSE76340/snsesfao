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

import com.snse.snse_sfao.Data.CdeHeader;
import com.snse.snse_sfao.Data.DbTools;

import java.util.ArrayList;
import java.util.HashMap;

import androidx.appcompat.app.AppCompatActivity;

public class CdeActivity extends AppCompatActivity {

    TextView etCde;
    ListView lfCDE, lfEnt;

    ArrayList<CdeHeader> CdeHeaders = new ArrayList<>();
    ArrayList<HashMap<String,String>> lf2lEnt = new ArrayList<HashMap<String,String>>();
    ArrayList<HashMap<String,String>> lf2l = new ArrayList<HashMap<String,String>>();

    boolean OnLoadCdeHeader = false;

    private SimpleAdapter sa, saEnt;


    public CdeActivity() {

    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cde);

        etCde = findViewById(R.id.etCde);
        SharedPreferences mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        etCde.setText(mSharedPreferences.getString("Cdeheader_CodeCde", ""));




        HashMap<String,String> item;
        item = new HashMap<String,String>();
        item.put( "col1", "ID");
        item.put( "col2", "Code Cde");
        item.put( "col3", "Date" );
        item.put( "col4", "Remarque" );
        lf2lEnt.add( item );
        saEnt = new SimpleAdapter(this, lf2lEnt,
                R.layout.ent4cols,
                new String[] { "col1","col2","col3","col4" },
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});
        lfEnt = (ListView) findViewById(R.id.lfEnt);
        lfEnt.setAdapter(saEnt);


        sa = new SimpleAdapter(this, lf2l,
                R.layout.det4cols,
                new String[] { "col1","col2","col3","col4" },
                new int[]{R.id.ColA, R.id.ColB, R.id.ColC, R.id.ColD});
        lfCDE = (ListView) findViewById(R.id.lfCDE);
        lfCDE.setAdapter(sa);




        lfCDE.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adpterView, View view, int position,
                                    long id) {
                 int iCde = position;
                CdeHeader cdeHeader = CdeHeaders.get(iCde);
                {
                    etCde.setText(cdeHeader.Cdeheader_CodeCde);
                }
            }
        });

        Button Val = (Button) findViewById(R.id.Val);
        Val.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (etCde.getText().toString().isEmpty())
                    return;

                Global.Cdeheader_CodeCde = etCde.getText().toString();
                for (CdeHeader cdeHeader : CdeHeaders) {
                    if (cdeHeader.Cdeheader_CodeCde.endsWith(Global.Cdeheader_CodeCde))
                    {
                        Global.CdeHeaderID = cdeHeader.CdeHeaderID;
                        Global.prefs.put("Cdeheader_CodeCde", Global.Cdeheader_CodeCde);


                        SharedPreferences mSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                        SharedPreferences.Editor editor = mSharedPreferences.edit();
                        editor.putString("Cdeheader_CodeCde", Global.Cdeheader_CodeCde);
                        editor.apply();

                        Intent intent = new Intent(getApplicationContext(), OfActivity.class);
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
                    DbTools.ReadServer_CdeHeaders(CdeHeaders);
                    DbTools.ReadServer_ParamsFamsAll();

                    CdeActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            lf2l.clear();
                            for (CdeHeader cdeHeader : CdeHeaders) {

                                System.out.println("cdeHeader.CdeHeader_ClientID " + cdeHeader.CdeHeader_ClientID);

                                HashMap<String,String> item;
                                item = new HashMap<String,String>();
                                item.put( "col1", String.valueOf(cdeHeader.CdeHeader_ClientID));
                                item.put( "col2", cdeHeader.Cdeheader_CodeCde);
                                item.put( "col3", cdeHeader.Cdeheader_Date );
                                item.put( "col4", cdeHeader.CdeHeader_Rem );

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
