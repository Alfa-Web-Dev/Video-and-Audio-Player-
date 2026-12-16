package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.zzek;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "GeofencingRequestCreator")
@SafeParcelable.Reserved({3, 1000})
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = null;
    public static final int INITIAL_TRIGGER_DWELL = 4;
    public static final int INITIAL_TRIGGER_ENTER = 1;
    public static final int INITIAL_TRIGGER_EXIT = 2;

    @SafeParcelable.Field(getter = "getParcelableGeofences", id = 1)
    private final List zza;

    @InitialTrigger
    @SafeParcelable.Field(getter = "getInitialTrigger", id = 2)
    private final int zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getAttributionTag", id = 4)
    private final String zzc;

    public static final class Builder {
        private final List zza;

        @InitialTrigger
        private int zzb;

        public Builder() {
            this.zza = new ArrayList();
            this.zzb = 5;
        }

        @NonNull
        public Builder addGeofence(@NonNull Geofence r3) {
            Preconditions.checkArgument(r3 instanceof zzek, "Geofence must be created using Geofence.Builder.");
            this.zza.add((zzek) r3);
            return this;
        }

        @NonNull
        public Builder addGeofences(@NonNull List<? extends Geofence> r3) {
            Iterator<? extends Geofence> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            addGeofence(r4.next());
            goto L4
        L6:
            return this;
        }

        @NonNull
        public GeofencingRequest build() {
            Preconditions.checkArgument(!this.zza.isEmpty(), "No geofence has been added to this request.");
            return new GeofencingRequest(new ArrayList(this.zza), this.zzb, null);
        }

        @NonNull
        public Builder setInitialTrigger(@InitialTrigger int r3) {
            this.zzb = r3 & 7;
            return this;
        }
    }

    public @interface InitialTrigger {
    }

    static {
        CREATOR = new zzp();
    }

    @SafeParcelable.Constructor
    GeofencingRequest(@SafeParcelable.Param(id = 1) List r3, @SafeParcelable.Param(id = 2) @InitialTrigger int r4, @Nullable @SafeParcelable.Param(id = 4) String r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    @NonNull
    public List<Geofence> getGeofences() {
        return new ArrayList(this.zza);
    }

    @InitialTrigger
    public int getInitialTrigger() {
        return this.zzb;
    }

    @NonNull
    public String toString() {
        String r3 = String.valueOf(this.zza);
        int r4 = r3.length();
        int r5 = this.zzb;
        int r6 = r4 + 45;
        StringBuilder r7 = new StringBuilder((r6 + String.valueOf(r5).length()) + 1);
        r7.append("GeofencingRequest[geofences=");
        r7.append(r3);
        r7.append(", initialTrigger=");
        r7.append(r5);
        r7.append("]");
        return r7.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        List r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, r6, false);
        SafeParcelWriter.writeInt(r4, 2, getInitialTrigger());
        SafeParcelWriter.writeString(r4, 4, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
