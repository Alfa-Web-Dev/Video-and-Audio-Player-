package ir.mahozad.android;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lir/mahozad/android/Coordinates;", "", "", "x", "y", "<init>", "(FF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "c", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "d", "e", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Coordinates {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85313c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f85314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85315b;

    public Coordinates(float r3, float r4) {
        boolean[] r5 = a();
        this.f85314a = r3;
        this.f85315b = r4;
        r5[0] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85313c;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-4548916796409574061L, "ir/mahozad/android/Coordinates", 18);
        f85313c = r4;
        return r4;
    L6:
        return r3;
    }

    public final float b() {
        boolean[] r3 = a();
        float r4 = this.f85314a;
        r3[3] = true;
        return r4;
    }

    public final float c() {
        boolean[] r3 = a();
        float r4 = this.f85315b;
        r3[4] = true;
        return r4;
    }

    public final float d() {
        boolean[] r3 = a();
        float r4 = this.f85314a;
        r3[1] = true;
        return r4;
    }

    public final float e() {
        boolean[] r3 = a();
        float r4 = this.f85315b;
        r3[2] = true;
        return r4;
    }

    public boolean equals(Object r6) {
        boolean[] r3 = a();
        if (this != r6) goto L7;
        r3[13] = true;
        return true;
    L7:
        if ((r6 instanceof Coordinates) == true) goto L10;
        r3[14] = true;
        return false;
    L10:
        Coordinates r7 = (Coordinates) r6;
        if (Intrinsics.c(Float.valueOf(this.f85314a), Float.valueOf(r7.f85314a)) == true) goto L15;
        r3[15] = true;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.f85315b), Float.valueOf(r7.f85315b)) == true) goto L18;
        r3[16] = true;
        return false;
    L18:
        r3[17] = true;
        return true;
    }

    public int hashCode() {
        boolean[] r3 = a();
        int r4 = (Float.hashCode(this.f85314a) * 31) + Float.hashCode(this.f85315b);
        r3[12] = true;
        return r4;
    }

    public String toString() {
        boolean[] r3 = a();
        String r4 = "Coordinates(x=" + this.f85314a + ", y=" + this.f85315b + ')';
        r3[11] = true;
        return r4;
    }
}
