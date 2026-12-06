package com.algovision.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.*;
import android.widget.*;
public class MainActivity extends Activity {
 private static final String HOME="https://algovision-humw.onrender.com/";
 private WebView web; private ProgressBar progress; private Button retry;
 @Override public void onCreate(Bundle state) {
 super.onCreate(state);
 LinearLayout layout=new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL);
 progress=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal); layout.addView(progress);
 retry=new Button(this); retry.setText("Connection failed — Retry"); retry.setVisibility(View.GONE); layout.addView(retry);
 web=new WebView(this); layout.addView(web,new LinearLayout.LayoutParams(-1,0,1)); setContentView(layout);
 web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true);
 web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false);
 web.setWebChromeClient(new WebChromeClient(){ @Override public void onProgressChanged(WebView v,int p){progress.setProgress(p);progress.setVisibility(p==100?View.GONE:View.VISIBLE);} });
 web.setWebViewClient(new WebViewClient(){
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){Uri u=r.getUrl(); if("https".equals(u.getScheme())&&"algovision-humw.onrender.com".equals(u.getHost()))return false; if("https".equals(u.getScheme())){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception ignored){}} return true;}
 @Override public void onReceivedError(WebView v,WebResourceRequest r,WebResourceError e){if(r.isForMainFrame())retry.setVisibility(View.VISIBLE);}
 @Override public void onReceivedHttpError(WebView v,WebResourceRequest r,WebResourceResponse e){if(r.isForMainFrame())retry.setVisibility(View.VISIBLE);}
 });
 retry.setOnClickListener(v->{retry.setVisibility(View.GONE);web.loadUrl(HOME);});
 if(state==null||web.restoreState(state)==null)web.loadUrl(HOME);
 }
 @Override protected void onSaveInstanceState(Bundle b){web.saveState(b);super.onSaveInstanceState(b);}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
   }
