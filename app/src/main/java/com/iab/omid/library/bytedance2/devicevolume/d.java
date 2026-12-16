package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f45500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f45501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f45502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f45503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f45504e;

    public d(Handler r3, Context r4, a r5, c r6) {
        super(r3);
        this.f45500a = r4;
        this.f45501b = (AudioManager) r4.getSystemService("audio");
        this.f45502c = r5;
        this.f45503d = r6;
    }

    private float a() {
        int r3 = this.f45501b.getStreamVolume(3);
        int r4 = this.f45501b.getStreamMaxVolume(3);
        return this.f45502c.a(r3, r4);
    }

    private void b() {
        this.f45503d.a(this.f45504e);
    }

    public void c() {
        this.f45504e = a();
        b();
        this.f45500a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f45500a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r3) {
        super.onChange(r3);
        float r4 = a();
        if (a(r4) == false) goto L6;
        this.f45504e = r4;
        b();
        return;
    }

    private boolean a(float r3) {
        if (r3 == this.f45504e) goto L6;
        return true;
    L6:
        return false;
    }
}
