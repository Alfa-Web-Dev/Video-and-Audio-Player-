package com.mbridge.msdk.foundation.download;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadProgress implements Parcelable {
    public static final Parcelable.Creator<DownloadProgress> CREATOR = null;
    private long current;
    private int currentDownloadRate;
    private long total;

    static {
        CREATOR = new AnonymousClass1();
    }

    public DownloadProgress(long r3, long r4, int r5) {
        this.current = r3;
        this.total = r4;
        this.currentDownloadRate = r5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCurrent() {
        return this.current;
    }

    public int getCurrentDownloadRate() {
        return this.currentDownloadRate;
    }

    public long getTotal() {
        return this.total;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.current);
        r3.writeLong(this.total);
        r3.writeInt(this.currentDownloadRate);
    }

    protected DownloadProgress(Parcel r3) {
        this.current = r3.readLong();
        this.total = r3.readLong();
        this.currentDownloadRate = r3.readInt();
    }
}
