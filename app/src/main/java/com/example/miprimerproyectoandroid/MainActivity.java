package com.example.miprimerproyectoandroid;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  setContentView(R.layout.activity_main);
  findViewById(R.id.enter).setOnClickListener(v -> Toast.makeText(this, R.string.welcome, Toast.LENGTH_SHORT).show());
 }
}
