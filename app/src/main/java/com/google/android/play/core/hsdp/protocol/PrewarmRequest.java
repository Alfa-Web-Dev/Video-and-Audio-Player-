package com.google.android.play.core.hsdp.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PrewarmRequest implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<PrewarmRequest> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IBinder f34341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bundle f34342d;

    static {
        CREATOR = new zzm();
    }

    /* synthetic */ PrewarmRequest(Parcel r3, zzn r4) {
        String r5 = r3.readString();
        Objects.requireNonNull(r5);
        this.f34339a = r5;
        String r6 = r3.readString();
        Objects.requireNonNull(r6);
        this.f34340b = r6;
        if (r3.readByte() == 0) goto L5;
        this.f34341c = r3.readStrongBinder();
    L6:
        Bundle r7 = r3.readBundle(PrewarmRequest.class.getClassLoader());
        if (r7 != null) goto L9;
        r7 = Bundle.EMPTY;
    L9:
        this.f34342d = r7;
        return;
    L5:
        this.f34341c = null;
        goto L6
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.f34339a);
        r3.writeString(this.f34340b);
        IBinder r5 = this.f34341c;
        if (r5 == null) goto L5;
        r3.writeByte((byte) 1);
        r3.writeStrongBinder(r5);
    L6:
        r3.writeBundle(this.f34342d);
        return;
    L5:
        r3.writeByte((byte) 0);
        goto L6
    }

    public PrewarmRequest(String r3, String r4, IBinder r5, Bundle r6) {
        Objects.requireNonNull(r3, "targetPackage cannot be null");
        this.f34339a = r3;
        Objects.requireNonNull(r4, "url cannot be null");
        this.f34340b = r4;
        this.f34341c = r5;
        if (r6 == null) goto L5;
        Bundle r7 = new Bundle(r6);
    L6:
        this.f34342d = r7;
        return;
    L5:
        r7 = Bundle.EMPTY;
        goto L6
    }
}
