package com.snse.snse_sfao;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import com.snse.snse_sfao.Data.ArtStock;
import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.ParamsFams;

import java.util.ArrayList;
import java.util.List;

public class CrtStockPointActivity extends AppCompatActivity {

    EditText etNoEmb;
    int ValueNumber_NoEmb = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crt_stock_point);




        final Spinner spTYPEID = (Spinner) findViewById(R.id.spTYPEID);
        List<String> spTYPEIDArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsTYPEID) {
            spTYPEIDArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspTYPEIDArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spTYPEIDArray);
        adaptersspTYPEIDArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTYPEID.setAdapter(adaptersspTYPEIDArray);
        spTYPEID.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        final Spinner spTAILLEID = (Spinner) findViewById(R.id.spTAILLEID);
        List<String> spTAILLEIDArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsTAILLEID) {
            spTAILLEIDArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspTAILLEIDArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spTAILLEIDArray);
        adaptersspTAILLEIDArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTAILLEID.setAdapter(adaptersspTAILLEIDArray);
        spTAILLEID.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });


        final Spinner spPASXID = (Spinner) findViewById(R.id.spPASXID);
        List<String> spPASXIDArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsPASXID) {
            spPASXIDArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspPASXIDArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spPASXIDArray);
        adaptersspPASXIDArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPASXID.setAdapter(adaptersspPASXIDArray);
        spPASXID.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        final Spinner spPASYID = (Spinner) findViewById(R.id.spPASYID);
        List<String> spPASYIDArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsPASYID) {
            spPASYIDArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspPASYIDArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spPASYIDArray);
        adaptersspPASYIDArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPASYID.setAdapter(adaptersspPASYIDArray);
        spPASYID.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        final Spinner spPOLARITE = (Spinner) findViewById(R.id.spPOLARITE);
        List<String> spPOLARITEArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsPOLARITE) {
            spPOLARITEArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspPOLARITEArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spPOLARITEArray);
        adaptersspPOLARITEArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPOLARITE.setAdapter(adaptersspPOLARITEArray);
        spPOLARITE.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        final Spinner spEmb = (Spinner) findViewById(R.id.spEmb);
        List<String> spEmbArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsEmb) {
            spEmbArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspEmbArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spEmbArray);
        adaptersspEmbArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEmb.setAdapter(adaptersspEmbArray);
        spEmb.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        final Spinner spRay = (Spinner) findViewById(R.id.spRay);
        List<String> spRayArray = new ArrayList<String>();
        for (ParamsFams paramsFams : DbTools.paramsFamsRay) {
            spRayArray.add(paramsFams.ValueText);
        }
        ArrayAdapter<String> adaptersspRayArray = new ArrayAdapter<String>(CrtStockPointActivity.this, R.layout.spinner_item, spRayArray);
        adaptersspRayArray.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRay.setAdapter(adaptersspRayArray);
        spRay.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

         etNoEmb = (EditText) findViewById(R.id.etNoEmb);
         ValueNumber_NoEmb = DbTools.ReadServer_Params_NoEmb() + 1;
        etNoEmb.setText(""+ ValueNumber_NoEmb);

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

                Boolean trvspStock = false;

                int pparamsFamsTYPEID = -1;
                if (spTYPEID.getSelectedItem() != null && !spTYPEID.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsTYPEID) {
                        if (ParamsFam.ValueText.equals(spTYPEID.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsTYPEID = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsTAILLEID = -1;
                if (spTAILLEID.getSelectedItem() != null && !spTAILLEID.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsTAILLEID) {
                        if (ParamsFam.ValueText.equals(spTAILLEID.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsTAILLEID = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsPASXID = -1;
                if (spPASXID.getSelectedItem() != null && !spPASXID.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsPASXID) {
                        if (ParamsFam.ValueText.equals(spPASXID.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsPASXID = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsPASYID = -1;
                if (spPASYID.getSelectedItem() != null && !spPASYID.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsPASYID) {
                        if (ParamsFam.ValueText.equals(spPASYID.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsPASYID = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsPOLARITEID = -1;
                if (spPOLARITE.getSelectedItem() != null && !spPOLARITE.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsPOLARITE) {
                        if (ParamsFam.ValueText.equals(spPOLARITE.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsPOLARITEID = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsEMB = -1;
                if (spEmb.getSelectedItem() != null && !spEmb.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsEmb) {
                        if (ParamsFam.ValueText.equals(spEmb.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsEMB = ParamsFam.ParamID;
                            break;
                        }
                    }

                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }


                int pparamsFamsRAY = -1;
                if (spRay.getSelectedItem() != null && !spRay.getSelectedItem().toString().isEmpty()) {

                    for (ParamsFams ParamsFam : DbTools.paramsFamsRay) {
                        if (ParamsFam.ValueText.equals(spRay.getSelectedItem().toString())) {
                            trvspStock = true;
                            pparamsFamsRAY = ParamsFam.ParamID;
                            break;
                        }
                    }
                } else {
                    Global.DisplayError(CrtStockPointActivity.this, "Enregistrement", "Saisies invalides", "Veuillez remplir tous les champs");
                    return;
                }

                DbTools.UpdateServer_Params_NoEmb(   ValueNumber_NoEmb);


                DbTools.AddServer_ArtStocks(Global.ArticleID);
                int ArtStocksCurID = DbTools.gLast_id;
                ArtStock artStock = new ArtStock(ArtStocksCurID, Global.ArticleID, pparamsFamsTYPEID, pparamsFamsTAILLEID, pparamsFamsPASXID , pparamsFamsPASYID, pparamsFamsPOLARITEID, pparamsFamsEMB,pparamsFamsRAY, etNoEmb.getText().toString(), 0,"","");
                DbTools.UpdateServer_ArtStocks(artStock);
                finish();
            }
        });

        return;
    }

}

