package com.fhforhad.massmanager;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PrintAttributes;
import android.print.PageRange;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebView;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "NativePrint")
public class PrintPlugin extends Plugin {
    @PluginMethod
    public void print(final PluginCall call) {
        getActivity().runOnUiThread(() -> {
            try {
                WebView webView = getBridge().getWebView();
                PrintManager pm = (PrintManager) getActivity().getSystemService(Context.PRINT_SERVICE);
                String jobName = "Mass Manager Report";
                PrintDocumentAdapter adapter = webView.createPrintDocumentAdapter(jobName);
                // অ্যাপের সবুজ পটভূমি যেন কাগজে না আসে; ছাপা শেষে আবার ফেরত
                webView.setBackgroundColor(Color.WHITE);
                PrintDocumentAdapter clean = new PrintDocumentAdapter() {
                    @Override public void onStart() { adapter.onStart(); }
                    @Override public void onLayout(PrintAttributes oldA, PrintAttributes newA, CancellationSignal signal, LayoutResultCallback callback, Bundle extras) {
                        adapter.onLayout(oldA, newA, signal, callback, extras);
                    }
                    @Override public void onWrite(PageRange[] pages, ParcelFileDescriptor file, CancellationSignal signal, WriteResultCallback callback) {
                        adapter.onWrite(pages, file, signal, callback);
                    }
                    @Override public void onFinish() {
                        adapter.onFinish();
                        webView.setBackgroundColor(Color.rgb(13, 138, 83));
                    }
                };
                pm.print(jobName, clean, new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build());
                call.resolve();
            } catch (Exception e) {
                call.reject(String.valueOf(e.getMessage()));
            }
        });
    }
}
