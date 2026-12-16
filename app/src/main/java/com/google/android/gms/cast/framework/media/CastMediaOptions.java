package com.google.android.gms.cast.framework.media;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CastMediaOptionsCreator")
@SafeParcelable.Reserved({1})
public class CastMediaOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CastMediaOptions> CREATOR = null;
    private static final Logger zza = null;

    @SafeParcelable.Field(getter = "getMediaIntentReceiverClassName", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getExpandedControllerActivityClassName", id = 3)
    private final String zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getImagePickerAsBinder", id = 4, type = "android.os.IBinder")
    private final zzd zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getNotificationOptions", id = 5)
    private final NotificationOptions zze;

    @SafeParcelable.Field(getter = "getDisableRemoteControlNotification", id = 6)
    private final boolean zzf;

    @SafeParcelable.Field(getter = "getMediaSessionEnabled", id = 7)
    private final boolean zzg;

    public static final class Builder {
        private String zza;
        private String zzb;

        @Nullable
        private ImagePicker zzc;

        @Nullable
        private NotificationOptions zzd;
        private boolean zze;

        public Builder() {
            this.zza = "com.google.android.gms.cast.framework.media.MediaIntentReceiver";
            this.zzd = new NotificationOptions.Builder().build();
            this.zze = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder] */
        @NonNull
        public CastMediaOptions build() {
            ImagePicker r3 = this.zzc;
            if (r3 != null) goto L6;
            zzd r4 = null;
        L5:
            ?? r5 = r4;
            return new CastMediaOptions(this.zza, this.zzb, r5, this.zzd, false, this.zze);
        L6:
            r4 = r3.zza();
            goto L5
        }

        @NonNull
        public Builder setExpandedControllerActivityClassName(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setImagePicker(@Nullable ImagePicker r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setMediaIntentReceiverClassName(@NonNull String r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setMediaSessionEnabled(boolean r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setNotificationOptions(@Nullable NotificationOptions r3) {
            this.zzd = r3;
            return this;
        }
    }

    static {
        zza = new Logger("CastMediaOptions");
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    CastMediaOptions(@SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) IBinder r5, @Nullable @SafeParcelable.Param(id = 5) NotificationOptions r6, @SafeParcelable.Param(id = 6) boolean r7, @SafeParcelable.Param(id = 7) boolean r8) {
        this.zzb = r3;
        this.zzc = r4;
        if (r5 != null) goto L5;
        zzd r9 = null;
    L9:
        this.zzd = r9;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        return;
    L5:
        IInterface r10 = r5.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
        if ((r10 instanceof zzd) == false) goto L8;
        r9 = (zzd) r10;
        goto L9
    L8:
        r9 = new zzb(r5);
        goto L9
    }

    @NonNull
    public String getExpandedControllerActivityClassName() {
        return this.zzc;
    }

    @Nullable
    public ImagePicker getImagePicker() {
        zzd r3 = this.zzd;
        if (r3 == null) goto L12;
        return (ImagePicker) ObjectWrapper.unwrap(r3.zzg());
    L6:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"getWrappedClientObject", zzd.class.getSimpleName()});
        return null;
    L12:
        return null;
    }

    @NonNull
    public String getMediaIntentReceiverClassName() {
        return this.zzb;
    }

    public boolean getMediaSessionEnabled() {
        return this.zzg;
    }

    @Nullable
    public NotificationOptions getNotificationOptions() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, getMediaIntentReceiverClassName(), false);
        SafeParcelWriter.writeString(r5, 3, getExpandedControllerActivityClassName(), false);
        zzd r4 = this.zzd;
        if (r4 != null) goto L5;
        IBinder r7 = null;
    L6:
        SafeParcelWriter.writeIBinder(r5, 4, r7, false);
        SafeParcelWriter.writeParcelable(r5, 5, getNotificationOptions(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 6, this.zzf);
        SafeParcelWriter.writeBoolean(r5, 7, getMediaSessionEnabled());
        SafeParcelWriter.finishObjectHeader(r5, r3);
        return;
    L5:
        r7 = r4.asBinder();
        goto L6
    }

    @ShowFirstParty
    public final boolean zza() {
        return this.zzf;
    }
}
