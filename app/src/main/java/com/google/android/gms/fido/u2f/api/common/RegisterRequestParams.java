package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RegisterRequestParamsCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisterRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = null;
    public static final int MAX_DISPLAY_HINT_LENGTH = 80;

    @SafeParcelable.Field(getter = "getRequestId", id = 2)
    private final Integer zza;

    @SafeParcelable.Field(getter = "getTimeoutSeconds", id = 3)
    private final Double zzb;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final Uri zzc;

    @SafeParcelable.Field(getter = "getRegisterRequests", id = 5)
    private final List zzd;

    @SafeParcelable.Field(getter = "getRegisteredKeys", id = 6)
    private final List zze;

    @SafeParcelable.Field(getter = "getChannelIdValue", id = 7)
    private final ChannelIdValue zzf;

    @SafeParcelable.Field(getter = "getDisplayHint", id = 8)
    private final String zzg;
    private Set zzh;

    public static final class Builder {
        Integer zza;
        Double zzb;
        Uri zzc;
        List zzd;
        List zze;
        ChannelIdValue zzf;
        String zzg;

        public Builder() {
        }

        @NonNull
        public RegisterRequestParams build() {
            return new RegisterRequestParams(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        }

        @NonNull
        public Builder setAppId(@NonNull Uri r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setChannelIdValue(@NonNull ChannelIdValue r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setDisplayHint(@NonNull String r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setRegisterRequests(@NonNull List<RegisterRequest> r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setRegisteredKeys(@NonNull List<RegisteredKey> r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setRequestId(@NonNull Integer r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setTimeoutSeconds(@NonNull Double r3) {
            this.zzb = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzh();
    }

    @SafeParcelable.Constructor
    RegisterRequestParams(@SafeParcelable.Param(id = 2) Integer r4, @SafeParcelable.Param(id = 3) Double r5, @SafeParcelable.Param(id = 4) Uri r6, @SafeParcelable.Param(id = 5) List r7, @SafeParcelable.Param(id = 6) List r8, @SafeParcelable.Param(id = 7) ChannelIdValue r9, @SafeParcelable.Param(id = 8) String r10) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        boolean r11 = false;
        if (r7 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.checkArgument(r3, "empty list of register requests is provided");
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        HashSet r12 = new HashSet();
        if (r6 == null) goto L11;
        r12.add(r6);
    L11:
        Iterator r13 = r7.iterator();
    L13:
        if (r13.hasNext() == false) goto L23;
        RegisterRequest r14 = (RegisterRequest) r13.next();
        if (r6 == null) goto L17;
    L18:
        boolean r15 = true;
    L20:
        Preconditions.checkArgument(r15, "register request has null appId and no request appId is provided");
        if (r14.getAppId() == null) goto L13;
        r12.add(Uri.parse(r14.getAppId()));
        goto L13
    L17:
        if (r14.getAppId() != null) goto L18;
        r15 = false;
        goto L20
    L23:
        Iterator r16 = r8.iterator();
    L25:
        if (r16.hasNext() == false) goto L35;
        RegisteredKey r17 = (RegisteredKey) r16.next();
        if (r6 == null) goto L29;
    L30:
        boolean r18 = true;
    L32:
        Preconditions.checkArgument(r18, "registered key has null appId and no request appId is provided");
        if (r17.getAppId() == null) goto L25;
        r12.add(Uri.parse(r17.getAppId()));
        goto L25
    L29:
        if (r17.getAppId() != null) goto L30;
        r18 = false;
        goto L32
    L35:
        this.zzh = r12;
        if (r10 != null) goto L38;
    L39:
        r11 = true;
    L40:
        Preconditions.checkArgument(r11, "Display Hint cannot be longer than 80 characters");
        this.zzg = r10;
        return;
    L38:
        if (r10.length() > 80) goto L40;
    L5:
        if (r7.isEmpty() == true) goto L7;
        r3 = true;
        goto L8
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegisterRequestParams) == true) goto L8;
        return false;
    L8:
        RegisterRequestParams r6 = (RegisterRequestParams) r5;
        if (Objects.equal(this.zza, r6.zza) == true) goto L11;
    L32:
        return false;
    L11:
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L32;
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L32;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L32;
        List r3 = this.zze;
        if (r3 == null) goto L19;
    L20:
        if (r3 == null) goto L32;
        List r4 = r6.zze;
        if (r4 == null) goto L32;
        if (r3.containsAll(r4) == false) goto L32;
        if (r6.zze.containsAll(this.zze) == false) goto L32;
    L28:
        if (Objects.equal(this.zzf, r6.zzf) == false) goto L32;
        if (Objects.equal(this.zzg, r6.zzg) == false) goto L32;
        return true;
    L19:
        if (r6.zze == null) goto L28;
        goto L20
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Set<Uri> getAllAppIds() {
        return this.zzh;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Uri getAppId() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public ChannelIdValue getChannelIdValue() {
        return this.zzf;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public String getDisplayHint() {
        return this.zzg;
    }

    @NonNull
    public List<RegisterRequest> getRegisterRequests() {
        return this.zzd;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public List<RegisteredKey> getRegisteredKeys() {
        return this.zze;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Integer getRequestId() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Double getTimeoutSeconds() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzc, this.zzb, this.zzd, this.zze, this.zzf, this.zzg});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeIntegerObject(r5, 2, getRequestId(), false);
        SafeParcelWriter.writeDoubleObject(r5, 3, getTimeoutSeconds(), false);
        SafeParcelWriter.writeParcelable(r5, 4, getAppId(), r6, false);
        SafeParcelWriter.writeTypedList(r5, 5, getRegisterRequests(), false);
        SafeParcelWriter.writeTypedList(r5, 6, getRegisteredKeys(), false);
        SafeParcelWriter.writeParcelable(r5, 7, getChannelIdValue(), r6, false);
        SafeParcelWriter.writeString(r5, 8, getDisplayHint(), false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }
}
