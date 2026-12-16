package com.iab.omid.library.unity3d.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f45907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f45908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f45909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f45910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f45911e;

    public d(Handler r3, Context r4, a r5, c r6) {
        super(r3);
        this.f45907a = r4;
        this.f45908b = (AudioManager) r4.getSystemService("audio");
        this.f45909c = r5;
        this.f45910d = r6;
    }

    private float a() {
        int r3 = this.f45908b.getStreamVolume(3);
        int r4 = this.f45908b.getStreamMaxVolume(3);
        return this.f45909c.a(r3, r4);
    }

    private void b() {
        this.f45910d.a(this.f45911e);
    }

    public void c() {
        this.f45911e = a();
        b();
        this.f45907a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f45907a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r3) {
        super.onChange(r3);
        float r4 = a();
        if (a(r4) == false) goto L6;
        this.f45911e = r4;
        b();
        return;
    }

    private boolean a(float r3) {
        if (r3 == this.f45911e) goto L6;
        return true;
    L6:
        return false;
    }
}
