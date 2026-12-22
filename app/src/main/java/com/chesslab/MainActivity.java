package com.chesslab;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state){super.onCreate(state); web=new WebView(this); setContentView(web);
 WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
 web.getSettings().setJavaScriptEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false);
 web.setWebViewClient(new WebViewClient(){@Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){return loader.shouldInterceptRequest(r.getUrl());} @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});
 web.loadUrl("https://appassets.androidplatform.net/assets/index.html"); }
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
