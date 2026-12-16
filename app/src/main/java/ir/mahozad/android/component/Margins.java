package ir.mahozad.android.component;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lir/mahozad/android/component/Margins;", "", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "bottom", "start", "end", "<init>", "(FFFF)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "e", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Margins {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85861e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f85862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f85864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f85865d;

    public Margins(float r3, float r4, float r5, float r6) {
        boolean[] r7 = a();
        this.f85862a = r3;
        this.f85863b = r4;
        this.f85864c = r5;
        this.f85865d = r6;
        r7[0] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85861e;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-4695599461327851356L, "ir/mahozad/android/component/Margins", 39);
        f85861e = r4;
        return r4;
    L6:
        return r3;
    }

    public final float b() {
        boolean[] r3 = a();
        float r4 = this.f85863b;
        r3[11] = true;
        return r4;
    }

    public final float c() {
        boolean[] r3 = a();
        float r4 = this.f85865d;
        r3[13] = true;
        return r4;
    }

    public final float d() {
        boolean[] r3 = a();
        float r4 = this.f85864c;
        r3[12] = true;
        return r4;
    }

    public final float e() {
        boolean[] r3 = a();
        float r4 = this.f85862a;
        r3[10] = true;
        return r4;
    }

    public boolean equals(Object r6) {
        boolean[] r3 = a();
        if (this != r6) goto L7;
        r3[31] = true;
        return true;
    L7:
        if ((r6 instanceof Margins) == true) goto L10;
        r3[32] = true;
        return false;
    L10:
        Margins r7 = (Margins) r6;
        if (Intrinsics.c(Float.valueOf(this.f85862a), Float.valueOf(r7.f85862a)) == true) goto L15;
        r3[33] = true;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.f85863b), Float.valueOf(r7.f85863b)) == true) goto L19;
        r3[34] = true;
        return false;
    L19:
        if (Intrinsics.c(Float.valueOf(this.f85864c), Float.valueOf(r7.f85864c)) == true) goto L23;
        r3[35] = true;
        return false;
    L23:
        if (Intrinsics.c(Float.valueOf(this.f85865d), Float.valueOf(r7.f85865d)) == true) goto L26;
        r3[36] = true;
        return false;
    L26:
        r3[37] = true;
        return true;
    }

    public int hashCode() {
        boolean[] r3 = a();
        int r4 = (((((Float.hashCode(this.f85862a) * 31) + Float.hashCode(this.f85863b)) * 31) + Float.hashCode(this.f85864c)) * 31) + Float.hashCode(this.f85865d);
        r3[30] = true;
        return r4;
    }

    public String toString() {
        boolean[] r3 = a();
        String r4 = "Margins(top=" + this.f85862a + ", bottom=" + this.f85863b + ", start=" + this.f85864c + ", end=" + this.f85865d + ')';
        r3[29] = true;
        return r4;
    }

    public /* synthetic */ Margins(float r4, float r5, float r6, float r7, int r8, DefaultConstructorMarker r9) {
        boolean[] r10 = a();
        if ((r8 & 1) != 0) goto L5;
        r10[1] = true;
    L7:
        if ((r8 & 2) != 0) goto L9;
        r10[3] = true;
    L11:
        if ((r8 & 4) != 0) goto L13;
        r10[5] = true;
    L15:
        if ((r8 & 8) != 0) goto L17;
        r10[7] = true;
    L18:
        this(r4, r5, r6, r7);
        r10[9] = true;
        return;
    L17:
        r10[8] = true;
        r7 = 0.0f;
        goto L18
    L13:
        r10[6] = true;
        r6 = 0.0f;
        goto L15
    L9:
        r10[4] = true;
        r5 = 0.0f;
        goto L11
    L5:
        r10[2] = true;
        r4 = 0.0f;
        goto L7
    }
}
