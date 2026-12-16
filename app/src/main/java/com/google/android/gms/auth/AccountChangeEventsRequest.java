package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AccountChangeEventsRequestCreator")
public class AccountChangeEventsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(id = 2)
    int zzb;

    @SafeParcelable.Field(id = 3)
    @Deprecated
    String zzc;

    @SafeParcelable.Field(id = 4)
    Account zzd;

    static {
        CREATOR = new zzb();
    }

    public AccountChangeEventsRequest() {
        this.zza = 1;
    }

    @NonNull
    public Account getAccount() {
        return this.zzd;
    }

    @NonNull
    @Deprecated
    public String getAccountName() {
        return this.zzc;
    }

    public int getEventIndex() {
        return this.zzb;
    }

    @NonNull
    public AccountChangeEventsRequest setAccount(@NonNull Account r3) {
        this.zzd = r3;
        return this;
    }

    @NonNull
    @Deprecated
    public AccountChangeEventsRequest setAccountName(@NonNull String r3) {
        this.zzc = r3;
        return this;
    }

    @NonNull
    public AccountChangeEventsRequest setEventIndex(int r3) {
        this.zzb = r3;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zza);
        SafeParcelWriter.writeInt(r5, 2, this.zzb);
        SafeParcelWriter.writeString(r5, 3, this.zzc, false);
        SafeParcelWriter.writeParcelable(r5, 4, this.zzd, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @SafeParcelable.Constructor
    AccountChangeEventsRequest(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) String r5, @SafeParcelable.Param(id = 4) Account r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        if (r6 == null) goto L5;
    L8:
        this.zzd = r6;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        this.zzd = new Account(r5, "com.google");
    }
}
