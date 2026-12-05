package org.englishadventure;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
public class MainActivity extends Activity {
 TextToSpeech tts; boolean ready;
 @Override public void onCreate(Bundle b){super.onCreate(b);
 tts=new TextToSpeech(this,status->{ready=status==TextToSpeech.SUCCESS;});
 WebView w=new WebView(this); w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true); w.getSettings().setAllowFileAccess(false); w.addJavascriptInterface(new Voice(),"Voice"); setContentView(w); w.loadUrl("file:///android_asset/index.html");}
 public class Voice { @JavascriptInterface public void say(String s,boolean slow){runOnUiThread(()->{if(ready){tts.setLanguage(Locale.UK);tts.setSpeechRate(slow?0.65f:0.9f);tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,"lesson");}else android.widget.Toast.makeText(MainActivity.this,"Озвучивание пока недоступно",0).show();});}}
 @Override protected void onDestroy(){if(tts!=null)tts.shutdown();super.onDestroy();}
}