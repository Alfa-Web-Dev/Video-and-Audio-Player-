package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import androidx.mediarouter.media.SystemMediaRouteProvider;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static double f54942f = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f54943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AudioManager f54944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f54946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f54947e;

    private static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<d> f54948a;

        public a(d r3) {
            this.f54948a = new WeakReference(r3);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r5, Intent r6) {
            if (SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION.equals(r6.getAction()) == true) goto L5;
            return;
        L5:
            if (r6.getIntExtra(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.EXTRA_VOLUME_STREAM_TYPE, -1) != 3) goto L15;
            d r7 = this.f54948a.get();
            if (r7 == null) goto L16;
            b r8 = r7.b();
            if (r8 == null) goto L17;
            double r3 = r7.a();
            if (r3 < 0.0d) goto L18;
            r8.a(r3);
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        }
    }

    public interface b {
        void a(double r3);
    }

    static {
    }

    public d(Context r3) {
        this.f54945c = false;
        this.f54943a = r3;
        this.f54944b = (AudioManager) r3.getApplicationContext().getSystemService("audio");
    }

    public double a() {
        AudioManager r3 = this.f54944b;
        int r4 = -1;
        if (r3 == null) goto L5;
        int r5 = r3.getStreamMaxVolume(3);
    L6:
        AudioManager r6 = this.f54944b;
        if (r6 == null) goto L9;
        r4 = r6.getStreamVolume(3);
    L9:
        double r7 = (((double) r4) * 100.0d) / ((double) r5);
        f54942f = r7;
        return r7;
    L5:
        r5 = -1;
        goto L6
    }

    public b b() {
        return this.f54946d;
    }

    public void c() {
        if (this.f54943a == null) goto L6;
        this.f54947e = new a(this);
        IntentFilter r3 = new IntentFilter();
        r3.addAction(SystemMediaRouteProvider.LegacyImpl.VolumeChangeReceiver.VOLUME_CHANGED_ACTION);
        this.f54943a.registerReceiver(this.f54947e, r3);
        this.f54945c = true;
        return;
    }

    public void d() {
        if (this.f54945c == false) goto L13;
        Context r3 = this.f54943a;
        if (r3 == null) goto L14;
        r3.unregisterReceiver(this.f54947e);     // Catch: Exception -> L8
        this.f54946d = null;     // Catch: Exception -> L8
        this.f54945c = false;     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        return;
    }

    public void a(b r3) {
        this.f54946d = r3;
    }
}
