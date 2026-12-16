package com.google.android.gms.location;

import android.location.Location;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.core.location.LocationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.location.zzeo;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class zzak {
    public static final /* synthetic */ int zza = 0;
    private static final DecimalFormat zzb = null;
    private static final DecimalFormat zzc = null;

    @GuardedBy("sharedStringBuilder")
    private static final StringBuilder zzd = null;

    static {
        Locale r3 = Locale.ROOT;
        zzb = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(r3));
        DecimalFormat r4 = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(r3));
        zzc = r4;
        r4.setRoundingMode(RoundingMode.DOWN);
        zzd = new StringBuilder();
    }

    public static StringBuilder zza(Location r6, StringBuilder r7) {
        r7.ensureCapacity(100);
        String r3 = null;
        if (r6 != null) goto L6;
        r7.append(null);
        return r7;
    L6:
        r7.append("{");
        r7.append(r6.getProvider());
        r7.append(", ");
        if (LocationCompat.isMock(r6) == false) goto L9;
        r7.append("mock, ");
    L9:
        DecimalFormat r4 = zzb;
        r7.append(r4.format(r6.getLatitude()));
        r7.append(",");
        r7.append(r4.format(r6.getLongitude()));
        if (r6.hasAccuracy() == false) goto L13;
        r7.append("±");
        r7.append(zzc.format(r6.getAccuracy()));
        r7.append(CmcdData.OBJECT_TYPE_MANIFEST);
    L13:
        if (r6.hasAltitude() == false) goto L19;
        r7.append(", alt=");
        DecimalFormat r5 = zzc;
        r7.append(r5.format(r6.getAltitude()));
        if (LocationCompat.hasVerticalAccuracy(r6) == false) goto L17;
        r7.append("±");
        r7.append(r5.format(LocationCompat.getVerticalAccuracyMeters(r6)));
    L17:
        r7.append(CmcdData.OBJECT_TYPE_MANIFEST);
    L19:
        if (r6.hasSpeed() == false) goto L25;
        r7.append(", spd=");
        DecimalFormat r8 = zzc;
        r7.append(r8.format(r6.getSpeed()));
        if (LocationCompat.hasSpeedAccuracy(r6) == false) goto L23;
        r7.append("±");
        r7.append(r8.format(LocationCompat.getSpeedAccuracyMetersPerSecond(r6)));
    L23:
        r7.append("m/s");
    L25:
        if (r6.hasBearing() == false) goto L30;
        r7.append(", brg=");
        DecimalFormat r9 = zzc;
        r7.append(r9.format(r6.getBearing()));
        if (LocationCompat.hasBearingAccuracy(r6) == false) goto L29;
        r7.append("±");
        r7.append(r9.format(LocationCompat.getBearingAccuracyDegrees(r6)));
    L29:
        r7.append("°");
    L30:
        Bundle r10 = r6.getExtras();
        if (r10 == null) goto L33;
        String r11 = r10.getString("floorLabel");
    L34:
        if (r11 == null) goto L36;
        r7.append(", fl=");
        r7.append(r11);
    L36:
        Bundle r12 = r6.getExtras();
        if (r12 == null) goto L39;
        r3 = r12.getString("levelId");
    L39:
        if (r3 == null) goto L41;
        r7.append(", lv=");
        r7.append(r3);
    L41:
        long r13 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        r7.append(", ert=");
        r7.append(zzeo.zza(LocationCompat.getElapsedRealtimeMillis(r6) + r13));
        r7.append('}');
        return r7;
    L33:
        r11 = null;
        goto L34
    }
}
