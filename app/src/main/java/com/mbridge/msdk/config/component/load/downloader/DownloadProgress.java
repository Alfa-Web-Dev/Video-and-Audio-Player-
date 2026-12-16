package com.mbridge.msdk.config.component.load.downloader;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadProgress implements Parcelable {
    public static final Parcelable.Creator<DownloadProgress> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f52085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52087c;

    class a implements Parcelable.Creator<DownloadProgress> {
        a() {
        }

        public DownloadProgress a(Parcel r3) {
            return new DownloadProgress(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DownloadProgress createFromParcel(Parcel r3) {
            return a(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DownloadProgress[] newArray(int r3) {
            return a(r3);
        }

        public DownloadProgress[] a(int r3) {
            return new DownloadProgress[r3];
        }
    }

    static {
        CREATOR = new a();
    }

    public DownloadProgress(long r3, long r4, int r5) {
        this.f52085a = r3;
        this.f52087c = r4;
        this.f52086b = r5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCurrent() {
        return this.f52085a;
    }

    public int getCurrentDownloadRate() {
        return this.f52086b;
    }

    public long getTotal() {
        return this.f52087c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.f52085a);
        r3.writeLong(this.f52087c);
        r3.writeInt(this.f52086b);
    }

    protected DownloadProgress(Parcel r3) {
        this.f52085a = r3.readLong();
        this.f52087c = r3.readLong();
        this.f52086b = r3.readInt();
    }
}
