package com.google.android.gms.fido.u2f.api.messagebased;

import androidx.annotation.NonNull;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final enum RequestType extends Enum<RequestType> {

    @NonNull
    public static final RequestType REGISTER = null;

    @NonNull
    public static final RequestType SIGN = null;
    private static final /* synthetic */ RequestType[] zza = null;
    private final String zzb;

    public static class UnsupportedRequestTypeException extends Exception {
        public UnsupportedRequestTypeException(@NonNull String r3) {
            super("Unsupported request type ".concat(String.valueOf(r3)));
        }
    }

    static {
        RequestType r3 = new RequestType("REGISTER", 0, "u2f_register_request");
        REGISTER = r3;
        RequestType r4 = new RequestType(ID3v24Frames.FRAME_ID_SIGNATURE, 1, "u2f_sign_request");
        SIGN = r4;
        zza = new RequestType[]{r3, r4};
    }

    private RequestType(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static RequestType fromString(@NonNull String r5) throws UnsupportedRequestTypeException {
        RequestType[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        RequestType r7 = r3[r6];
        if (r5.equals(r7.zzb) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new UnsupportedRequestTypeException(r5);
    }

    @NonNull
    public static RequestType valueOf(@NonNull String r3) {
        return (RequestType) Enum.valueOf(RequestType.class, r3);
    }

    @NonNull
    public static RequestType[] values() {
        return (RequestType[]) zza.clone();
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }
}
