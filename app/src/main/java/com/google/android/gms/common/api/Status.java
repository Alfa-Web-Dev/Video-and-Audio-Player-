package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.core.app.e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StatusCreator")
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_API_NOT_CONNECTED = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_CANCELED = null;

    @NonNull
    @KeepForSdk
    public static final Status RESULT_DEAD_CLIENT = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_INTERNAL_ERROR = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_INTERRUPTED = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_SUCCESS = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_SUCCESS_CACHE = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_TIMEOUT = null;

    @SafeParcelable.Field(getter = "getStatusCode", id = 1)
    private final int zza;

    @Nullable
    @SafeParcelable.Field(getter = "getStatusMessage", id = 2)
    private final String zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 3)
    private final PendingIntent zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getConnectionResult", id = 4)
    private final ConnectionResult zzd;

    static {
        RESULT_SUCCESS_CACHE = new Status(-1);
        RESULT_SUCCESS = new Status(0);
        RESULT_INTERRUPTED = new Status(14);
        RESULT_INTERNAL_ERROR = new Status(8);
        RESULT_TIMEOUT = new Status(15);
        RESULT_CANCELED = new Status(16);
        RESULT_API_NOT_CONNECTED = new Status(17);
        RESULT_DEAD_CLIENT = new Status(18);
        CREATOR = new zze();
    }

    @SafeParcelable.Constructor
    Status(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) String r4, @Nullable @SafeParcelable.Param(id = 3) PendingIntent r5, @Nullable @SafeParcelable.Param(id = 4) ConnectionResult r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof Status) == true) goto L5;
        return false;
    L5:
        Status r5 = (Status) r4;
        if (this.zza == r5.zza) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L15;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L15;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L15;
        return true;
    }

    @Nullable
    public ConnectionResult getConnectionResult() {
        return this.zzd;
    }

    @Nullable
    public PendingIntent getResolution() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.zza;
    }

    @Nullable
    public String getStatusMessage() {
        return this.zzb;
    }

    public boolean hasResolution() {
        if (this.zzc == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd});
    }

    public boolean isCanceled() {
        if (this.zza != 16) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isInterrupted() {
        if (this.zza != 14) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isSuccess() {
        if (this.zza > 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void startResolutionForResult(@NonNull Activity r10, int r11) throws IntentSender.SendIntentException {
        if (hasResolution() == true) goto L6;
        return;
    L6:
        if (PlatformVersion.isAtLeastU() == false) goto L9;
        Bundle r3 = e.a(ActivityOptions.makeBasic(), 1).toBundle();
    L8:
        Bundle r8 = r3;
        PendingIntent r4 = this.zzc;
        Preconditions.checkNotNull(r4);
        r10.startIntentSenderForResult(r4.getIntentSender(), r11, null, 0, 0, 0, r8);
        return;
    L9:
        r3 = null;
        goto L8
    }

    @NonNull
    public String toString() {
        Objects.ToStringHelper r3 = Objects.toStringHelper(this);
        r3.add("statusCode", zza());
        r3.add("resolution", this.zzc);
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, getStatusCode());
        SafeParcelWriter.writeString(r5, 2, getStatusMessage(), false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzc, r6, false);
        SafeParcelWriter.writeParcelable(r5, 4, getConnectionResult(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @NonNull
    public final String zza() {
        String r3 = this.zzb;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return CommonStatusCodes.getStatusCodeString(this.zza);
    }

    public Status(int r3) {
        this(r3, null);
    }

    public Status(@NonNull ConnectionResult r3, @NonNull String r4) {
        this(r3, r4, 17);
    }

    public Status(int r3, @Nullable String r4) {
        this(r3, r4, null);
    }

    @KeepForSdk
    @Deprecated
    public Status(@NonNull ConnectionResult r3, @NonNull String r4, int r5) {
        this(r5, r4, r3.getResolution(), r3);
    }

    public Status(int r3, @Nullable String r4, @Nullable PendingIntent r5) {
        this(r3, r4, r5, null);
    }

    public void startResolutionForResult(@NonNull ActivityResultLauncher<IntentSenderRequest> r3) {
        if (hasResolution() == true) goto L5;
        return;
    L5:
        PendingIntent r4 = this.zzc;
        Preconditions.checkNotNull(r4);
        r3.launch(new IntentSenderRequest.Builder(r4.getIntentSender()).build());
    }
}
