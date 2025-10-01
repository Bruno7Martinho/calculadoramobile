package br.ulbra.teste;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtv1, txtv2;
    Button btnSomar, btnSubtrair, btnDividir, btnMultiplicar;
    TextView txtResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtv1 = findViewById(R.id.txtv1);
        txtv2 = findViewById(R.id.txtv2);
        btnSomar = findViewById(R.id.btnSomar);
        btnSubtrair = findViewById(R.id.btnSubtrair);
        btnDividir = findViewById(R.id.btnDividir);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);

        txtResp = findViewById(R.id.txtResp);

        btnSomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double v1, v2, somar;
                v1 = Double.parseDouble(txtv1.getText().toString());
                v2 = Double.parseDouble(txtv2.getText().toString());
                somar = v1 + v2;
                txtResp.setText("A soma dos valores é : " + somar);
            }
        });
        btnSubtrair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double v1, v2, somar;
                v1 = Double.parseDouble(txtv1.getText().toString());
                v2 = Double.parseDouble(txtv2.getText().toString());
                somar = v1 - v2;
                txtResp.setText("A subtração dos valores é : " + somar);
            }
        });
        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double v1, v2, somar;
                v1 = Double.parseDouble(txtv1.getText().toString());
                v2 = Double.parseDouble(txtv2.getText().toString());
                somar = v1 / v2;

                if(txtv1==null){
                    txtResp.setText("Preencha o valor 1!!!");
                }else if(txtv2==null){
                    txtResp.setText("Preencha o valor 2!!!");
                }else if(txtv1==0){
                    txtResp.setText("O número 0 não pode ser dividido");
                }else if(txtv2==0){
                    txtResp.setText("O número 0 não pode ser dividido");
                }
                else{
                    txtResp.setText("A divisão dos valores é : " + somar);
                }
            }
        });
        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double v1, v2, somar;
                v1 = Double.parseDouble(txtv1.getText().toString());
                v2 = Double.parseDouble(txtv2.getText().toString());
                somar = v1 * v2;
                txtResp.setText("A multiplicação dos valores é : " + somar);
            }
        });

    }


}

