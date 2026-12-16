package org.chromium.base;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IApkInfo implements Parcelable {
    public static final Parcelable.Creator<IApkInfo> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f97612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f97613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f97614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f97615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f97616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f97617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f97618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f97619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f97620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f97621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f97622k;

    static {
        CREATOR = new zzj();
    }

    public IApkInfo() {
        this.f97616e = false;
        this.f97617f = false;
        this.f97622k = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = r3.dataPosition();
        r3.writeInt(0);
        r3.writeString(this.f97612a);
        r3.writeString(this.f97613b);
        r3.writeString(this.f97614c);
        r3.writeString(this.f97615d);
        r3.writeInt(this.f97616e ? 1 : 0);
        r3.writeInt(this.f97617f ? 1 : 0);
        r3.writeString(this.f97618g);
        r3.writeString(this.f97619h);
        r3.writeString(this.f97620i);
        r3.writeString(this.f97621j);
        r3.writeInt(this.f97622k);
        int r6 = r3.dataPosition();
        r3.setDataPosition(r5);
        r3.writeInt(r6 - r5);
        r3.setDataPosition(r6);
    }
}
