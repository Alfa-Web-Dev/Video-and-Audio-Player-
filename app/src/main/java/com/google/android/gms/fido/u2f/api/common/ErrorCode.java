package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final enum ErrorCode extends Enum<ErrorCode> implements Parcelable {

    @NonNull
    public static final ErrorCode BAD_REQUEST = null;

    @NonNull
    public static final ErrorCode CONFIGURATION_UNSUPPORTED = null;

    @NonNull
    public static final Parcelable.Creator<ErrorCode> CREATOR = null;

    @NonNull
    public static final ErrorCode DEVICE_INELIGIBLE = null;

    @NonNull
    public static final ErrorCode OK = null;

    @NonNull
    public static final ErrorCode OTHER_ERROR = null;

    @NonNull
    public static final ErrorCode TIMEOUT = null;
    private static final String zza = null;
    private static final /* synthetic */ ErrorCode[] zzb = null;
    private final int zzc;

    static {
        ErrorCode r3 = new ErrorCode("OK", 0, 0);
        OK = r3;
        ErrorCode r4 = new ErrorCode("OTHER_ERROR", 1, 1);
        OTHER_ERROR = r4;
        ErrorCode r5 = new ErrorCode("BAD_REQUEST", 2, 2);
        BAD_REQUEST = r5;
        ErrorCode r6 = new ErrorCode("CONFIGURATION_UNSUPPORTED", 3, 3);
        CONFIGURATION_UNSUPPORTED = r6;
        ErrorCode r7 = new ErrorCode("DEVICE_INELIGIBLE", 4, 4);
        DEVICE_INELIGIBLE = r7;
        ErrorCode r8 = new ErrorCode("TIMEOUT", 5, 5);
        TIMEOUT = r8;
        zzb = new ErrorCode[]{r3, r4, r5, r6, r7, r8};
        zza = ErrorCode.class.getSimpleName();
        CREATOR = new zzc();
    }

    private ErrorCode(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzc = r5;
    }

    @NonNull
    public static ErrorCode toErrorCode(int r5) {
        ErrorCode[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        ErrorCode r7 = r3[r6];
        if (r5 == r7.zzc) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return OTHER_ERROR;
    }

    @NonNull
    public static ErrorCode valueOf(@NonNull String r3) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r3);
    }

    @NonNull
    public static ErrorCode[] values() {
        return (ErrorCode[]) zzb.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeInt(this.zzc);
    }
}
