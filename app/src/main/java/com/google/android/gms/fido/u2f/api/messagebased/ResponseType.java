package com.google.android.gms.fido.u2f.api.messagebased;

import androidx.annotation.NonNull;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final enum ResponseType extends Enum<ResponseType> {

    @NonNull
    public static final ResponseType REGISTER = null;

    @NonNull
    public static final ResponseType SIGN = null;
    private static final /* synthetic */ ResponseType[] zza = null;
    private final String zzb;

    static {
        ResponseType r3 = new ResponseType("REGISTER", 0, "u2f_register_response");
        REGISTER = r3;
        ResponseType r4 = new ResponseType(ID3v24Frames.FRAME_ID_SIGNATURE, 1, "u2f_sign_response");
        SIGN = r4;
        zza = new ResponseType[]{r3, r4};
    }

    private ResponseType(String r3, int r4, String r5) {
        super(r3, r4);
        this.zzb = r5;
    }

    @NonNull
    public static ResponseType getResponseTypeForRequestType(@NonNull RequestType r3) throws RequestType.UnsupportedRequestTypeException {
        if (r3 == null) goto L14;
        int r4 = r3.ordinal();
        if (r4 == 0) goto L12;
        if (r4 != 1) goto L10;
        return SIGN;
    L10:
        throw new RequestType.UnsupportedRequestTypeException(r3.toString());
    L12:
        return REGISTER;
    L14:
        throw new RequestType.UnsupportedRequestTypeException(null);
    }

    @NonNull
    public static ResponseType valueOf(@NonNull String r3) {
        return (ResponseType) Enum.valueOf(ResponseType.class, r3);
    }

    @NonNull
    public static ResponseType[] values() {
        return (ResponseType[]) zza.clone();
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.zzb;
    }
}
