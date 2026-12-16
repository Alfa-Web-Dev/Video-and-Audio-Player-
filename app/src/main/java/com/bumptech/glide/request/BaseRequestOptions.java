package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.DrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableTransformation;
import com.bumptech.glide.load.resource.gif.GifOptions;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseRequestOptions<T extends BaseRequestOptions<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f25397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DiskCacheStrategy f25398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Priority f25399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f25400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f25402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f25405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f25406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Key f25407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f25409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f25410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Options f25412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f25413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Class f25414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f25415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Resources.Theme f25416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f25417v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f25418w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f25419x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25420y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f25421z;

    public BaseRequestOptions() {
        this.f25397b = 1.0f;
        this.f25398c = DiskCacheStrategy.f24718e;
        this.f25399d = Priority.f24407c;
        this.f25404i = true;
        this.f25405j = -1;
        this.f25406k = -1;
        this.f25407l = EmptySignature.c();
        this.f25409n = true;
        this.f25412q = new Options();
        this.f25413r = new CachedHashCodeArrayMap();
        this.f25414s = Object.class;
        this.f25420y = true;
    }

    private boolean W(int r3) {
        return X(this.f25396a, r3);
    }

    private static boolean X(int r3, int r4) {
        if ((r3 & r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private BaseRequestOptions h0(DownsampleStrategy r3, Transformation r4) {
        return q0(r3, r4, false);
    }

    private BaseRequestOptions p0(DownsampleStrategy r3, Transformation r4) {
        return q0(r3, r4, true);
    }

    private BaseRequestOptions q0(DownsampleStrategy r3, Transformation r4, boolean r5) {
        if (r5 == false) goto L4;
        BaseRequestOptions r6 = C0(r3, r4);
    L5:
        r6.f25420y = true;
        return r6;
    L4:
        r6 = i0(r3, r4);
        goto L5
    }

    private BaseRequestOptions r0() {
        return this;
    }

    public final boolean A() {
        return this.f25419x;
    }

    public BaseRequestOptions A0(Transformation r3) {
        return B0(r3, true);
    }

    public final Options B() {
        return this.f25412q;
    }

    BaseRequestOptions B0(Transformation r3, boolean r4) {
        if (this.f25417v == true) goto L5;
        DrawableTransformation r5 = new DrawableTransformation(r3, r4);
        D0(Bitmap.class, r3, r4);
        D0(Drawable.class, r5, r4);
        D0(BitmapDrawable.class, r5.c(), r4);
        D0(GifDrawable.class, new GifDrawableTransformation(r3), r4);
        return t0();
    L5:
        return i().B0(r3, r4);
    }

    public final int C() {
        return this.f25405j;
    }

    final BaseRequestOptions C0(DownsampleStrategy r3, Transformation r4) {
        if (this.f25417v == true) goto L5;
        n(r3);
        return A0(r4);
    L5:
        return i().C0(r3, r4);
    }

    public final int D() {
        return this.f25406k;
    }

    BaseRequestOptions D0(Class r3, Transformation r4, boolean r5) {
        if (this.f25417v == true) goto L5;
        Preconditions.d(r3);
        Preconditions.d(r4);
        this.f25413r.put(r3, r4);
        int r6 = this.f25396a;
        this.f25409n = true;
        this.f25396a = 67584 | r6;
        this.f25420y = false;
        if (r5 == false) goto L10;
        this.f25396a = r6 | 198656;
        this.f25408m = true;
    L10:
        return t0();
    L5:
        return i().D0(r3, r4, r5);
    }

    public final Drawable E() {
        return this.f25402g;
    }

    public BaseRequestOptions E0(Transformation... r3) {
        if (r3.length <= 1) goto L7;
        return B0(new MultiTransformation(r3), true);
    L7:
        if (r3.length != 1) goto L11;
        return A0(r3[0]);
    L11:
        return t0();
    }

    public final int F() {
        return this.f25403h;
    }

    public BaseRequestOptions F0(Transformation... r3) {
        return B0(new MultiTransformation(r3), true);
    }

    public final Priority G() {
        return this.f25399d;
    }

    public BaseRequestOptions G0(boolean r3) {
        if (this.f25417v == true) goto L5;
        this.f25421z = r3;
        this.f25396a |= 1048576;
        return t0();
    L5:
        return i().G0(r3);
    }

    public final Class J() {
        return this.f25414s;
    }

    public final Key K() {
        return this.f25407l;
    }

    public final float L() {
        return this.f25397b;
    }

    public final Resources.Theme M() {
        return this.f25416u;
    }

    public final Map N() {
        return this.f25413r;
    }

    public final boolean O() {
        return this.f25421z;
    }

    public final boolean P() {
        return this.f25418w;
    }

    protected final boolean Q() {
        return this.f25417v;
    }

    public final boolean R() {
        return W(4);
    }

    public final boolean S(BaseRequestOptions r3) {
        if (Float.compare(r3.f25397b, this.f25397b) == 0) goto L5;
        return false;
    L5:
        if (this.f25401f == r3.f25401f) goto L7;
        return false;
    L7:
        if (Util.e(this.f25400e, r3.f25400e) == true) goto L9;
        return false;
    L9:
        if (this.f25403h == r3.f25403h) goto L11;
        return false;
    L11:
        if (Util.e(this.f25402g, r3.f25402g) == true) goto L13;
        return false;
    L13:
        if (this.f25411p == r3.f25411p) goto L15;
        return false;
    L15:
        if (Util.e(this.f25410o, r3.f25410o) == true) goto L17;
        return false;
    L17:
        if (this.f25404i == r3.f25404i) goto L19;
        return false;
    L19:
        if (this.f25405j == r3.f25405j) goto L21;
        return false;
    L21:
        if (this.f25406k == r3.f25406k) goto L23;
        return false;
    L23:
        if (this.f25408m == r3.f25408m) goto L25;
        return false;
    L25:
        if (this.f25409n == r3.f25409n) goto L27;
        return false;
    L27:
        if (this.f25418w == r3.f25418w) goto L29;
        return false;
    L29:
        if (this.f25419x == r3.f25419x) goto L31;
        return false;
    L31:
        if (this.f25398c.equals(r3.f25398c) == true) goto L33;
        return false;
    L33:
        if (this.f25399d == r3.f25399d) goto L35;
        return false;
    L35:
        if (this.f25412q.equals(r3.f25412q) == true) goto L37;
        return false;
    L37:
        if (this.f25413r.equals(r3.f25413r) == true) goto L39;
        return false;
    L39:
        if (this.f25414s.equals(r3.f25414s) == true) goto L41;
        return false;
    L41:
        if (Util.e(this.f25407l, r3.f25407l) == true) goto L43;
        return false;
    L43:
        if (Util.e(this.f25416u, r3.f25416u) == false) goto L67;
        return true;
    L67:
        return false;
    }

    public final boolean T() {
        return this.f25404i;
    }

    public final boolean U() {
        return W(8);
    }

    boolean V() {
        return this.f25420y;
    }

    public final boolean Y() {
        return W(256);
    }

    public final boolean Z() {
        return this.f25409n;
    }

    public final boolean a0() {
        return this.f25408m;
    }

    public BaseRequestOptions b(BaseRequestOptions r5) {
        if (this.f25417v == false) goto L7;
        return i().b(r5);
    L7:
        if (X(r5.f25396a, 2) == false) goto L10;
        this.f25397b = r5.f25397b;
    L10:
        if (X(r5.f25396a, 262144) == false) goto L13;
        this.f25418w = r5.f25418w;
    L13:
        if (X(r5.f25396a, 1048576) == false) goto L16;
        this.f25421z = r5.f25421z;
    L16:
        if (X(r5.f25396a, 4) == false) goto L19;
        this.f25398c = r5.f25398c;
    L19:
        if (X(r5.f25396a, 8) == false) goto L22;
        this.f25399d = r5.f25399d;
    L22:
        if (X(r5.f25396a, 16) == false) goto L25;
        this.f25400e = r5.f25400e;
        this.f25401f = 0;
        this.f25396a &= -33;
    L25:
        if (X(r5.f25396a, 32) == false) goto L28;
        this.f25401f = r5.f25401f;
        this.f25400e = null;
        this.f25396a &= -17;
    L28:
        if (X(r5.f25396a, 64) == false) goto L31;
        this.f25402g = r5.f25402g;
        this.f25403h = 0;
        this.f25396a &= -129;
    L31:
        if (X(r5.f25396a, 128) == false) goto L34;
        this.f25403h = r5.f25403h;
        this.f25402g = null;
        this.f25396a &= -65;
    L34:
        if (X(r5.f25396a, 256) == false) goto L37;
        this.f25404i = r5.f25404i;
    L37:
        if (X(r5.f25396a, 512) == false) goto L40;
        this.f25406k = r5.f25406k;
        this.f25405j = r5.f25405j;
    L40:
        if (X(r5.f25396a, 1024) == false) goto L43;
        this.f25407l = r5.f25407l;
    L43:
        if (X(r5.f25396a, 4096) == false) goto L46;
        this.f25414s = r5.f25414s;
    L46:
        if (X(r5.f25396a, 8192) == false) goto L49;
        this.f25410o = r5.f25410o;
        this.f25411p = 0;
        this.f25396a &= -16385;
    L49:
        if (X(r5.f25396a, 16384) == false) goto L52;
        this.f25411p = r5.f25411p;
        this.f25410o = null;
        this.f25396a &= -8193;
    L52:
        if (X(r5.f25396a, 32768) == false) goto L55;
        this.f25416u = r5.f25416u;
    L55:
        if (X(r5.f25396a, 65536) == false) goto L58;
        this.f25409n = r5.f25409n;
    L58:
        if (X(r5.f25396a, 131072) == false) goto L61;
        this.f25408m = r5.f25408m;
    L61:
        if (X(r5.f25396a, 2048) == false) goto L64;
        this.f25413r.putAll(r5.f25413r);
        this.f25420y = r5.f25420y;
    L64:
        if (X(r5.f25396a, 524288) == false) goto L67;
        this.f25419x = r5.f25419x;
    L67:
        if (this.f25409n == true) goto L69;
        this.f25413r.clear();
        int r3 = this.f25396a;
        this.f25408m = false;
        this.f25396a = r3 & (-133121);
        this.f25420y = true;
    L69:
        this.f25396a |= r5.f25396a;
        this.f25412q.d(r5.f25412q);
        return t0();
    }

    public final boolean b0() {
        return W(2048);
    }

    public BaseRequestOptions c() {
        if (this.f25415t == true) goto L5;
    L9:
        this.f25417v = true;
        return d0();
    L5:
        if (this.f25417v == true) goto L9;
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    public final boolean c0() {
        return Util.v(this.f25406k, this.f25405j);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return i();
    }

    public BaseRequestOptions d0() {
        this.f25415t = true;
        return r0();
    }

    public BaseRequestOptions e() {
        return C0(DownsampleStrategy.f25149e, new CenterCrop());
    }

    public BaseRequestOptions e0() {
        return i0(DownsampleStrategy.f25149e, new CenterCrop());
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof BaseRequestOptions) == true) goto L5;
        return false;
    L5:
        return S((BaseRequestOptions) r3);
    }

    public BaseRequestOptions f() {
        return p0(DownsampleStrategy.f25148d, new CenterInside());
    }

    public BaseRequestOptions f0() {
        return h0(DownsampleStrategy.f25148d, new CenterInside());
    }

    public BaseRequestOptions g() {
        return C0(DownsampleStrategy.f25148d, new CircleCrop());
    }

    public BaseRequestOptions g0() {
        return h0(DownsampleStrategy.f25147c, new FitCenter());
    }

    public int hashCode() {
        int r3 = Util.m(this.f25397b);
        int r4 = Util.p(this.f25401f, r3);
        int r5 = Util.q(this.f25400e, r4);
        int r6 = Util.p(this.f25403h, r5);
        int r7 = Util.q(this.f25402g, r6);
        int r8 = Util.p(this.f25411p, r7);
        int r9 = Util.q(this.f25410o, r8);
        int r10 = Util.r(this.f25404i, r9);
        int r11 = Util.p(this.f25405j, r10);
        int r12 = Util.p(this.f25406k, r11);
        int r13 = Util.r(this.f25408m, r12);
        int r14 = Util.r(this.f25409n, r13);
        int r15 = Util.r(this.f25418w, r14);
        int r16 = Util.r(this.f25419x, r15);
        int r17 = Util.q(this.f25398c, r16);
        int r18 = Util.q(this.f25399d, r17);
        int r19 = Util.q(this.f25412q, r18);
        int r20 = Util.q(this.f25413r, r19);
        int r21 = Util.q(this.f25414s, r20);
        int r22 = Util.q(this.f25407l, r21);
        return Util.q(this.f25416u, r22);
    }

    public BaseRequestOptions i() {
        BaseRequestOptions r3 = (BaseRequestOptions) super.clone();     // Catch: CloneNotSupportedException -> L4
        Options r4 = new Options();     // Catch: CloneNotSupportedException -> L4
        r3.f25412q = r4;     // Catch: CloneNotSupportedException -> L4
        r4.d(this.f25412q);     // Catch: CloneNotSupportedException -> L4
        CachedHashCodeArrayMap r5 = new CachedHashCodeArrayMap();     // Catch: CloneNotSupportedException -> L4
        r3.f25413r = r5;     // Catch: CloneNotSupportedException -> L4
        r5.putAll(this.f25413r);     // Catch: CloneNotSupportedException -> L4
        r3.f25415t = false;     // Catch: CloneNotSupportedException -> L4
        r3.f25417v = false;     // Catch: CloneNotSupportedException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    final BaseRequestOptions i0(DownsampleStrategy r3, Transformation r4) {
        if (this.f25417v == true) goto L5;
        n(r3);
        return B0(r4, false);
    L5:
        return i().i0(r3, r4);
    }

    public BaseRequestOptions j(Class r3) {
        if (this.f25417v == true) goto L5;
        this.f25414s = (Class) Preconditions.d(r3);
        this.f25396a |= 4096;
        return t0();
    L5:
        return i().j(r3);
    }

    public BaseRequestOptions j0(int r3) {
        return k0(r3, r3);
    }

    public BaseRequestOptions k0(int r3, int r4) {
        if (this.f25417v == true) goto L5;
        this.f25406k = r3;
        this.f25405j = r4;
        this.f25396a |= 512;
        return t0();
    L5:
        return i().k0(r3, r4);
    }

    public BaseRequestOptions l(DiskCacheStrategy r3) {
        if (this.f25417v == true) goto L5;
        this.f25398c = (DiskCacheStrategy) Preconditions.d(r3);
        this.f25396a |= 4;
        return t0();
    L5:
        return i().l(r3);
    }

    public BaseRequestOptions l0(int r3) {
        if (this.f25417v == true) goto L5;
        this.f25403h = r3;
        int r4 = this.f25396a | 128;
        this.f25402g = null;
        this.f25396a = r4 & (-65);
        return t0();
    L5:
        return i().l0(r3);
    }

    public BaseRequestOptions m() {
        return u0(GifOptions.f25310b, Boolean.TRUE);
    }

    public BaseRequestOptions m0(Drawable r3) {
        if (this.f25417v == true) goto L5;
        this.f25402g = r3;
        int r4 = this.f25396a | 64;
        this.f25403h = 0;
        this.f25396a = r4 & (-129);
        return t0();
    L5:
        return i().m0(r3);
    }

    public BaseRequestOptions n(DownsampleStrategy r3) {
        return u0(DownsampleStrategy.f25152h, Preconditions.d(r3));
    }

    public BaseRequestOptions n0(Priority r3) {
        if (this.f25417v == true) goto L5;
        this.f25399d = (Priority) Preconditions.d(r3);
        this.f25396a |= 8;
        return t0();
    L5:
        return i().n0(r3);
    }

    public BaseRequestOptions o(int r3) {
        if (this.f25417v == true) goto L5;
        this.f25401f = r3;
        int r4 = this.f25396a | 32;
        this.f25400e = null;
        this.f25396a = r4 & (-17);
        return t0();
    L5:
        return i().o(r3);
    }

    BaseRequestOptions o0(Option r3) {
        if (this.f25417v == true) goto L5;
        this.f25412q.e(r3);
        return t0();
    L5:
        return i().o0(r3);
    }

    public BaseRequestOptions q(Drawable r3) {
        if (this.f25417v == true) goto L5;
        this.f25400e = r3;
        int r4 = this.f25396a | 16;
        this.f25401f = 0;
        this.f25396a = r4 & (-33);
        return t0();
    L5:
        return i().q(r3);
    }

    public BaseRequestOptions r(int r3) {
        if (this.f25417v == true) goto L5;
        this.f25411p = r3;
        int r4 = this.f25396a | 16384;
        this.f25410o = null;
        this.f25396a = r4 & (-8193);
        return t0();
    L5:
        return i().r(r3);
    }

    public BaseRequestOptions s() {
        return p0(DownsampleStrategy.f25147c, new FitCenter());
    }

    public BaseRequestOptions t(DecodeFormat r3) {
        Preconditions.d(r3);
        return u0(Downsampler.f25157f, r3).u0(GifOptions.f25309a, r3);
    }

    protected final BaseRequestOptions t0() {
        if (this.f25415t == true) goto L7;
        return r0();
    L7:
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public BaseRequestOptions u(long r3) {
        return u0(VideoDecoder.f25234d, Long.valueOf(r3));
    }

    public BaseRequestOptions u0(Option r3, Object r4) {
        if (this.f25417v == true) goto L5;
        Preconditions.d(r3);
        Preconditions.d(r4);
        this.f25412q.f(r3, r4);
        return t0();
    L5:
        return i().u0(r3, r4);
    }

    public final DiskCacheStrategy v() {
        return this.f25398c;
    }

    public BaseRequestOptions v0(Key r3) {
        if (this.f25417v == true) goto L5;
        this.f25407l = (Key) Preconditions.d(r3);
        this.f25396a |= 1024;
        return t0();
    L5:
        return i().v0(r3);
    }

    public final int w() {
        return this.f25401f;
    }

    public BaseRequestOptions w0(float r3) {
        if (this.f25417v == false) goto L7;
        return i().w0(r3);
    L7:
        if (r3 < 0.0f) goto L13;
        if (r3 > 1.0f) goto L13;
        this.f25397b = r3;
        this.f25396a |= 2;
        return t0();
    L13:
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public final Drawable x() {
        return this.f25400e;
    }

    public BaseRequestOptions x0(boolean r3) {
        if (this.f25417v == true) goto L5;
        this.f25404i = !r3;
        this.f25396a |= 256;
        return t0();
    L5:
        return i().x0(true);
    }

    public final Drawable y() {
        return this.f25410o;
    }

    public BaseRequestOptions y0(Resources.Theme r3) {
        if (this.f25417v == true) goto L5;
        this.f25416u = r3;
        if (r3 == null) goto L10;
        this.f25396a |= 32768;
        return u0(ResourceDrawableDecoder.f25259b, r3);
    L10:
        this.f25396a &= -32769;
        return o0(ResourceDrawableDecoder.f25259b);
    L5:
        return i().y0(r3);
    }

    public final int z() {
        return this.f25411p;
    }

    public BaseRequestOptions z0(int r3) {
        return u0(HttpGlideUrlLoader.f25088b, Integer.valueOf(r3));
    }
}
