package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ResolveAccountRequestCreator")
public final class zaw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaw> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getAccount", id = 2)
    private final Account zab;

    @SafeParcelable.Field(getter = "getSessionId", id = 3)
    private final int zac;

    @Nullable
    @SafeParcelable.Field(getter = "getSignInAccountHint", id = 4)
    private final GoogleSignInAccount zad;

    static {
        CREATOR = new zax();
    }

    @SafeParcelable.Constructor
    zaw(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) Account r4, @SafeParcelable.Param(id = 3) int r5, @Nullable @SafeParcelable.Param(id = 4) GoogleSignInAccount r6) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
        this.zad = r6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = this.zaa;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeParcelable(r5, 2, this.zab, r6, false);
        SafeParcelWriter.writeInt(r5, 3, this.zac);
        SafeParcelWriter.writeParcelable(r5, 4, this.zad, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }

    public zaw(Account r3, int r4, @Nullable GoogleSignInAccount r5) {
        this(2, r3, r4, r5);
    }
}
