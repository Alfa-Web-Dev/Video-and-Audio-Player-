package com.rocks.music.statussaver;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class WhatsAppVideoModel implements Parcelable {
    public static final Parcelable.Creator<WhatsAppVideoModel> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f68627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f68628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f68631f;

    static {
        CREATOR = new AnonymousClass1();
    }

    protected WhatsAppVideoModel(Parcel r4) {
        boolean r3 = false;
        this.f68626a = false;
        this.f68629d = false;
        this.f68630e = false;
        if (r4.readByte() == 0) goto L5;
        boolean r5 = true;
    L6:
        this.f68626a = r5;
        this.f68627b = r4.readString();
        this.f68628c = r4.readString();
        if (r4.readByte() == 0) goto L9;
        boolean r6 = true;
    L10:
        this.f68629d = r6;
        if (r4.readByte() == 0) goto L13;
        r3 = true;
    L13:
        this.f68630e = r3;
        this.f68631f = Long.valueOf(r4.readLong());
        return;
    L9:
        r6 = false;
        goto L10
    L5:
        r5 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeByte(this.f68626a ? 1 : 0);
        r3.writeString(this.f68627b);
        r3.writeString(this.f68628c);
        r3.writeByte(this.f68629d ? 1 : 0);
        r3.writeByte(this.f68630e ? 1 : 0);
        r3.writeLong(this.f68631f.longValue());
    }
}
