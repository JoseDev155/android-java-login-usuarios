package sv.edu.catolica.jr_loginusuarios;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MainActivity extends AppCompatActivity {
    private EditText usuario, clave;
    private String resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usuario = findViewById(R.id.etUser);
        clave = findViewById(R.id.etPasw);
    }

    public void Validar(View view) {
        String url = "https://allinformatic.com/WebServicePHP/validacion.php";

        AsyncHttpClient cliente = new AsyncHttpClient();

        RequestParams parametros = new RequestParams();
        parametros.put("usu", usuario.getText().toString());
        parametros.put("pas", clave.getText().toString());

        cliente.post(url, parametros, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int i, Header[] headers, byte[] bytes) {
                if (i == 200) {
                    try {
                        String respuesta = new String(bytes);
                        JSONObject MiJson = new JSONObject(respuesta);
                        if (MiJson.names().get(0).equals("exito")) {
                            if (MiJson.getString("tipo").equals("1")) {
                                Intent ventana = new Intent(MainActivity.this, AdminActivity.class);
                                startActivity(ventana);
                            } else {
                                Intent ventana = new Intent(MainActivity.this, UserActivity.class);
                                startActivity(ventana);
                            }
                            resultado = MiJson.getString("usuario");
                        } else {
                            resultado = MiJson.getString("error");
                        }
                        Toast.makeText(MainActivity.this, resultado, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        Toast.makeText(MainActivity.this, "Error de JSON", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {
                Toast.makeText(MainActivity.this, "Error de conexion", Toast.LENGTH_SHORT).show();
            }
        });
    }
}