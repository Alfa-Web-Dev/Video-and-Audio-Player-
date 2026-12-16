package com.google.android.play.core.hsdp.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ReportRequest implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ReportRequest> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f34347e;

    static {
        CREATOR = new zzo();
    }

    /* synthetic */ ReportRequest(Parcel r3, zzp r4) {
        String r5 = r3.readString();
        Objects.requireNonNull(r5);
        this.f34343a = r5;
        this.f34344b = r3.readInt();
        this.f34345c = r3.readInt();
        String r6 = r3.readString();
        Objects.requireNonNull(r6);
        this.f34346d = r6;
        this.f34347e = r3.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.f34343a);
        r3.writeInt(this.f34344b);
        r3.writeInt(this.f34345c);
        r3.writeString(this.f34346d);
        r3.writeLong(this.f34347e);
    }

    public ReportRequest(String r3, int r4, int r5, String r6, long r7) {
        Objects.requireNonNull(r3, "targetPackage cannot be null");
        this.f34343a = r3;
        this.f34344b = r4;
        this.f34345c = r5;
        Objects.requireNonNull(r6, "sdkVersion cannot be null");
        this.f34346d = r6;
        this.f34347e = r7;
    }
}
