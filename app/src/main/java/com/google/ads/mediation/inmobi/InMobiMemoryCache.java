package com.google.ads.mediation.inmobi;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class InMobiMemoryCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f32554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f32555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f32556c;

    InMobiMemoryCache() {
        this.f32554a = Collections.synchronizedMap(new LinkedHashMap(10, 1.5f, true));
        this.f32555b = 0;
        this.f32556c = 1000000;
        d(Runtime.getRuntime().maxMemory() / 4);
    }

    private void a() {
        Log.i("MemoryCache", "cache size=" + this.f32555b + " length=" + this.f32554a.size());
        if (this.f32555b <= this.f32556c) goto L14;
        Iterator r3 = this.f32554a.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L9;
        this.f32555b -= b(((BitmapDrawable) ((Map.Entry) r3.next()).getValue()).getBitmap());
        r3.remove();
        if (this.f32555b > this.f32556c) goto L6;
    L9:
        Log.i("MemoryCache", "Clean cache. New size " + this.f32554a.size());
        return;
    }

    private long b(Bitmap r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.getRowBytes() * r3.getHeight();
    }

    private void d(long r5) {
        this.f32556c = r5;
        Log.i("MemoryCache", "MemoryCache will use up to " + ((this.f32556c / 1024.0d) / 1024.0d) + "MB");
    }

    void c(String r5, Drawable r6) {
    L5:
        th = move-exception;
        th.printStackTrace();
        return;
    L3:
        if (this.f32554a.containsKey(r5) == false) goto L7;
        this.f32555b -= b(((BitmapDrawable) this.f32554a.get(r5)).getBitmap());     // Catch: Throwable -> L5
    L7:
        this.f32554a.put(r5, r6);     // Catch: Throwable -> L5
        this.f32555b += b(((BitmapDrawable) r6).getBitmap());     // Catch: Throwable -> L5
        a();     // Catch: Throwable -> L5
        Log.d("MemoryCache", "Drawable used from cache");     // Catch: Throwable -> L5
    }

    public void clear() {
        this.f32554a.clear();     // Catch: NullPointerException -> L4
        this.f32555b = 0;     // Catch: NullPointerException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public Drawable get(String r3) {
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    L4:
        if (this.f32554a.containsKey(r3) == true) goto L6;
        return null;
    L6:
        return (Drawable) this.f32554a.get(r3);
    }
}
