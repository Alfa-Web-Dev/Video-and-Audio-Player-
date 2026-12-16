package com.airbnb.lottie.model;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Font {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Typeface f22814e;

    public Font(String r3, String r4, String r5, float r6) {
        this.f22810a = r3;
        this.f22811b = r4;
        this.f22812c = r5;
        this.f22813d = r6;
    }

    public String a() {
        return this.f22810a;
    }

    public String b() {
        return this.f22811b;
    }

    public String c() {
        return this.f22812c;
    }

    public Typeface d() {
        return this.f22814e;
    }

    public void e(Typeface r3) {
        this.f22814e = r3;
    }
}
