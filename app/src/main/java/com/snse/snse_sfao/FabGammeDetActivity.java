package com.snse.snse_sfao;

import android.content.Intent;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.snse.snse_sfao.Data.DbTools;
import com.snse.snse_sfao.Data.FabResult;
import com.snse.snse_sfao.Data.FabResultResDet;
import com.snse.snse_sfao.Data.dProcess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import androidx.appcompat.app.AppCompatActivity;

public class FabGammeDetActivity extends AppCompatActivity {

    LinearLayout llHeader;

    TextView tvTitle, tvTitle2, tvProcess;
    EditText edCard,edRes;
    ArrayList<FabResultResDet> FabResultResDets = new ArrayList<>();
    ArrayList<Cell> Cells = new ArrayList<>();
    ArrayList<FabResult> FabResults = new ArrayList<>();
    ArrayList<EditText> EditTexts = new ArrayList<>();
    int Carte_A_Fab = 0;
    LinearLayout vllBase, vllfooter;


    Button button, buttonOK, buttonNOK;
    int fOKNOK;
    int  QDetID;

    class Cell{
        public int ProcessID;
        public String Fab_CarteID;
        public int iType;
        public int  DetID;

        public String Texte;
        public String Type;

        public String R1;
        public String R2;
        public String R3;
        public String R4;
        public String R5;

        public String Fic;

        public int  row;
        public int  col;
    }

    class FabResultDetComparator implements Comparator<FabResultResDet>
    {
        public int compare(FabResultResDet left, FabResultResDet right) {
            Integer l = left.row*100 + left.col;
            Integer r = right.row*100 + right.col;
            return (l.compareTo(r));
        }
    }

    class CellComparator implements Comparator<Cell>
    {
        public int compare(Cell left, Cell right) {
            Integer l = left.row*100 + left.col;
            Integer r = right.row*100 + right.col;
            return (l.compareTo(r));
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fabgamme_det);

        llHeader = findViewById(R.id.llHeader);

        tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(Global.Cdeheader_CodeCde + " / " + Global.cdeLine.CdeLigne_CodeOF + " " + Global.cdeLine.CdeLigne_Nom);
        tvTitle2 = findViewById(R.id.tvTitle2);
        tvTitle2.setText(Global.dossier.Dossier_Ref + " / " + Global.dossier.Dossier_Libelle + " " + Global.dossier.Dossier_Variant);


        vllBase = findViewById(R.id.vllBase);
        vllfooter = findViewById(R.id.vllfooter);
        vllfooter.setVisibility(View.INVISIBLE);

        button = findViewById(R.id.button);
        buttonOK = findViewById(R.id.buttonOK);
        buttonNOK = findViewById(R.id.buttonNOK);

        Carte_A_Fab = Global.cdeLine.CdeLigne_Qte;
        edRes = findViewById(R.id.edRes);
        edCard = findViewById(R.id.edCard);
        edCard.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN) && (keyCode == KeyEvent.KEYCODE_ENTER))
                    {
                        LoadCell();
                        return true;
                    }
                return false;
            }
        });
        tvProcess = findViewById(R.id.tvProcess);
        tvProcess.setText(Global.dprocess.Process_Nom);
        if (Global.CardID.length()> 0)
            {
            edCard.setText(Global.CardID);
            LoadCell();
            }
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    public void LoadCell()
    {
        Global.CardID = edCard.getText().toString();
        DbTools.ReadServer_FabResultDet(FabResultResDets, Global.dprocess.ProcessID,edCard.getText().toString() );
        Collections.sort(FabResultResDets, new FabResultDetComparator());
        DbTools.ReadServer_FabResult(FabResults, Global.cdeLine.CdeLigne_CodeOF, Global.dprocess.ProcessID, edCard.getText().toString()) ;
        for (FabResult fabResult : FabResults)
            {
            if (fabResult.FabResult_Type == 0)
                {

                QDetID = fabResult.FabResult_ProcessDetID;
                fOKNOK = fabResult.FabResult_Result;
                edRes.setText(fabResult.FabResult_ResultCommentaire);
                Global.FabResultID = fabResult.FabResultID;
                AffOKNOK();
                break;
                }
            }
        Cells.clear();
        EditTexts.clear();

        int dRow = 0;
        for (FabResultResDet fabResultResDet : FabResultResDets) {
            if(fabResultResDet.Type.equals("T"))
            {
                Cell cell = new Cell();
                cell.ProcessID = fabResultResDet.ProcessID;
                cell.Fab_CarteID = fabResultResDet.Fab_CarteID;
                cell.iType = 1;
                cell.DetID = fabResultResDet.DetID;
                cell.Type = fabResultResDet.Type;
                cell.Texte = fabResultResDet.Texte;
                cell.row = fabResultResDet.row;
                cell.col = fabResultResDet.col;
                Cells.add(cell);
            }
            else if(fabResultResDet.Type.equals("D"))
            {
                Cell cell = new Cell();
                cell.ProcessID = fabResultResDet.ProcessID;
                cell.Fab_CarteID = fabResultResDet.Fab_CarteID;
                cell.iType = 2;
                cell.DetID = fabResultResDet.DetID;
                cell.Type = fabResultResDet.Type;
                cell.Texte = fabResultResDet.Nom;
                cell.Fic = fabResultResDet.Fic;
                cell.row = fabResultResDet.row;
                cell.col = fabResultResDet.col;
                Cells.add(cell);
            }
            else if(fabResultResDet.Type.equals("Q"))
            {
                Cell cell = new Cell();
                cell.ProcessID = fabResultResDet.ProcessID;
                cell.Fab_CarteID = fabResultResDet.Fab_CarteID;
                cell.iType = 3;
                cell.DetID = fabResultResDet.DetID;
                cell.Type = fabResultResDet.Type;
                cell.Texte = fabResultResDet.Ques;
                cell.R1 = fabResultResDet.R1;
                cell.R2 = fabResultResDet.R2;
                cell.R3 = fabResultResDet.R3;
                cell.R4 = fabResultResDet.R4;
                cell.R5 = fabResultResDet.R5;
                cell.row = fabResultResDet.row;
                cell.col = fabResultResDet.col;
                Cells.add(cell);


            }
            dRow = fabResultResDet.row;
        }

        for (int r = 0; r < dRow+1; r++) {
            for (int c = 0; c < 3; c++) {
                boolean trv = false;
                for (Cell cell : Cells) {
                    if (r == cell.row && c == cell.col)
                    {
                        trv = true;
                        break;
                    }
                }

                if (!trv)
                {
                    Cell celladd = new Cell();
                    celladd.DetID = -1;
                    celladd.Type = "";
                    celladd.Texte = "";
                    celladd.row = r;
                    celladd.col = c;
                    Cells.add(celladd);
                }





            }
        }

        Collections.sort(Cells, new CellComparator());

        vllBase.removeAllViewsInLayout();
        vllfooter.setVisibility(View.VISIBLE);

        LinearLayout hllLigne = null;
        int idxEditTexts = 0;

        for (Cell cell : Cells) {


//            System.out.println("cell " + cell.col  + " Type " + cell.Type + " " + cell.Texte);




            int wWidthCell = 800;
            if (cell.col == 2 )
                wWidthCell = LinearLayout.LayoutParams.MATCH_PARENT;

            if (cell.col == 0 )
            {
                hllLigne = new LinearLayout(FabGammeDetActivity.this);
                //hllLigne.setBackgroundColor(0x77FF77FF);
                hllLigne.setOrientation(LinearLayout.HORIZONTAL);
                hllLigne.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 100));
                LinearLayout.MarginLayoutParams params = (LinearLayout.MarginLayoutParams) hllLigne.getLayoutParams();
                params.topMargin = 10;
                hllLigne.setLayoutParams(params);

                vllBase.addView(hllLigne);


            }

            if (cell.Type.equals("")) {
                LinearLayout hllCel = new LinearLayout(FabGammeDetActivity.this);
                //hllCel.setBackgroundColor(0x00FFFFFF);
                hllCel.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(wWidthCell, LinearLayout.LayoutParams.MATCH_PARENT);
                params.setMargins(10, 10, 10, 10);
                hllCel.setLayoutParams(params);
                hllLigne.addView(hllCel);
            }
            if (cell.Type.equals("T"))
            {

                LinearLayout hllCel = new LinearLayout(FabGammeDetActivity.this);
                //hllCel.setBackgroundColor(0x7777FF77);
                hllCel.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(wWidthCell, LinearLayout.LayoutParams.MATCH_PARENT);
                params.setMargins(10,10,10,10);
                params.gravity = Gravity.CENTER_VERTICAL;
                hllCel.setLayoutParams(params);

                TextView wTextView = new TextView(FabGammeDetActivity.this);
                wTextView.setText(cell.Texte);
                LinearLayout.LayoutParams paramstext = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                paramstext.gravity = Gravity.CENTER_VERTICAL;
                wTextView.setLayoutParams(paramstext);
                wTextView.setTextSize(20);
                hllCel.addView(wTextView);
                hllLigne.addView(hllCel);
            }

            if (cell.Type.equals("D"))
            {
                LinearLayout hllCel = new LinearLayout(FabGammeDetActivity.this);
                //hllCel.setBackgroundColor(0x77FF7777);
                hllCel.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(wWidthCell, LinearLayout.LayoutParams.MATCH_PARENT);
                params.setMargins(10,10,10,10);
                params.gravity = Gravity.CENTER_VERTICAL;
                hllCel.setLayoutParams(params);

                ImageView imageView = new ImageView(this);
                imageView.setImageResource(R.drawable.file);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                hllCel.addView(imageView);

                TextView wTextView = new TextView(FabGammeDetActivity.this);
                wTextView.setText(cell.Texte);
                wTextView.setTextColor(0xFFFFFFFF);
                LinearLayout.LayoutParams paramstext = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                paramstext.gravity = Gravity.CENTER_VERTICAL;
                wTextView.setLayoutParams(paramstext);
                wTextView.setTextSize(20);
                wTextView.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { DocClick(v); }});
                wTextView.setTag(R.string.KEY_0,cell);
                hllCel.addView(wTextView);
                hllLigne.addView(hllCel);
            }

            if (cell.col == 0 && cell.Type.equals("Q"))
            {
                int wRes = 0;
                String wComm = "";
                for (FabResult fabResult : FabResults) {
                    System.out.println("fabResult.FabResult_ProcessDetID " + fabResult.FabResult_ProcessDetID  + " DetID " + cell.DetID + " " + fabResult.toString());
                    if (fabResult.FabResult_ProcessDetID == cell.DetID && fabResult.FabResult_Type == 3)
                    {
                        wRes = fabResult.FabResult_Result;
                        wComm = fabResult.FabResult_ResultCommentaire;
                        break;
                    }
                }

                System.out.println("cell " + cell.col  + " Type " + cell.Type + " " + wRes + " " + cell.Texte);

                LinearLayout hllCel = new LinearLayout(FabGammeDetActivity.this);
                //hllCel.setBackgroundColor(0x777777FF);
                hllCel.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(500, LinearLayout.LayoutParams.MATCH_PARENT);
                params.setMargins(10,10,0,10);
                params.gravity = Gravity.CENTER_VERTICAL;
                hllCel.setLayoutParams(params);

                TextView wTextView = new TextView(FabGammeDetActivity.this);
                wTextView.setText(cell.Texte);
//                wTextView.setText(" " + idxEditTexts);
                LinearLayout.LayoutParams paramstext = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                paramstext.setMargins(0,0,50,0);
                paramstext.gravity = Gravity.CENTER_VERTICAL;
                wTextView.setLayoutParams(paramstext);
                wTextView.setTextSize(20);
                hllCel.addView(wTextView);
                hllLigne.addView(hllCel);


                LinearLayout hllCel2 = new LinearLayout(FabGammeDetActivity.this);
                //hllCel2.setBackgroundColor(0x777777FF);
                hllCel2.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.MATCH_PARENT);
                params2.setMargins(10,10,0,10);
                params2.gravity = Gravity.CENTER_VERTICAL;
                hllCel2.setLayoutParams(params2);

                int Padding = 20;
                if (cell.R1.length() > 0)
                {
                    Button wButton = new Button(FabGammeDetActivity.this);
                    wButton.setText(cell.R1 );
                    wButton.setBackgroundColor(0xFF666666);
                    if (wRes == 1)
                        wButton.setBackgroundColor(0xFF00BB00);
                    LinearLayout.LayoutParams paramsbtn = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    paramsbtn.setMargins(0,0,20,0);
                    paramsbtn.gravity = Gravity.CENTER_VERTICAL;
                    wButton.setLayoutParams(paramsbtn);
                    wButton.setPadding(Padding,0,Padding,0);
                    wButton.setTextSize(20);
                    wButton.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { RnClick(v); }});
                    wButton.setTag(R.string.KEY_0,cell);
                    wButton.setTag(R.string.KEY_1,"R1");
                    wButton.setTag(R.string.KEY_2,idxEditTexts);
                    hllCel2.addView(wButton);
                }

                if (cell.R2.length() > 0)
                {
                    Button wButton2 = new Button(FabGammeDetActivity.this);
                    wButton2.setText(cell.R2);
                    wButton2.setBackgroundColor(0xFF666666);
                    if (wRes == 2)
                        wButton2.setBackgroundColor(0xFFBB0000);
                    LinearLayout.LayoutParams paramsbtn2 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    paramsbtn2.setMargins(0,0,30,0);
                    paramsbtn2.gravity = Gravity.CENTER_VERTICAL;
                    wButton2.setLayoutParams(paramsbtn2);
                    wButton2.setPadding(Padding,0,Padding,0);
                    wButton2.setTextSize(20);
                    wButton2.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { RnClick(v); }});
                    wButton2.setTag(R.string.KEY_0,cell);
                    wButton2.setTag(R.string.KEY_1,"R2");
                    wButton2.setTag(R.string.KEY_2,idxEditTexts);
                    hllCel2.addView(wButton2);
                }

                if (cell.R3.length() > 0)
                {
                    Button wButton3 = new Button(FabGammeDetActivity.this);
                    wButton3.setText(cell.R3 );
                    wButton3.setBackgroundColor(0xFF666666);
                    if (wRes == 3)
                        wButton3.setBackgroundColor(0xFF0000BB);
                    LinearLayout.LayoutParams paramsbtn3 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    paramsbtn3.setMargins(0,0,30,0);
                    paramsbtn3.gravity = Gravity.CENTER_VERTICAL;
                    wButton3.setLayoutParams(paramsbtn3);
                    wButton3.setPadding(Padding,0,Padding,0);
                    wButton3.setTextSize(20);
                    wButton3.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { RnClick(v); }});
                    wButton3.setTag(R.string.KEY_0,cell);
                    wButton3.setTag(R.string.KEY_1,"R3");
                    wButton3.setTag(R.string.KEY_2,idxEditTexts);
                    hllCel2.addView(wButton3);
                }

                if (cell.R4.length() > 0)
                {
                    Button wButton4 = new Button(FabGammeDetActivity.this);
                    wButton4.setText(cell.R4 );
                    wButton4.setBackgroundColor(0xFF666666);
                    if (wRes == 4)
                        wButton4.setBackgroundColor(0xFF0000BB);
                    LinearLayout.LayoutParams paramsbtn4 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    paramsbtn4.setMargins(0,0,40,0);
                    paramsbtn4.gravity = Gravity.CENTER_VERTICAL;
                    wButton4.setLayoutParams(paramsbtn4);
                    wButton4.setPadding(Padding,0,Padding,0);
                    wButton4.setTextSize(20);
                    wButton4.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { RnClick(v); }});
                    wButton4.setTag(R.string.KEY_0,cell);
                    wButton4.setTag(R.string.KEY_1,"R4");
                    wButton4.setTag(R.string.KEY_2,idxEditTexts);
                    hllCel2.addView(wButton4);
                }
                if (cell.R5.length() > 0)
                {
                    Button wButton5 = new Button(FabGammeDetActivity.this);
                    wButton5.setText( cell.R5);
                    wButton5.setBackgroundColor(0xFF666666);
                    if (wRes == 5)
                        wButton5.setBackgroundColor(0xFF0000BB);
                    LinearLayout.LayoutParams paramsbtn5 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    paramsbtn5.setMargins(0,0,50,0);
                    paramsbtn5.gravity = Gravity.CENTER_VERTICAL;
                    wButton5.setLayoutParams(paramsbtn5);
                    wButton5.setPadding(Padding,0,Padding,0);
                    wButton5.setTextSize(20);
                    wButton5.setOnClickListener(new View.OnClickListener() {@Override public void onClick(View v) { RnClick(v); }});
                    wButton5.setTag(R.string.KEY_0,cell);
                    wButton5.setTag(R.string.KEY_1,"R5");
                    wButton5.setTag(R.string.KEY_2,idxEditTexts);
                    hllCel2.addView(wButton5);
                }

                hllLigne.addView(hllCel2);

                LinearLayout hllCel3 = new LinearLayout(FabGammeDetActivity.this);
                //hllCel3.setBackgroundColor(0x777777FF);
                hllCel3.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams params3 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
                params3.setMargins(10,10,0,10);
                params3.gravity = Gravity.CENTER_VERTICAL;
                hllCel3.setLayoutParams(params3);

                EditText wEditText = new EditText(FabGammeDetActivity.this);
                wEditText.setText(wComm);
//                wEditText.setText(" " + idxEditTexts);

                LinearLayout.LayoutParams paramsEditText = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                paramsEditText.setMargins(0,0,50,0);
                paramsEditText.gravity = Gravity.CENTER_VERTICAL;
                wEditText.setLayoutParams(paramsEditText);
                wEditText.setTextSize(20);
                hllCel3.addView(wEditText);
                EditTexts.add(wEditText);

                hllLigne.addView(hllCel3);
                idxEditTexts++;
            }
        }
    }

     void AffOKNOK()
        {

            if (fOKNOK == 1)
            {
                buttonOK.setBackgroundColor(0xFF00BB00);
                llHeader.setBackgroundColor(0xFF00BB00);
                buttonNOK.setBackgroundColor(0xFF666666);
            }
        else if (fOKNOK == 2)
            {
                buttonOK.setBackgroundColor(0xFF666666);
                buttonNOK.setBackgroundColor(0xFFBB0000);
                llHeader.setBackgroundColor(0xFFBB0000);
            }
        else
            {
                buttonOK.setBackgroundColor(0xFF666666);
                buttonNOK.setBackgroundColor(0xFF666666);
                llHeader.setBackgroundResource(R.color.colorPrimary);
            }
        }

     public void BtnClick(View view) {
        Button wBtn = (Button)view;
        System.out.println("BtnClick " + wBtn.getTag());
        if (wBtn.getTag().toString().equals("1"))
        {
            Intent intent = new Intent(getApplicationContext(), FabGammeBomActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);

        }
        else if (wBtn.getTag().toString().equals("2"))
        {
            if ( fOKNOK == 1)
                fOKNOK = 0;
            else
                fOKNOK = 1;
            DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, Global.dprocess.ProcessID, edCard.getText().toString(), 0, QDetID, fOKNOK, edRes.getText().toString());
            AffOKNOK();
        }
        else if (wBtn.getTag().toString().equals("3"))
        {
            if ( fOKNOK == 2)
                fOKNOK = 0;
            else
                fOKNOK = 2;
            DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, Global.dprocess.ProcessID, edCard.getText().toString(), 0, QDetID, fOKNOK, edRes.getText().toString());
            AffOKNOK();
            }
        }

    public void DocClick(View view) {
        TextView wTextView = (TextView)view;
        Cell wcell = (Cell) wTextView.getTag(R.string.KEY_0);
        System.out.println("DocClick " + wcell.Texte + " " + wcell.Fic);
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(wcell.Fic));
        startActivity(browserIntent);
    }

    public void RnClick(View view) {
            Button wBtn = (Button) view;
            Cell wcell = (Cell) wBtn.getTag(R.string.KEY_0);
            String wRep = (String) wBtn.getTag(R.string.KEY_1);
            int wIdx = (int) wBtn.getTag(R.string.KEY_2);
            String wCom = EditTexts.get(wIdx).getText().toString();
            System.out.println("RnClick " + wcell.Texte + " " + wCom + " " + wIdx + " " + wRep);
            int wResult = 0;
            if (wRep.equals("R1")) {
                wResult = 1;
                DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, wcell.ProcessID, wcell.Fab_CarteID, wcell.iType, wcell.DetID, wResult, wCom);
                }
            else if (wRep.equals("R2")) {
                wResult = 2;
                DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, wcell.ProcessID, wcell.Fab_CarteID, wcell.iType, wcell.DetID, wResult, wCom);
                }
            else if (wRep.equals("R3")) {
                wResult = 3;
                DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, wcell.ProcessID, wcell.Fab_CarteID, wcell.iType, wcell.DetID, wResult, wCom);
            }
            else if (wRep.equals("R4")) {
                wResult = 4;
                DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, wcell.ProcessID, wcell.Fab_CarteID, wcell.iType, wcell.DetID, wResult, wCom);
            }
            else if (wRep.equals("R5")) {
                wResult = 5;
                DbTools.UpdateServer_FabResult(Global.cdeLine.CdeLigne_CodeOF, wcell.ProcessID, wcell.Fab_CarteID, wcell.iType, wcell.DetID, wResult, "");
            }
            LoadCell();
     }
}
