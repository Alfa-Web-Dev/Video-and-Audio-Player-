package com.google.android.gms.cast.framework.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "NotificationActionCreator")
@SafeParcelable.Reserved({1})
public class NotificationAction extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<NotificationAction> CREATOR = null;

    @SafeParcelable.Field(getter = "getAction", id = 2)
    private final String zza;

    @SafeParcelable.Field(getter = "getIconResId", id = 3)
    private final int zzb;

    @SafeParcelable.Field(getter = "getContentDescription", id = 4)
    private final String zzc;

    public static final class Builder {
        String zza;
        int zzb;
        String zzc;

        public Builder() {
        }

        @NonNull
        public NotificationAction build() {
            return new NotificationAction(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setAction(@NonNull String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L7;
            this.zza = r3;
            return this;
        L7:
            throw new IllegalArgumentException("action cannot be null or an empty string.");
        }

        @NonNull
        public Builder setContentDescription(@NonNull String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L7;
            this.zzc = r3;
            return this;
        L7:
            throw new IllegalArgumentException("contentDescription cannot be null  or an empty string.");
        }

        @NonNull
        public Builder setIconResId(int r3) {
            this.zzb = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzx();
    }

    @SafeParcelable.Constructor
    NotificationAction(@SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) String r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    @NonNull
    public String getAction() {
        return this.zza;
    }

    @NonNull
    public String getContentDescription() {
        return this.zzc;
    }

    public int getIconResId() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getAction(), false);
        SafeParcelWriter.writeInt(r4, 3, getIconResId());
        SafeParcelWriter.writeString(r4, 4, getContentDescription(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
