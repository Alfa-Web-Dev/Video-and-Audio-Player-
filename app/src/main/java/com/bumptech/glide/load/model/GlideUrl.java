package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GlideUrl implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Headers f25011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f25012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f25015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f25016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25017h;

    public GlideUrl(URL r3) {
        this(r3, Headers.f25019b);
    }

    private byte[] d() {
        if (this.f25016g != null) goto L6;
        this.f25016g = c().getBytes(Key.f24562a);
    L6:
        return this.f25016g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f25014e) == false) goto L9;
        String r3 = this.f25013d;
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = ((URL) Preconditions.d(this.f25012c)).toString();
    L7:
        this.f25014e = Uri.encode(r3, "@#&=*+-_.,:!?()/~'%;$");
    L9:
        return this.f25014e;
    }

    private URL g() {
        if (this.f25015f != null) goto L6;
        this.f25015f = new URL(f());
    L6:
        return this.f25015f;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(d());
    }

    public String c() {
        String r3 = this.f25013d;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return ((URL) Preconditions.d(this.f25012c)).toString();
    }

    public Map e() {
        return this.f25011b.a();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof GlideUrl) == false) goto L10;
        GlideUrl r5 = (GlideUrl) r4;
        if (c().equals(r5.c()) == false) goto L10;
        if (this.f25011b.equals(r5.f25011b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public URL h() {
        return g();
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f25017h != 0) goto L6;
        int r3 = c().hashCode();
        this.f25017h = r3;
        this.f25017h = (r3 * 31) + this.f25011b.hashCode();
    L6:
        return this.f25017h;
    }

    public String toString() {
        return c();
    }

    public GlideUrl(String r3) {
        this(r3, Headers.f25019b);
    }

    public GlideUrl(URL r3, Headers r4) {
        this.f25012c = (URL) Preconditions.d(r3);
        this.f25013d = null;
        this.f25011b = (Headers) Preconditions.d(r4);
    }

    public GlideUrl(String r3, Headers r4) {
        this.f25012c = null;
        this.f25013d = Preconditions.b(r3);
        this.f25011b = (Headers) Preconditions.d(r4);
    }
}
