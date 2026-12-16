package org.chromium.base;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class IDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<IDeviceInfo> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f97623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f97624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f97625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f97626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f97627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f97628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f97629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f97630h;

    static {
        CREATOR = new zzk();
    }

    public IDeviceInfo() {
        this.f97624b = false;
        this.f97625c = false;
        this.f97626d = false;
        this.f97627e = false;
        this.f97628f = 0;
        this.f97629g = false;
        this.f97630h = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = r3.dataPosition();
        r3.writeInt(0);
        r3.writeString(this.f97623a);
        r3.writeInt(this.f97624b ? 1 : 0);
        r3.writeInt(this.f97625c ? 1 : 0);
        r3.writeInt(this.f97626d ? 1 : 0);
        r3.writeInt(this.f97627e ? 1 : 0);
        r3.writeInt(this.f97628f);
        r3.writeInt(this.f97629g ? 1 : 0);
        r3.writeInt(this.f97630h ? 1 : 0);
        int r6 = r3.dataPosition();
        r3.setDataPosition(r5);
        r3.writeInt(r6 - r5);
        r3.setDataPosition(r6);
    }
}
