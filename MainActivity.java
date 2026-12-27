package com.fhforhad.massmanager;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
 @Override public void onCreate(Bundle savedInstanceState) {
  int bar=Color.rgb(6,40,31);
  getWindow().setBackgroundDrawable(new ColorDrawable(bar));
  registerPlugin(PrintPlugin.class);
  registerPlugin(BackupFilesPlugin.class);
  super.onCreate(savedInstanceState);
  getWindow().getDecorView().setBackgroundColor(bar);
  getWindow().setStatusBarColor(bar);
  // পাতা আঁকার আগে কালো না দেখিয়ে লোডিং পাতার সবুজ রং
  getBridge().getWebView().setBackgroundColor(Color.rgb(13,138,83));
  getWindow().setNavigationBarColor(bar);
  WindowInsetsControllerCompat c=WindowCompat.getInsetsController(getWindow(),getWindow().getDecorView());
  c.setAppearanceLightStatusBars(false);c.setAppearanceLightNavigationBars(false);
  View root=findViewById(android.R.id.content);
  ViewCompat.setOnApplyWindowInsetsListener(root,(v,insets)->{
   Insets bars=insets.getInsets(WindowInsetsCompat.Type.systemBars()|WindowInsetsCompat.Type.displayCutout());
   Insets ime=insets.getInsets(WindowInsetsCompat.Type.ime());
   v.setPadding(bars.left,bars.top,bars.right,Math.max(bars.bottom,ime.bottom));
   return WindowInsetsCompat.CONSUMED;
  });
  // ব্যাক বোতামে অ্যাপের ভেতরেই পেছনে যাবে
  getOnBackPressedDispatcher().addCallback(this,new OnBackPressedCallback(true){
   @Override public void handleOnBackPressed(){
    WebView web=getBridge().getWebView();
    web.evaluateJavascript("window.appBack ? window.appBack() : false",handled->{if(!"true".equals(handled))moveTaskToBack(true);});
   }
  });
 }
}
