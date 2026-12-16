package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f46054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f46055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AudioManager f46056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.a f46057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f46058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Float> f46059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f46060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f46061h;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f46062a;

        /* JADX INFO: renamed from: com.iab.omid.library.vungle.devicevolume.d$a$a, reason: collision with other inner class name */
        public class RunnableC0212a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ float f46063a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f46064b;

            public RunnableC0212a(a r3, float r4) {
                this.f46064b = r3;
                this.f46063a = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.d(this.f46064b.f46062a).a(this.f46063a);
            }
        }

        public a(d r3) {
            this.f46062a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            float r3 = d.a(this.f46062a);
            d.b(this.f46062a).set(false);
            if (((Float) d.c(this.f46062a).getAndSet(Float.valueOf(r3))).floatValue() == r3) goto L6;
            d.e(this.f46062a).post(new RunnableC0212a(this, r3));
            return;
        }
    }

    public d(Handler r3, Context r4, com.iab.omid.library.vungle.devicevolume.a r5, c r6) {
        super(r3);
        this.f46059f = new AtomicReference(Float.valueOf(-1.0f));
        this.f46060g = new AtomicBoolean(false);
        this.f46061h = Executors.newSingleThreadExecutor();
        this.f46054a = r3;
        this.f46055b = r4;
        this.f46056c = (AudioManager) r4.getSystemService("audio");
        this.f46057d = r5;
        this.f46058e = r6;
    }

    private float a() {
        int r3 = this.f46056c.getStreamVolume(3);
        int r4 = this.f46056c.getStreamMaxVolume(3);
        return this.f46057d.a(r3, r4);
    }

    public static /* synthetic */ AtomicBoolean b(d r3) {
        return r3.f46060g;
    }

    public static /* synthetic */ AtomicReference c(d r3) {
        return r3.f46059f;
    }

    public static /* synthetic */ c d(d r3) {
        return r3.f46058e;
    }

    public static /* synthetic */ Handler e(d r3) {
        return r3.f46054a;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r3) {
        if (this.f46060g.getAndSet(true) == false) goto L5;
        return;
    L5:
        d();
    }

    public static /* synthetic */ float a(d r3) {
        return r3.a();
    }

    private void d() {
        this.f46061h.submit(new a(this));
    }

    public void b() {
        d();
        this.f46055b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void c() {
        this.f46055b.getContentResolver().unregisterContentObserver(this);
    }
}
