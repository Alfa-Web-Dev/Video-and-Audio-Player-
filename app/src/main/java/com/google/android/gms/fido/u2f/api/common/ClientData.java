package com.google.android.gms.fido.u2f.api.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ClientData {

    @NonNull
    public static final String KEY_CHALLENGE = "challenge";

    @NonNull
    public static final String KEY_CID_PUBKEY = "cid_pubkey";

    @NonNull
    public static final String KEY_ORIGIN = "origin";

    @NonNull
    public static final String KEY_TYPE = "typ";

    @NonNull
    public static final String TYPE_FINISH_ENROLLMENT = "navigator.id.finishEnrollment";

    @NonNull
    public static final String TYPE_GET_ASSERTION = "navigator.id.getAssertion";
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final ChannelIdValue zzd;

    public static class Builder implements Cloneable {
        private String zza;
        private String zzb;
        private String zzc;
        private ChannelIdValue zzd;

        Builder(String r3, String r4, String r5, ChannelIdValue r6) {
            this.zza = r3;
            this.zzb = r4;
            this.zzc = r5;
            this.zzd = r6;
        }

        @NonNull
        public static Builder newInstance() {
            return new Builder();
        }

        @NonNull
        public ClientData build() {
            return new ClientData(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder clone() {
            return new Builder(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setChallenge(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setChannelId(@NonNull ChannelIdValue r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setOrigin(@NonNull String r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setType(@NonNull String r3) {
            this.zza = r3;
            return this;
        }

        Builder() {
            this.zzd = ChannelIdValue.ABSENT;
        }

        @NonNull
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m227clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    ClientData(String r3, String r4, String r5, ChannelIdValue r6) {
        this.zza = (String) Preconditions.checkNotNull(r3);
        this.zzb = (String) Preconditions.checkNotNull(r4);
        this.zzc = (String) Preconditions.checkNotNull(r5);
        this.zzd = (ChannelIdValue) Preconditions.checkNotNull(r6);
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientData) == true) goto L8;
        return false;
    L8:
        ClientData r6 = (ClientData) r5;
        if (this.zza.equals(r6.zza) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.zzb.equals(r6.zzb) == false) goto L17;
        if (this.zzc.equals(r6.zzc) == false) goto L17;
        if (this.zzd.equals(r6.zzd) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r3 = this.zza.hashCode() + 31;
        int r4 = r3 * 31;
        int r5 = r4 + this.zzb.hashCode();
        int r6 = r5 * 31;
        int r7 = r6 + this.zzc.hashCode();
        int r8 = r7 * 31;
        return r8 + this.zzd.hashCode();
    }

    @NonNull
    public String toJsonString() {
        JSONObject r3 = new JSONObject();
        r3.put(KEY_TYPE, this.zza);     // Catch: JSONException -> L10
        r3.put(KEY_CHALLENGE, this.zzb);     // Catch: JSONException -> L10
        r3.put("origin", this.zzc);     // Catch: JSONException -> L10
        ChannelIdValue.ChannelIdValueType r4 = ChannelIdValue.ChannelIdValueType.ABSENT;     // Catch: JSONException -> L10
        int r5 = this.zzd.getType().ordinal();     // Catch: JSONException -> L10
        if (r5 != 1) goto L7;
        r3.put(KEY_CID_PUBKEY, this.zzd.getStringValue());     // Catch: JSONException -> L10
    L14:
        return r3.toString();
    L7:
        if (r5 != 2) goto L14;
        r3.put(KEY_CID_PUBKEY, this.zzd.getObjectValue());     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
