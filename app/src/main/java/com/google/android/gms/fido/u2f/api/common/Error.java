package com.google.android.gms.fido.u2f.api.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class Error {

    @NonNull
    @VisibleForTesting
    public static final String JSON_ERROR_CODE = "errorCode";

    @NonNull
    @VisibleForTesting
    public static final String JSON_ERROR_MESSAGE = "errorMessage";
    private final ErrorCode zza;
    private final String zzb;

    public Error(@NonNull ErrorCode r3) {
        this.zza = r3;
        this.zzb = null;
    }

    @NonNull
    public ErrorCode getErrorCode() {
        return this.zza;
    }

    @NonNull
    public String getErrorMessage() {
        return this.zzb;
    }

    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();
        r3.put("errorCode", this.zza.getCode());     // Catch: JSONException -> L7
        String r4 = this.zzb;     // Catch: JSONException -> L7
        if (r4 == null) goto L9;
        r3.put("errorMessage", r4);     // Catch: JSONException -> L7
        return r3;
    L9:
        return r3;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        if (this.zzb != null) goto L7;
        return String.format(Locale.ENGLISH, "{errorCode: %d}", new Object[]{Integer.valueOf(this.zza.getCode())});
    L7:
        return String.format(Locale.ENGLISH, "{errorCode: %d, errorMessage: %s}", new Object[]{Integer.valueOf(this.zza.getCode()), this.zzb});
    }

    public Error(@NonNull ErrorCode r3, @NonNull String r4) {
        this.zza = r3;
        this.zzb = r4;
    }
}
