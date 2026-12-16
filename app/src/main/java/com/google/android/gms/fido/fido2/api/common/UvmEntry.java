package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "UvmEntryCreator")
public class UvmEntry extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntry> CREATOR = null;

    @SafeParcelable.Field(getter = "getUserVerificationMethod", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getKeyProtectionType", id = 2)
    private final short zzb;

    @SafeParcelable.Field(getter = "getMatcherProtectionType", id = 3)
    private final short zzc;

    public static final class Builder {
        private int zza;
        private short zzb;
        private short zzc;

        public Builder() {
        }

        @NonNull
        public UvmEntry build() {
            return new UvmEntry(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setKeyProtectionType(short r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setMatcherProtectionType(short r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setUserVerificationMethod(int r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzba();
    }

    @SafeParcelable.Constructor
    UvmEntry(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) short r4, @SafeParcelable.Param(id = 3) short r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof UvmEntry) == true) goto L5;
        return false;
    L5:
        UvmEntry r5 = (UvmEntry) r4;
        if (this.zza == r5.zza) goto L8;
    L13:
        return false;
    L8:
        if (this.zzb != r5.zzb) goto L13;
        if (this.zzc != r5.zzc) goto L13;
        return true;
    }

    public short getKeyProtectionType() {
        return this.zzb;
    }

    public short getMatcherProtectionType() {
        return this.zzc;
    }

    public int getUserVerificationMethod() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Short.valueOf(this.zzb), Short.valueOf(this.zzc)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, getUserVerificationMethod());
        SafeParcelWriter.writeShort(r3, 2, getKeyProtectionType());
        SafeParcelWriter.writeShort(r3, 3, getMatcherProtectionType());
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
