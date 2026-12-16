package com.rocks.music.ytube;

import android.os.AsyncTask;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class LoadDetailsTask extends AsyncTask<String, String, String> {
    private URL url;
    private HttpURLConnection urlConnection;

    public LoadDetailsTask(String r3) throws MalformedURLException {
        this.url = new URL(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(String[] r3) {
        return doInBackground2(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r3) {
        onPostExecute(r3);
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected String doInBackground2(String... r4) {
        StringBuilder r5 = new StringBuilder();
        this.urlConnection = (HttpURLConnection) this.url.openConnection();     // Catch: Throwable -> L8 Exception -> L10
        BufferedReader r3 = new BufferedReader(new InputStreamReader(new BufferedInputStream(this.urlConnection.getInputStream())));     // Catch: Throwable -> L8 Exception -> L10
    L4:
        String r6 = r3.readLine();     // Catch: Throwable -> L8 Exception -> L10
        if (r6 == null) goto L12;
        r5.append(r6);     // Catch: Throwable -> L8 Exception -> L10
    L12:
        this.urlConnection.disconnect();
        return r5.toString();
    L10:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        this.urlConnection.disconnect();
        throw th;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    protected void onPostExecute(String r3) {
        super.onPostExecute(r3);
    }
}
