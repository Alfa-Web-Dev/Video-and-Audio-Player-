package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes2.dex */
public class Marker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22828c;

    public Marker(String r3, float r4, float r5) {
        this.f22826a = r3;
        this.f22828c = r5;
        this.f22827b = r4;
    }

    public boolean a(String r5) {
        if (this.f22826a.equalsIgnoreCase(r5) == false) goto L6;
        return true;
    L6:
        if (this.f22826a.endsWith("\r") == false) goto L10;
        String r3 = this.f22826a;
        if (r3.substring(0, r3.length() - 1).equalsIgnoreCase(r5) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
