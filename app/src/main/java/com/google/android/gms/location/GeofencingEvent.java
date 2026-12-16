package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Constants;
import com.google.android.gms.internal.location.zzek;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GeofencingEvent {
    private final int zza;

    @Geofence.GeofenceTransition
    private final int zzb;

    @Nullable
    private final List zzc;

    @Nullable
    private final Location zzd;

    private GeofencingEvent(int r3, @Geofence.GeofenceTransition int r4, @Nullable List r5, @Nullable Location r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    @Nullable
    public static GeofencingEvent fromIntent(@NonNull Intent r12) {
        if (r12 == null) goto L25;
        int r3 = r12.getIntExtra(Constants.KEY_GMS_ERROR_CODE, -1);
        int r4 = r12.getIntExtra("com.google.android.location.intent.extra.transition", -1);
        if (r4 != (-1)) goto L9;
    L7:
        r4 = -1;
    L15:
        ArrayList r5 = (ArrayList) r12.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
        if (r5 != null) goto L18;
        ArrayList r6 = null;
    L21:
        Location r13 = (Location) r12.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
        if (r6 != null) goto L27;
        if (r3 == (-1)) goto L25;
    L27:
        return new GeofencingEvent(r3, r4, r6, r13);
    L18:
        r6 = new ArrayList(r5.size());
        int r7 = r5.size();
        int r8 = 0;
    L19:
        if (r8 >= r7) goto L21;
        byte[] r9 = (byte[]) r5.get(r8);
        Parcel r10 = Parcel.obtain();
        r10.unmarshall(r9, 0, r9.length);
        r10.setDataPosition(0);
        zzek r11 = zzek.CREATOR.createFromParcel(r10);
        r10.recycle();
        r6.add(r11);
        r8 = r8 + 1;
        goto L19
    L9:
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L15;
        if (r4 != 4) goto L7;
        r4 = 4;
    L25:
        return null;
    }

    public int getErrorCode() {
        return this.zza;
    }

    @Geofence.GeofenceTransition
    public int getGeofenceTransition() {
        return this.zzb;
    }

    @Nullable
    public List<Geofence> getTriggeringGeofences() {
        return this.zzc;
    }

    @Nullable
    public Location getTriggeringLocation() {
        return this.zzd;
    }

    public boolean hasError() {
        if (this.zza == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
