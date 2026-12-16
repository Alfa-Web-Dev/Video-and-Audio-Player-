package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LaunchOptionsCreator")
@SafeParcelable.Reserved({1})
public class LaunchOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LaunchOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getRelaunchIfRunning", id = 2)
    private boolean zza;

    @SafeParcelable.Field(getter = "getLanguage", id = 3)
    private String zzb;

    @SafeParcelable.Field(getter = "getAndroidReceiverCompatible", id = 4)
    private boolean zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getCredentialsData", id = 5)
    private CredentialsData zzd;

    public static final class Builder {
        private final LaunchOptions zza;

        public Builder() {
            this.zza = new LaunchOptions();
        }

        @NonNull
        public LaunchOptions build() {
            return this.zza;
        }

        @NonNull
        public Builder setAndroidReceiverCompatible(boolean r3) {
            this.zza.zzb(r3);
            return this;
        }

        @NonNull
        public Builder setCredentialsData(@NonNull CredentialsData r3) {
            LaunchOptions.zza(this.zza, r3);
            return this;
        }

        @NonNull
        public Builder setLocale(@NonNull Locale r3) {
            this.zza.setLanguage(CastUtils.zzb(r3));
            return this;
        }

        @NonNull
        public Builder setRelaunchIfRunning(boolean r3) {
            this.zza.setRelaunchIfRunning(r3);
            return this;
        }

        public Builder(@NonNull LaunchOptions r5) {
            this.zza = new LaunchOptions(r5.getRelaunchIfRunning(), r5.getLanguage(), r5.getAndroidReceiverCompatible(), r5.getCredentialsData());
        }
    }

    static {
        CREATOR = new zzbw();
    }

    public LaunchOptions() {
        this(false, CastUtils.zzb(Locale.getDefault()), false, null);
    }

    static /* synthetic */ void zza(LaunchOptions r3, CredentialsData r4) {
        r3.zzd = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LaunchOptions) == true) goto L8;
        return false;
    L8:
        LaunchOptions r6 = (LaunchOptions) r5;
        if (this.zza == r6.zza) goto L11;
    L17:
        return false;
    L11:
        if (CastUtils.zze(this.zzb, r6.zzb) == false) goto L17;
        if (this.zzc != r6.zzc) goto L17;
        if (CastUtils.zze(this.zzd, r6.zzd) == false) goto L17;
        return true;
    }

    public boolean getAndroidReceiverCompatible() {
        return this.zzc;
    }

    @Nullable
    public CredentialsData getCredentialsData() {
        return this.zzd;
    }

    @NonNull
    public String getLanguage() {
        return this.zzb;
    }

    public boolean getRelaunchIfRunning() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zza), this.zzb, Boolean.valueOf(this.zzc), this.zzd});
    }

    public void setLanguage(@NonNull String r3) {
        this.zzb = r3;
    }

    public void setRelaunchIfRunning(boolean r3) {
        this.zza = r3;
    }

    @NonNull
    public String toString() {
        return String.format("LaunchOptions(relaunchIfRunning=%b, language=%s, androidReceiverCompatible: %b)", new Object[]{Boolean.valueOf(this.zza), this.zzb, Boolean.valueOf(this.zzc)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeBoolean(r5, 2, getRelaunchIfRunning());
        SafeParcelWriter.writeString(r5, 3, getLanguage(), false);
        SafeParcelWriter.writeBoolean(r5, 4, getAndroidReceiverCompatible());
        SafeParcelWriter.writeParcelable(r5, 5, getCredentialsData(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    public final void zzb(boolean r3) {
        this.zzc = r3;
    }

    @SafeParcelable.Constructor
    LaunchOptions(@SafeParcelable.Param(id = 2) boolean r3, @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) boolean r5, @Nullable @SafeParcelable.Param(id = 5) CredentialsData r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }
}
