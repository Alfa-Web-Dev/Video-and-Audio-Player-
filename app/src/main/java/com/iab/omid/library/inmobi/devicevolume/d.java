package com.iab.omid.library.inmobi.devicevolume;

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
    private final Handler f45630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f45631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AudioManager f45632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.inmobi.devicevolume.a f45633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f45634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Float> f45635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f45636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f45637h;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f45638a;

        /* JADX INFO: renamed from: com.iab.omid.library.inmobi.devicevolume.d$a$a, reason: collision with other inner class name */
        class RunnableC0199a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f45639a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f45640b;

            RunnableC0199a(a r3, float r4) {
                this.f45640b = r3;
                this.f45639a = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.d(this.f45640b.f45638a).a(this.f45639a);
            }
        }

        a(d r3) {
            this.f45638a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            float r3 = d.a(this.f45638a);
            d.b(this.f45638a).set(false);
            if (((Float) d.c(this.f45638a).getAndSet(Float.valueOf(r3))).floatValue() == r3) goto L6;
            d.e(this.f45638a).post(new RunnableC0199a(this, r3));
            return;
        }
    }

    public d(Handler r3, Context r4, com.iab.omid.library.inmobi.devicevolume.a r5, c r6) {
        super(r3);
        this.f45635f = new AtomicReference(Float.valueOf(-1.0f));
        this.f45636g = new AtomicBoolean(false);
        this.f45637h = Executors.newSingleThreadExecutor();
        this.f45630a = r3;
        this.f45631b = r4;
        this.f45632c = (AudioManager) r4.getSystemService("audio");
        this.f45633d = r5;
        this.f45634e = r6;
    }

    private float a() {
        int r3 = this.f45632c.getStreamVolume(3);
        int r4 = this.f45632c.getStreamMaxVolume(3);
        return this.f45633d.a(r3, r4);
    }

    static /* synthetic */ AtomicBoolean b(d r3) {
        return r3.f45636g;
    }

    static /* synthetic */ AtomicReference c(d r3) {
        return r3.f45635f;
    }

    static /* synthetic */ c d(d r3) {
        return r3.f45634e;
    }

    static /* synthetic */ Handler e(d r3) {
        return r3.f45630a;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r3) {
        if (this.f45636g.getAndSet(true) == false) goto L5;
        return;
    L5:
        d();
    }

    static /* synthetic */ float a(d r3) {
        return r3.a();
    }

    private void d() {
        this.f45637h.submit(new a(this));
    }

    public void b() {
        d();
        this.f45631b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void c() {
        this.f45631b.getContentResolver().unregisterContentObserver(this);
    }
}
