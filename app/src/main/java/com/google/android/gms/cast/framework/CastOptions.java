package com.google.android.gms.cast.framework;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.LaunchOptions;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.cast.zzeq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CastOptionsCreator")
@SafeParcelable.Reserved({1})
public class CastOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CastOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getReceiverApplicationId", id = 2)
    private String zza;

    @SafeParcelable.Field(getter = "getSupportedNamespaces", id = 3)
    private final List zzb;

    @SafeParcelable.Field(getter = "getStopReceiverApplicationWhenEndingSession", id = 4)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getLaunchOptions", id = 5)
    private LaunchOptions zzd;

    @SafeParcelable.Field(getter = "getResumeSavedSession", id = 6)
    private final boolean zze;

    @Nullable
    @SafeParcelable.Field(getter = "getCastMediaOptions", id = 7)
    private final CastMediaOptions zzf;

    @SafeParcelable.Field(getter = "getEnableReconnectionService", id = 8)
    private final boolean zzg;

    @SafeParcelable.Field(getter = "getVolumeDeltaBeforeIceCreamSandwich", id = 9)
    private final double zzh;

    @SafeParcelable.Field(getter = "getEnableIpv6Support", id = 10)
    private final boolean zzi;

    @SafeParcelable.Field(getter = "getOutputSwitcherEnabled", id = 11)
    private final boolean zzj;

    @SafeParcelable.Field(getter = "isRemoteToLocalEnabled", id = 12)
    private final boolean zzk;

    @SafeParcelable.Field(getter = "getRouteDiscoveryReceiverApplicationIds", id = 13)
    private final List zzl;

    @SafeParcelable.Field(getter = "isSessionTransferEnabled", id = 14)
    private final boolean zzm;

    @SafeParcelable.Field(getter = "getPersistCastButtonEnabled", id = 15)
    private final int zzn;

    @SafeParcelable.Field(getter = "isResumeSessionAfterTransferEnabled", id = 16)
    private final boolean zzo;

    public static final class Builder {
        private String zza;
        private List zzb;
        private boolean zzc;
        private LaunchOptions zzd;
        private boolean zze;

        @Nullable
        private zzeq zzf;
        private boolean zzg;
        private double zzh;
        private boolean zzi;
        private final List zzj;

        public Builder() {
            this.zzb = new ArrayList();
            this.zzd = new LaunchOptions();
            this.zze = true;
            this.zzf = null;
            this.zzg = true;
            this.zzh = 0.05000000074505806d;
            this.zzi = false;
            this.zzj = new ArrayList();
        }

        @NonNull
        public CastOptions build() {
            zzeq r3 = this.zzf;
            if (r3 == null) goto L5;
            Object r4 = r3.zza();
        L6:
            CastMediaOptions r8 = (CastMediaOptions) r4;
            return new CastOptions(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r8, this.zzg, this.zzh, false, false, this.zzi, this.zzj, true, 0, false);
        L5:
            r4 = new CastMediaOptions.Builder().build();
            goto L6
        }

        @NonNull
        public Builder setCastMediaOptions(@NonNull CastMediaOptions r3) {
            this.zzf = zzeq.zzb(r3);
            return this;
        }

        @NonNull
        public Builder setEnableReconnectionService(boolean r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setLaunchOptions(@NonNull LaunchOptions r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setReceiverApplicationId(@NonNull String r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setRemoteToLocalEnabled(boolean r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setResumeSavedSession(boolean r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setStopReceiverApplicationWhenEndingSession(boolean r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setSupportedNamespaces(@NonNull List<String> r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setVolumeDeltaBeforeIceCreamSandwich(double r3) throws IllegalArgumentException {
            if (r3 <= 0.0d) goto L9;
            if (r3 > 0.5d) goto L9;
            this.zzh = r3;
            return this;
        L9:
            throw new IllegalArgumentException("volumeDelta must be greater than 0 and less or equal to 0.5");
        }
    }

    static {
        CREATOR = new zzf();
    }

    @SafeParcelable.Constructor
    CastOptions(@SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) List r4, @SafeParcelable.Param(id = 4) boolean r5, @SafeParcelable.Param(id = 5) LaunchOptions r6, @SafeParcelable.Param(id = 6) boolean r7, @Nullable @SafeParcelable.Param(id = 7) CastMediaOptions r8, @SafeParcelable.Param(id = 8) boolean r9, @SafeParcelable.Param(id = 9) double r10, @SafeParcelable.Param(id = 10) boolean r12, @SafeParcelable.Param(id = 11) boolean r13, @SafeParcelable.Param(id = 12) boolean r14, @SafeParcelable.Param(id = 13) List r15, @SafeParcelable.Param(id = 14) boolean r16, @SafeParcelable.Param(id = 15) int r17, @SafeParcelable.Param(id = 16) boolean r18) {
        if (true != TextUtils.isEmpty(r3)) goto L5;
        r3 = "";
    L5:
        this.zza = r3;
        if (r4 != null) goto L8;
        int r11 = 0;
    L9:
        ArrayList r19 = new ArrayList(r11);
        this.zzb = r19;
        if (r11 <= 0) goto L12;
        r19.addAll(r4);
    L12:
        this.zzc = r5;
        if (r6 != null) goto L15;
        r6 = new LaunchOptions();
    L15:
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r12;
        this.zzj = r13;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r16;
        this.zzn = r17;
        this.zzo = r18;
        return;
    L8:
        r11 = r4.size();
        goto L9
    }

    @Nullable
    public CastMediaOptions getCastMediaOptions() {
        return this.zzf;
    }

    public boolean getEnableReconnectionService() {
        return this.zzg;
    }

    @NonNull
    public LaunchOptions getLaunchOptions() {
        return this.zzd;
    }

    @NonNull
    public String getReceiverApplicationId() {
        return this.zza;
    }

    public boolean getResumeSavedSession() {
        return this.zze;
    }

    public boolean getStopReceiverApplicationWhenEndingSession() {
        return this.zzc;
    }

    @NonNull
    public List<String> getSupportedNamespaces() {
        return Collections.unmodifiableList(this.zzb);
    }

    @Deprecated
    public double getVolumeDeltaBeforeIceCreamSandwich() {
        return this.zzh;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, getReceiverApplicationId(), false);
        SafeParcelWriter.writeStringList(r5, 3, getSupportedNamespaces(), false);
        SafeParcelWriter.writeBoolean(r5, 4, getStopReceiverApplicationWhenEndingSession());
        SafeParcelWriter.writeParcelable(r5, 5, getLaunchOptions(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 6, getResumeSavedSession());
        SafeParcelWriter.writeParcelable(r5, 7, getCastMediaOptions(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 8, getEnableReconnectionService());
        SafeParcelWriter.writeDouble(r5, 9, getVolumeDeltaBeforeIceCreamSandwich());
        SafeParcelWriter.writeBoolean(r5, 10, this.zzi);
        SafeParcelWriter.writeBoolean(r5, 11, this.zzj);
        SafeParcelWriter.writeBoolean(r5, 12, this.zzk);
        SafeParcelWriter.writeStringList(r5, 13, Collections.unmodifiableList(this.zzl), false);
        SafeParcelWriter.writeBoolean(r5, 14, this.zzm);
        SafeParcelWriter.writeInt(r5, 15, this.zzn);
        SafeParcelWriter.writeBoolean(r5, 16, this.zzo);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @NonNull
    @ShowFirstParty
    public final List zza() {
        return Collections.unmodifiableList(this.zzl);
    }

    public final void zzb(@NonNull LaunchOptions r3) {
        this.zzd = r3;
    }

    public final void zzc(@NonNull String r3) {
        this.zza = r3;
    }

    public final boolean zzd() {
        return this.zzj;
    }

    @ShowFirstParty
    public final boolean zze() {
        if (this.zzn != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzf() {
        return this.zzk;
    }

    public final boolean zzg() {
        return this.zzo;
    }

    public final boolean zzh() {
        return this.zzm;
    }
}
