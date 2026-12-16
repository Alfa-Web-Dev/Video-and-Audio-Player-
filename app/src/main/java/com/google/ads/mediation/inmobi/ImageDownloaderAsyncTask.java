package com.google.ads.mediation.inmobi;

import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
class ImageDownloaderAsyncTask extends AsyncTask<Object, Void, HashMap<String, Drawable>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DrawableDownloadListener f32537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InMobiMemoryCache f32538c;

    interface DrawableDownloadListener {
        void a(HashMap r3);

        void b();
    }

    public ImageDownloaderAsyncTask(DrawableDownloadListener r3) {
        this.f32538c = new InMobiMemoryCache();
        this.f32537b = r3;
        this.f32536a = 10;
    }

    private Future b(final URL r3, ExecutorService r4) {
        return r4.submit(new AnonymousClass1(this, r3));
    }

    protected HashMap a(Object... r6) {
        HashMap r7 = (HashMap) r6[0];
        ExecutorService r3 = Executors.newCachedThreadPool();
    L10:
        e = e;
    L15:
        e.printStackTrace();
        return null;
    L8:
        e = e;
    L6:
        e = e;
        goto L15
    L4:
        if (this.f32538c.get(String.valueOf(r7.get("icon_key"))) == null) goto L12;
        Drawable r8 = this.f32538c.get(String.valueOf(r7.get("icon_key")));     // Catch: TimeoutException -> L6 ExecutionException -> L8 InterruptedException -> L10
    L13:
        HashMap r4 = new HashMap();     // Catch: TimeoutException -> L6 ExecutionException -> L8 InterruptedException -> L10
        r4.put("icon_key", r8);     // Catch: TimeoutException -> L6 ExecutionException -> L8 InterruptedException -> L10
        return r4;
    L12:
        Drawable r5 = (Drawable) b((URL) r7.get("icon_key"), r3).get(this.f32536a, TimeUnit.SECONDS);     // Catch: TimeoutException -> L6 ExecutionException -> L8 InterruptedException -> L10
        this.f32538c.c(String.valueOf(r7.get("icon_key")), r5);     // Catch: TimeoutException -> L6 ExecutionException -> L8 InterruptedException -> L10
        r8 = r5;
        goto L13
    }

    protected void c(HashMap r3) {
        super.onPostExecute(r3);
        if (r3 == null) goto L6;
        this.f32537b.a(r3);
        return;
    L6:
        this.f32537b.b();
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ HashMap<String, Drawable> doInBackground(Object[] r3) {
        return a(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(HashMap<String, Drawable> r3) {
        c(r3);
    }
}
