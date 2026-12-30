package com.rahman.hajira;
import android.app.Activity; import android.content.Intent; import android.net.Uri; import android.os.Bundle;
import android.webkit.*; import java.io.*;
public class MainActivity extends Activity {
  WebView web; ValueCallback<Uri[]> picker; String pending;
  protected void onCreate(Bundle b) {
    super.onCreate(b); web = new WebView(this); setContentView(web); web.setOverScrollMode(android.view.View.OVER_SCROLL_NEVER);
    web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true);
    web.getSettings().setTextZoom(Math.max(85, Math.min(115, Math.round(getResources().getConfiguration().fontScale * 100))));
    web.addJavascriptInterface(new Bridge(), "A");
    web.setWebChromeClient(new WebChromeClient() {
      public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
        if (picker != null) picker.onReceiveValue(null);
        picker = cb;
        try { startActivityForResult(p.createIntent(), 1); } catch (Exception e) { picker = null; return false; }
        return true;
      }
    });
    web.loadUrl("file:///android_asset/index.html");
  }
  protected void onActivityResult(int q, int r, Intent d) {
    if (q == 1 && picker != null) { picker.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r, d)); picker = null; }
    if (q == 2 && r == RESULT_OK && d != null && pending != null) {
      String msg = "ব্যাকআপ সেভ হয়েছে";
      try { OutputStream o = getContentResolver().openOutputStream(d.getData()); o.write(pending.getBytes("UTF-8")); o.close(); }
      catch (Exception e) { msg = "ব্যাকআপ হয়নি"; }
      android.widget.Toast.makeText(this, msg, 1).show();
    }
  }
  public void onBackPressed() {
    web.evaluateJavascript("back()", new ValueCallback<String>() {
      public void onReceiveValue(String v) { if (!"true".equals(v)) finish(); } });
  }
  class Bridge {
    @JavascriptInterface public String load() throws IOException {
      File f = new File(getFilesDir(), "data.json"); if (!f.exists()) return "";
      byte[] b = new byte[(int) f.length()]; DataInputStream in = new DataInputStream(new FileInputStream(f));
      in.readFully(b); in.close(); return new String(b, "UTF-8");
    }
    @JavascriptInterface public boolean save(String s) {
      try { File t = new File(getFilesDir(), "data.tmp"); FileOutputStream o = new FileOutputStream(t);
        o.write(s.getBytes("UTF-8")); o.getFD().sync(); o.close();
        return t.renameTo(new File(getFilesDir(), "data.json")); } catch (Exception e) { return false; }
    }
    @JavascriptInterface public void share(String s) {
      Intent i = new Intent(Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT, s);
      startActivity(Intent.createChooser(i, "শেয়ার করুন"));
    }
    @JavascriptInterface public void backup(String s) {
      pending = s; Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE);
      i.setType("application/json"); i.putExtra(Intent.EXTRA_TITLE, "hajira-backup-" + System.currentTimeMillis() + ".json");
      startActivityForResult(i, 2);
    }
  }
}
