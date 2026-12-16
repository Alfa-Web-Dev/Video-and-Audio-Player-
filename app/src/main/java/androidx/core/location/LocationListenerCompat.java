package androidx.core.location;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface LocationListenerCompat extends LocationListener {
    @Override // android.location.LocationListener
    default void onFlushComplete(int r3) {
    }

    @Override // android.location.LocationListener
    default void onLocationChanged(@NonNull List<Location> r4) {
        int r3 = r4.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        onLocationChanged(r4.get(r5));
        r5 = r5 + 1;
        goto L3
    }

    @Override // android.location.LocationListener
    default void onProviderDisabled(@NonNull String r3) {
    }

    @Override // android.location.LocationListener
    default void onProviderEnabled(@NonNull String r3) {
    }

    @Override // android.location.LocationListener
    default void onStatusChanged(@NonNull String r3, int r4, @Nullable Bundle r5) {
    }
}
