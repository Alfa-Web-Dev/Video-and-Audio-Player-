package org.chromium.base;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IAndroidInfo implements Parcelable {
    public static final Parcelable.Creator<IAndroidInfo> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f97595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f97596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f97597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f97598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f97599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f97600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f97601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f97602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f97603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f97604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f97605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f97606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f97607m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f97608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f97609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f97610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f97611q;

    static {
        CREATOR = new zzi();
    }

    public IAndroidInfo() {
        this.f97604j = false;
        this.f97607m = 0;
        this.f97608n = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = r3.dataPosition();
        r3.writeInt(0);
        r3.writeString(this.f97595a);
        r3.writeString(this.f97596b);
        r3.writeString(this.f97597c);
        r3.writeString(this.f97598d);
        r3.writeString(this.f97599e);
        r3.writeString(this.f97600f);
        r3.writeString(this.f97601g);
        r3.writeString(this.f97602h);
        r3.writeString(this.f97603i);
        r3.writeInt(this.f97604j ? 1 : 0);
        r3.writeString(this.f97605k);
        r3.writeString(this.f97606l);
        r3.writeInt(this.f97607m);
        r3.writeInt(this.f97608n);
        r3.writeString(this.f97609o);
        r3.writeString(this.f97610p);
        r3.writeString(this.f97611q);
        int r6 = r3.dataPosition();
        r3.setDataPosition(r5);
        r3.writeInt(r6 - r5);
        r3.setDataPosition(r6);
    }
}
