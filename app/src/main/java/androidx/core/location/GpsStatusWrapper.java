package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.util.Iterator;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class GpsStatusWrapper extends GnssStatusCompat {
    private static final int BEIDOU_PRN_COUNT = 35;
    private static final int BEIDOU_PRN_OFFSET = 200;
    private static final int GLONASS_PRN_COUNT = 24;
    private static final int GLONASS_PRN_OFFSET = 64;
    private static final int GPS_PRN_COUNT = 32;
    private static final int GPS_PRN_OFFSET = 0;
    private static final int QZSS_SVID_MAX = 200;
    private static final int QZSS_SVID_MIN = 193;
    private static final int SBAS_PRN_MAX = 64;
    private static final int SBAS_PRN_MIN = 33;
    private static final int SBAS_PRN_OFFSET = -87;

    @GuardedBy("mWrapped")
    private Iterator<GpsSatellite> mCachedIterator;

    @GuardedBy("mWrapped")
    private int mCachedIteratorPosition;

    @GuardedBy("mWrapped")
    private GpsSatellite mCachedSatellite;

    @GuardedBy("mWrapped")
    private int mCachedSatelliteCount;
    private final GpsStatus mWrapped;

    GpsStatusWrapper(GpsStatus r3) {
        GpsStatus r4 = (GpsStatus) Preconditions.checkNotNull(r3);
        this.mWrapped = r4;
        this.mCachedSatelliteCount = -1;
        this.mCachedIterator = r4.getSatellites().iterator();
        this.mCachedIteratorPosition = -1;
        this.mCachedSatellite = null;
    }

    private static int getConstellationFromPrn(int r3) {
        if (r3 <= 0) goto L8;
        if (r3 > 32) goto L8;
        return 1;
    L8:
        if (r3 < 33) goto L12;
        if (r3 > 64) goto L12;
        return 2;
    L12:
        if (r3 <= 64) goto L18;
        if (r3 > 88) goto L18;
        return 3;
    L18:
        if (r3 <= 200) goto L24;
        if (r3 > 235) goto L24;
        return 5;
    L24:
        if (r3 < QZSS_SVID_MIN) goto L28;
        if (r3 > 200) goto L30;
        return 4;
    L30:
        return 0;
    L28:
        return 0;
    }

    private GpsSatellite getSatellite(int r3) {
        GpsStatus r4 = this.mWrapped;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3 >= this.mCachedIteratorPosition) goto L9;
        this.mCachedIterator = this.mWrapped.getSatellites().iterator();     // Catch: Throwable -> L7
        this.mCachedIteratorPosition = -1;     // Catch: Throwable -> L7
    L9:
        int r5 = this.mCachedIteratorPosition;     // Catch: Throwable -> L7
        if (r5 >= r3) goto L15;
        this.mCachedIteratorPosition = r5 + 1;     // Catch: Throwable -> L7
        if (this.mCachedIterator.hasNext() == false) goto L13;
        this.mCachedSatellite = this.mCachedIterator.next();     // Catch: Throwable -> L7
        goto L9
    L13:
        this.mCachedSatellite = null;     // Catch: Throwable -> L7
    L15:
        GpsSatellite r6 = this.mCachedSatellite;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return (GpsSatellite) Preconditions.checkNotNull(r6);
    }

    private static int getSvidFromPrn(int r3) {
        int r4 = getConstellationFromPrn(r3);
        if (r4 == 2) goto L14;
        if (r4 == 3) goto L12;
        if (r4 == 5) goto L10;
        return r3;
    L10:
        return r3 + NetError.ERR_CERT_COMMON_NAME_INVALID;
    L12:
        return r3 - 64;
    L14:
        return r3 + 87;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof GpsStatusWrapper) == true) goto L10;
        return false;
    L10:
        return this.mWrapped.equals(((GpsStatusWrapper) r3).mWrapped);
    }

    @Override // androidx.core.location.GnssStatusCompat
    public float getAzimuthDegrees(int r3) {
        return getSatellite(r3).getAzimuth();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public float getBasebandCn0DbHz(int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public float getCarrierFrequencyHz(int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public float getCn0DbHz(int r3) {
        return getSatellite(r3).getSnr();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public int getConstellationType(int r3) {
        return getConstellationFromPrn(getSatellite(r3).getPrn());
    }

    @Override // androidx.core.location.GnssStatusCompat
    public float getElevationDegrees(int r3) {
        return getSatellite(r3).getElevation();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public int getSatelliteCount() {
        GpsStatus r3 = this.mWrapped;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.mCachedSatelliteCount != (-1)) goto L13;
        Iterator<GpsSatellite> r4 = this.mWrapped.getSatellites().iterator();     // Catch: Throwable -> L10
    L8:
        if (r4.hasNext() == false) goto L12;
        GpsSatellite r5 = r4.next();     // Catch: Throwable -> L10
        this.mCachedSatelliteCount++;     // Catch: Throwable -> L10
        goto L8
    L12:
        this.mCachedSatelliteCount++;     // Catch: Throwable -> L10
    L13:
        int r6 = this.mCachedSatelliteCount;     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r6;
    }

    @Override // androidx.core.location.GnssStatusCompat
    public int getSvid(int r3) {
        return getSvidFromPrn(getSatellite(r3).getPrn());
    }

    @Override // androidx.core.location.GnssStatusCompat
    public boolean hasAlmanacData(int r3) {
        return getSatellite(r3).hasAlmanac();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public boolean hasBasebandCn0DbHz(int r3) {
        return false;
    }

    @Override // androidx.core.location.GnssStatusCompat
    public boolean hasCarrierFrequencyHz(int r3) {
        return false;
    }

    @Override // androidx.core.location.GnssStatusCompat
    public boolean hasEphemerisData(int r3) {
        return getSatellite(r3).hasEphemeris();
    }

    public int hashCode() {
        return this.mWrapped.hashCode();
    }

    @Override // androidx.core.location.GnssStatusCompat
    public boolean usedInFix(int r3) {
        return getSatellite(r3).usedInFix();
    }
}
