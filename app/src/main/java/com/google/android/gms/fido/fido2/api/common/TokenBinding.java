package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "TokenBindingCreator")
@SafeParcelable.Reserved({1})
public class TokenBinding extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenBinding> CREATOR = null;

    @NonNull
    public static final TokenBinding NOT_SUPPORTED = null;

    @NonNull
    public static final TokenBinding SUPPORTED = null;

    @NonNull
    @SafeParcelable.Field(getter = "getTokenBindingStatusAsString", id = 2, type = "java.lang.String")
    private final TokenBindingStatus zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTokenBindingId", id = 3)
    private final String zzb;

    public static final enum TokenBindingStatus extends Enum<TokenBindingStatus> implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<TokenBindingStatus> CREATOR = null;

        @NonNull
        public static final TokenBindingStatus NOT_SUPPORTED = null;

        @NonNull
        public static final TokenBindingStatus PRESENT = null;

        @NonNull
        public static final TokenBindingStatus SUPPORTED = null;
        private static final /* synthetic */ TokenBindingStatus[] zza = null;

        @NonNull
        private final String zzb;

        static {
            TokenBindingStatus r3 = new TokenBindingStatus("PRESENT", 0, "present");
            PRESENT = r3;
            TokenBindingStatus r4 = new TokenBindingStatus("SUPPORTED", 1, "supported");
            SUPPORTED = r4;
            TokenBindingStatus r5 = new TokenBindingStatus(MediaError.ERROR_REASON_NOT_SUPPORTED, 2, "not-supported");
            NOT_SUPPORTED = r5;
            zza = new TokenBindingStatus[]{r3, r4, r5};
            CREATOR = new zzat();
        }

        private TokenBindingStatus(@NonNull String r3, int r4, String r5) {
            super(r3, r4);
            this.zzb = r5;
        }

        @NonNull
        public static TokenBindingStatus fromString(@NonNull String r5) throws UnsupportedTokenBindingStatusException {
            TokenBindingStatus[] r3 = values();
            int r4 = r3.length;
            int r6 = 0;
        L3:
            if (r6 >= r4) goto L9;
            TokenBindingStatus r7 = r3[r6];
            if (r5.equals(r7.zzb) == true) goto L6;
            r6 = r6 + 1;
            goto L3
        L6:
            return r7;
        L9:
            throw new UnsupportedTokenBindingStatusException(r5);
        }

        @NonNull
        public static TokenBindingStatus valueOf(@NonNull String r3) {
            return (TokenBindingStatus) Enum.valueOf(TokenBindingStatus.class, r3);
        }

        @NonNull
        public static TokenBindingStatus[] values() {
            return (TokenBindingStatus[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.zzb;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r3, int r4) {
            r3.writeString(this.zzb);
        }
    }

    public static class UnsupportedTokenBindingStatusException extends Exception {
        public UnsupportedTokenBindingStatusException(@NonNull String r3) {
            super(String.format("TokenBindingStatus %s not supported", new Object[]{r3}));
        }
    }

    static {
        CREATOR = new zzau();
        SUPPORTED = new TokenBinding(TokenBindingStatus.SUPPORTED.toString(), null);
        NOT_SUPPORTED = new TokenBinding(TokenBindingStatus.NOT_SUPPORTED.toString(), null);
    }

    public TokenBinding(@NonNull String r3) {
        this(TokenBindingStatus.PRESENT.toString(), (String) Preconditions.checkNotNull(r3));
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof TokenBinding) == true) goto L5;
        return false;
    L5:
        TokenBinding r5 = (TokenBinding) r4;
        if (com.google.android.gms.internal.fido.zzal.zza(this.zza, r5.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (com.google.android.gms.internal.fido.zzal.zza(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    @Nullable
    public String getTokenBindingId() {
        return this.zzb;
    }

    @NonNull
    public String getTokenBindingStatusAsString() {
        return this.zza.toString();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    @NonNull
    public JSONObject toJsonObject() throws JSONException {
        return new JSONObject().put("status", this.zza).put("id", this.zzb);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getTokenBindingStatusAsString(), false);
        SafeParcelWriter.writeString(r4, 3, getTokenBindingId(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @SafeParcelable.Constructor
    TokenBinding(@NonNull @SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4) {
        Preconditions.checkNotNull(r3);
        this.zza = TokenBindingStatus.fromString(r3);     // Catch: UnsupportedTokenBindingStatusException -> L6
        this.zzb = r4;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
