package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class BatchReportMessage implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53947c;

    class a implements Parcelable.Creator<BatchReportMessage> {
        a() {
        }

        public BatchReportMessage a(Parcel r3) {
            return new BatchReportMessage(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BatchReportMessage createFromParcel(Parcel r3) {
            return a(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BatchReportMessage[] newArray(int r3) {
            return a(r3);
        }

        public BatchReportMessage[] a(int r3) {
            return new BatchReportMessage[r3];
        }
    }

    static {
        CREATOR = new a();
    }

    public BatchReportMessage(String r3, String r4, long r5) {
        this.f53947c = r3;
        this.f53945a = r4;
        this.f53946b = r5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getReportMessage() {
        return this.f53945a;
    }

    public long getTimestamp() {
        return this.f53946b;
    }

    public String getUuid() {
        return this.f53947c;
    }

    public void setReportMessage(String r3) {
        this.f53945a = r3;
    }

    public void setTimestamp(long r3) {
        this.f53946b = r3;
    }

    public void setUuid(String r3) {
        this.f53947c = r3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.f53947c);
        r3.writeString(this.f53945a);
        r3.writeLong(this.f53946b);
    }

    protected BatchReportMessage(Parcel r3) {
        this.f53947c = r3.readString();
        this.f53945a = r3.readString();
        this.f53946b = r3.readLong();
    }
}
