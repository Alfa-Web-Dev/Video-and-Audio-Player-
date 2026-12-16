package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LocationSettingsRequestCreator")
@SafeParcelable.Reserved({4, 5, 1000})
public final class LocationSettingsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getLocationRequests", id = 1)
    private final List zza;

    @SafeParcelable.Field(defaultValue = "false", getter = "alwaysShow", id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "needBle", id = 3)
    private final boolean zzc;

    public static final class Builder {
        private final ArrayList zza;
        private boolean zzb;
        private boolean zzc;

        public Builder() {
            this.zza = new ArrayList();
            this.zzb = false;
            this.zzc = false;
        }

        @NonNull
        public Builder addAllLocationRequests(@NonNull Collection<LocationRequest> r3) {
            Iterator<LocationRequest> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            LocationRequest r5 = r4.next();
            if (r5 == null) goto L4;
            this.zza.add(r5);
            goto L4
        L8:
            return this;
        }

        @NonNull
        public Builder addLocationRequest(@NonNull LocationRequest r3) {
            if (r3 == null) goto L4;
            this.zza.add(r3);
        L4:
            return this;
        }

        @NonNull
        public LocationSettingsRequest build() {
            return new LocationSettingsRequest(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setAlwaysShow(boolean r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setNeedBle(boolean r3) {
            this.zzc = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzah();
    }

    @SafeParcelable.Constructor
    LocationSettingsRequest(@SafeParcelable.Param(id = 1) List r3, @SafeParcelable.Param(id = 2) boolean r4, @SafeParcelable.Param(id = 3) boolean r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        List r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, Collections.unmodifiableList(r6), false);
        SafeParcelWriter.writeBoolean(r4, 2, this.zzb);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
