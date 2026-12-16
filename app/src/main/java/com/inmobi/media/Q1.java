package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f47268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f47270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioAttributes f47271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AudioFocusRequest f47272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AudioManager.OnAudioFocusChangeListener f47273f;

    public Q1(Context r3) {
        Intrinsics.h(r3, "context");
        Context r4 = r3.getApplicationContext();
        Intrinsics.g(r4, "getApplicationContext(...)");
        this.f47268a = r4;
        AudioAttributes r5 = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        Intrinsics.g(r5, "build(...)");
        this.f47271d = r5;
    }

    public final void a() {
        this.f47269b = false;
        Object r3 = this.f47268a.getSystemService("audio");
        if ((r3 instanceof AudioManager) == false) goto L5;
        AudioManager r4 = (AudioManager) r3;
    L6:
        if (r4 != null) goto L8;
        return;
    L8:
        if (Build.VERSION.SDK_INT < 26) goto L13;
        AudioFocusRequest r5 = this.f47272e;
        if (r5 == null) goto L18;
        androidx.media3.common.audio.l.a(r4, r5);
        return;
    L18:
        return;
    L13:
        AudioManager.OnAudioFocusChangeListener r6 = this.f47273f;
        if (r6 == null) goto L19;
        r4.abandonAudioFocus(r6);
        return;
    L19:
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new i0.a4(this);
    }

    public final void c() {
        WeakReference r3 = this.f47270c;
        if (r3 == null) goto L5;
        r3.clear();
    L5:
        this.f47270c = null;
        a();
        if (Build.VERSION.SDK_INT < 26) goto L8;
        this.f47272e = null;
    L8:
        this.f47273f = null;
    }

    public final boolean d() {
        Object r3 = this.f47268a.getSystemService("audio");
        if ((r3 instanceof AudioManager) == false) goto L5;
        AudioManager r4 = (AudioManager) r3;
    L7:
        if (r4 != null) goto L9;
    L20:
        int r5 = 0;
    L22:
        if (r5 != 1) goto L24;
        return true;
    L24:
        return false;
    L9:
        if (this.f47273f != null) goto L12;
        this.f47273f = b();
    L12:
        if (Build.VERSION.SDK_INT >= 26) goto L14;
        r5 = r4.requestAudioFocus(this.f47273f, 3, 2);
        goto L22
    L14:
        if (this.f47272e != null) goto L16;
        AudioFocusRequest.Builder r6 = androidx.media3.common.audio.f.a(androidx.media3.common.audio.j.a(2), this.f47271d);
        AudioManager.OnAudioFocusChangeListener r7 = this.f47273f;
        Intrinsics.e(r7);
        AudioFocusRequest r8 = androidx.media3.common.audio.i.a(androidx.media3.common.audio.h.a(r6, r7, ((Wb) AbstractC3130o6.f48867e.getValue()).f47649a));
        Intrinsics.g(r8, "build(...)");
        this.f47272e = r8;
    L16:
        AudioFocusRequest r9 = this.f47272e;
        if (r9 == null) goto L20;
        r5 = androidx.media3.common.audio.m.a(r4, r9);
        goto L22
    L5:
        r4 = null;
        goto L7
    }

    public static final void a(Q1 r3, int r4) {
        if (r4 != (-2)) goto L5;
        r3.f47269b = true;
        WeakReference r5 = r3.f47270c;
        if (r5 == null) goto L31;
        P1 r6 = (P1) r5.get();
        if (r6 == null) goto L32;
        r6.a();
        return;
    L32:
        return;
    L31:
        return;
    L5:
        if (r4 == (-1)) goto L17;
        if (r4 == 1) goto L9;
        return;
    L9:
        if (r3.f47269b == false) goto L15;
        WeakReference r7 = r3.f47270c;
        if (r7 == null) goto L15;
        P1 r8 = (P1) r7.get();
        if (r8 == null) goto L15;
        r8.b();
    L15:
        r3.f47269b = false;
        return;
    L17:
        r3.f47269b = false;
        WeakReference r9 = r3.f47270c;
        if (r9 == null) goto L29;
        P1 r10 = (P1) r9.get();
        if (r10 == null) goto L30;
        r10.a();
        return;
    L30:
        return;
    }
}
