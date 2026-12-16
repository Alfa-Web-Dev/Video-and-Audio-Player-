package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ConnectionResultCreator")
public final class ConnectionResult extends AbstractSafeParcelable {
    public static final int API_DISABLED = 23;
    public static final int API_DISABLED_FOR_CONNECTION = 24;
    public static final int API_UNAVAILABLE = 16;
    public static final int CANCELED = 13;

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = null;
    public static final int DEVELOPER_ERROR = 10;

    @Deprecated
    public static final int DRIVE_EXTERNAL_STORAGE_REQUIRED = 1500;
    public static final int INTERNAL_ERROR = 8;
    public static final int INTERRUPTED = 15;
    public static final int INVALID_ACCOUNT = 5;
    public static final int LICENSE_CHECK_FAILED = 11;
    public static final int NETWORK_ERROR = 7;
    public static final int RESOLUTION_ACTIVITY_NOT_FOUND = 22;
    public static final int RESOLUTION_REQUIRED = 6;
    public static final int RESTRICTED_PROFILE = 20;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final ConnectionResult RESULT_SUCCESS = null;
    public static final int SERVICE_DISABLED = 3;
    public static final int SERVICE_INVALID = 9;
    public static final int SERVICE_MISSING = 1;
    public static final int SERVICE_MISSING_PERMISSION = 19;
    public static final int SERVICE_UPDATING = 18;
    public static final int SERVICE_VERSION_UPDATE_REQUIRED = 2;
    public static final int SIGN_IN_FAILED = 17;
    public static final int SIGN_IN_REQUIRED = 4;
    public static final int SUCCESS = 0;
    public static final int TIMEOUT = 14;

    @KeepForSdk
    public static final int UNKNOWN = -1;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getErrorCode", id = 2)
    private final int zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getResolution", id = 3)
    private final PendingIntent zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorMessage", id = 4)
    private final String zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getClientMethodKey", id = 5)
    private final Integer zze;

    static {
        RESULT_SUCCESS = new ConnectionResult(0);
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    ConnectionResult(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @Nullable @SafeParcelable.Param(id = 3) PendingIntent r5, @Nullable @SafeParcelable.Param(id = 4) String r6, @Nullable @SafeParcelable.Param(id = 5) Integer r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    @NonNull
    static String zza(int r3) {
        if (r3 != 99) goto L5;
        return "UNFINISHED";
    L5:
        if (r3 == 1500) goto L62;
        switch(r3) {
            case -1: goto L60;
            case 0: goto L58;
            case 1: goto L56;
            case 2: goto L54;
            case 3: goto L52;
            case 4: goto L50;
            case 5: goto L48;
            case 6: goto L46;
            case 7: goto L44;
            case 8: goto L42;
            case 9: goto L40;
            case 10: goto L38;
            case 11: goto L36;
            default: goto L7;
        };
    L7:
        switch(r3) {
            case 13: goto L34;
            case 14: goto L32;
            case 15: goto L30;
            case 16: goto L28;
            case 17: goto L26;
            case 18: goto L24;
            case 19: goto L22;
            case 20: goto L20;
            case 21: goto L18;
            case 22: goto L16;
            case 23: goto L14;
            case 24: goto L12;
            case 25: goto L10;
            default: goto L8;
        };
    L8:
        StringBuilder r4 = new StringBuilder(String.valueOf(r3).length() + 20);
        r4.append("UNKNOWN_ERROR_CODE(");
        r4.append(r3);
        r4.append(")");
        return r4.toString();
    L10:
        return "API_INSTALL_REQUIRED";
    L12:
        return "API_DISABLED_FOR_CONNECTION";
    L14:
        return "API_DISABLED";
    L16:
        return "RESOLUTION_ACTIVITY_NOT_FOUND";
    L18:
        return "API_VERSION_UPDATE_REQUIRED";
    L20:
        return "RESTRICTED_PROFILE";
    L22:
        return "SERVICE_MISSING_PERMISSION";
    L24:
        return "SERVICE_UPDATING";
    L26:
        return "SIGN_IN_FAILED";
    L28:
        return "API_UNAVAILABLE";
    L30:
        return "INTERRUPTED";
    L32:
        return "TIMEOUT";
    L34:
        return "CANCELED";
    L36:
        return "LICENSE_CHECK_FAILED";
    L38:
        return "DEVELOPER_ERROR";
    L40:
        return "SERVICE_INVALID";
    L42:
        return "INTERNAL_ERROR";
    L44:
        return "NETWORK_ERROR";
    L46:
        return "RESOLUTION_REQUIRED";
    L48:
        return "INVALID_ACCOUNT";
    L50:
        return "SIGN_IN_REQUIRED";
    L52:
        return "SERVICE_DISABLED";
    L54:
        return "SERVICE_VERSION_UPDATE_REQUIRED";
    L56:
        return "SERVICE_MISSING";
    L58:
        return "SUCCESS";
    L60:
        return "UNKNOWN";
    L62:
        return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConnectionResult) == true) goto L8;
        return false;
    L8:
        ConnectionResult r6 = (ConnectionResult) r5;
        if (this.zzb == r6.zzb) goto L11;
    L17:
        return false;
    L11:
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L17;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L17;
        if (Objects.equal(this.zze, r6.zze) == false) goto L17;
        return true;
    }

    @Nullable
    @KeepForSdk
    public Integer getClientMethodKey() {
        return this.zze;
    }

    public int getErrorCode() {
        return this.zzb;
    }

    @Nullable
    public String getErrorMessage() {
        return this.zzd;
    }

    @Nullable
    public PendingIntent getResolution() {
        return this.zzc;
    }

    public boolean hasResolution() {
        if (this.zzb != 0) goto L5;
        return false;
    L5:
        if (this.zzc == null) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze});
    }

    public boolean isSuccess() {
        if (this.zzb != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void startResolutionForResult(@NonNull Activity r9, int r10) throws IntentSender.SendIntentException {
        if (hasResolution() == true) goto L5;
        return;
    L5:
        PendingIntent r3 = this.zzc;
        Preconditions.checkNotNull(r3);
        r9.startIntentSenderForResult(r3.getIntentSender(), r10, null, 0, 0, 0);
    }

    @NonNull
    public String toString() {
        Objects.ToStringHelper r3 = Objects.toStringHelper(this);
        r3.add("statusCode", zza(this.zzb));
        r3.add("resolution", this.zzc);
        r3.add(PglCryptUtils.KEY_MESSAGE, this.zzd);
        r3.add("clientMethodKey", this.zze);
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeInt(r5, 2, getErrorCode());
        SafeParcelWriter.writeParcelable(r5, 3, getResolution(), r6, false);
        SafeParcelWriter.writeString(r5, 4, getErrorMessage(), false);
        SafeParcelWriter.writeIntegerObject(r5, 5, getClientMethodKey(), false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }

    public ConnectionResult(int r3) {
        this(r3, null, null);
    }

    public ConnectionResult(int r3, @Nullable PendingIntent r4) {
        this(r3, r4, null);
    }

    public ConnectionResult(int r7, @Nullable PendingIntent r8, @Nullable String r9) {
        this(1, r7, r8, r9, null);
    }

    @KeepForSdk
    public ConnectionResult(int r7, @Nullable PendingIntent r8, @Nullable String r9, @Nullable Integer r10) {
        this(1, r7, r8, r9, r10);
    }
}
