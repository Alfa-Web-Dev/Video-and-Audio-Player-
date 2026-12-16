package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FontCharacter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f22816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f22817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f22818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f22819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f22820f;

    public FontCharacter(List r3, char r4, double r5, double r6, String r7, String r8) {
        this.f22815a = r3;
        this.f22816b = r4;
        this.f22817c = r5;
        this.f22818d = r6;
        this.f22819e = r7;
        this.f22820f = r8;
    }

    public static int c(char r3, String r4, String r5) {
        return (((r3 * 31) + r4.hashCode()) * 31) + r5.hashCode();
    }

    public List a() {
        return this.f22815a;
    }

    public double b() {
        return this.f22818d;
    }

    public int hashCode() {
        return c(this.f22816b, this.f22820f, this.f22819e);
    }
}
