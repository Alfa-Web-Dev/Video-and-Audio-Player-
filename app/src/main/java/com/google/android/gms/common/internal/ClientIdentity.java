package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "ClientIdentityCreator")
@SafeParcelable.Reserved({1000})
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = null;

    @Nullable
    @KeepForSdk
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 2)
    public final String packageName;

    @KeepForSdk
    @SafeParcelable.Field(defaultValueUnchecked = "0", id = 1)
    public final int uid;

    static {
        CREATOR = new zaa();
    }

    @SafeParcelable.Constructor
    public ClientIdentity(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) String r4) {
        this.uid = r3;
        this.packageName = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientIdentity) == true) goto L8;
        return false;
    L8:
        ClientIdentity r6 = (ClientIdentity) r5;
        if (r6.uid == this.uid) goto L11;
    L13:
        return false;
    L11:
        if (Objects.equal(r6.packageName, this.packageName) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.uid;
    }

    @NonNull
    public final String toString() {
        int r3 = this.uid;
        int r4 = String.valueOf(r3).length();
        String r5 = this.packageName;
        int r6 = r4 + 1;
        StringBuilder r7 = new StringBuilder(r6 + String.valueOf(r5).length());
        r7.append(r3);
        r7.append(":");
        r7.append(r5);
        return r7.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = this.uid;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, this.packageName, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
