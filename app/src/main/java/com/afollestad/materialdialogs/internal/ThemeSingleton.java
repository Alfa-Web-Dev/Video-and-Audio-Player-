package com.afollestad.materialdialogs.internal;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.afollestad.materialdialogs.GravityEnum;

/* JADX INFO: loaded from: classes2.dex */
public class ThemeSingleton {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static ThemeSingleton f22339w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f22343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f22344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f22345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f22348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f22351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f22353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f22355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public GravityEnum f22357r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public GravityEnum f22358s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public GravityEnum f22359t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public GravityEnum f22360u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public GravityEnum f22361v;

    public ThemeSingleton() {
        this.f22340a = false;
        this.f22341b = 0;
        this.f22342c = 0;
        this.f22343d = null;
        this.f22344e = null;
        this.f22345f = null;
        this.f22346g = 0;
        this.f22347h = 0;
        this.f22348i = null;
        this.f22349j = 0;
        this.f22350k = 0;
        this.f22351l = null;
        this.f22352m = 0;
        this.f22353n = 0;
        this.f22354o = 0;
        this.f22355p = 0;
        this.f22356q = 0;
        GravityEnum r3 = GravityEnum.f22205a;
        this.f22357r = r3;
        this.f22358s = r3;
        this.f22359t = GravityEnum.f22207c;
        this.f22360u = r3;
        this.f22361v = r3;
    }

    public static ThemeSingleton a() {
        return b(true);
    }

    public static ThemeSingleton b(boolean r3) {
        if (f22339w != null) goto L7;
        if (r3 == false) goto L7;
        f22339w = new ThemeSingleton();
    L7:
        return f22339w;
    }
}
