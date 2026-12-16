package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final enum ErrorCode extends Enum<ErrorCode> implements Parcelable {

    @NonNull
    public static final ErrorCode ABORT_ERR = null;

    @NonNull
    public static final ErrorCode ATTESTATION_NOT_PRIVATE_ERR = null;

    @NonNull
    public static final ErrorCode CONSTRAINT_ERR = null;

    @NonNull
    public static final Parcelable.Creator<ErrorCode> CREATOR = null;

    @NonNull
    public static final ErrorCode DATA_ERR = null;

    @NonNull
    public static final ErrorCode ENCODING_ERR = null;

    @NonNull
    public static final ErrorCode INVALID_STATE_ERR = null;

    @NonNull
    public static final ErrorCode NETWORK_ERR = null;

    @NonNull
    public static final ErrorCode NOT_ALLOWED_ERR = null;

    @NonNull
    public static final ErrorCode NOT_SUPPORTED_ERR = null;

    @NonNull
    public static final ErrorCode SECURITY_ERR = null;

    @NonNull
    public static final ErrorCode TIMEOUT_ERR = null;

    @NonNull
    public static final ErrorCode UNKNOWN_ERR = null;
    private static final /* synthetic */ ErrorCode[] zza = null;
    private final int zzb;

    public static class UnsupportedErrorCodeException extends Exception {
        public UnsupportedErrorCodeException(int r3) {
            super(String.format(Locale.US, "Error code %d is not supported", new Object[]{Integer.valueOf(r3)}));
        }
    }

    static {
        ErrorCode r3 = new ErrorCode("NOT_SUPPORTED_ERR", 0, 9);
        NOT_SUPPORTED_ERR = r3;
        ErrorCode r4 = new ErrorCode("INVALID_STATE_ERR", 1, 11);
        INVALID_STATE_ERR = r4;
        ErrorCode r5 = new ErrorCode("SECURITY_ERR", 2, 18);
        SECURITY_ERR = r5;
        ErrorCode r6 = new ErrorCode("NETWORK_ERR", 3, 19);
        NETWORK_ERR = r6;
        ErrorCode r7 = new ErrorCode("ABORT_ERR", 4, 20);
        ABORT_ERR = r7;
        ErrorCode r8 = new ErrorCode("TIMEOUT_ERR", 5, 23);
        TIMEOUT_ERR = r8;
        ErrorCode r9 = new ErrorCode("ENCODING_ERR", 6, 27);
        ENCODING_ERR = r9;
        ErrorCode r10 = new ErrorCode("UNKNOWN_ERR", 7, 28);
        UNKNOWN_ERR = r10;
        ErrorCode r11 = new ErrorCode("CONSTRAINT_ERR", 8, 29);
        CONSTRAINT_ERR = r11;
        ErrorCode r12 = new ErrorCode("DATA_ERR", 9, 30);
        DATA_ERR = r12;
        ErrorCode r13 = new ErrorCode("NOT_ALLOWED_ERR", 10, 35);
        NOT_ALLOWED_ERR = r13;
        ErrorCode r14 = new ErrorCode("ATTESTATION_NOT_PRIVATE_ERR", 11, 36);
        ATTESTATION_NOT_PRIVATE_ERR = r14;
        zza = new ErrorCode[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
        CREATOR = new zzw();
    }

    private ErrorCode(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static ErrorCode toErrorCode(int r5) throws UnsupportedErrorCodeException {
        ErrorCode[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        ErrorCode r7 = r3[r6];
        if (r5 == r7.zzb) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedErrorCodeException(r5);
    }

    @NonNull
    public static ErrorCode valueOf(@NonNull String r3) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r3);
    }

    @NonNull
    public static ErrorCode[] values() {
        return (ErrorCode[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeInt(this.zzb);
    }
}
