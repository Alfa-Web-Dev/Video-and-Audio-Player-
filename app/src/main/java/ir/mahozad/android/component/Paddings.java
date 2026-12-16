package ir.mahozad.android.component;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\nB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u000b\u0012\u0006\u0010\u0004\u001a\u00020\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u000b\u0012\u0006\u0010\u0006\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006!"}, d2 = {"Lir/mahozad/android/component/Paddings;", "", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "bottom", "start", "end", "<init>", "(FFFF)V", "padding", "(F)V", "", "(IIII)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "f", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "d", "horizontal", "g", "vertical", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Paddings {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85866g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f85867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f85869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f85870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f85871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f85872f;

    public Paddings(float r3, float r4, float r5, float r6) {
        boolean[] r7 = a();
        this.f85867a = r3;
        this.f85868b = r4;
        this.f85869c = r5;
        this.f85870d = r6;
        this.f85871e = r5 + r6;
        this.f85872f = r3 + r4;
        r7[0] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85866g;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-7041226795498705673L, "ir/mahozad/android/component/Paddings", 42);
        f85866g = r4;
        return r4;
    L6:
        return r3;
    }

    public final float b() {
        boolean[] r3 = a();
        float r4 = this.f85868b;
        r3[11] = true;
        return r4;
    }

    public final float c() {
        boolean[] r3 = a();
        float r4 = this.f85870d;
        r3[13] = true;
        return r4;
    }

    public final float d() {
        boolean[] r3 = a();
        float r4 = this.f85871e;
        r3[16] = true;
        return r4;
    }

    public final float e() {
        boolean[] r3 = a();
        float r4 = this.f85869c;
        r3[12] = true;
        return r4;
    }

    public boolean equals(Object r6) {
        boolean[] r3 = a();
        if (this != r6) goto L7;
        r3[34] = true;
        return true;
    L7:
        if ((r6 instanceof Paddings) == true) goto L10;
        r3[35] = true;
        return false;
    L10:
        Paddings r7 = (Paddings) r6;
        if (Intrinsics.c(Float.valueOf(this.f85867a), Float.valueOf(r7.f85867a)) == true) goto L15;
        r3[36] = true;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.f85868b), Float.valueOf(r7.f85868b)) == true) goto L19;
        r3[37] = true;
        return false;
    L19:
        if (Intrinsics.c(Float.valueOf(this.f85869c), Float.valueOf(r7.f85869c)) == true) goto L23;
        r3[38] = true;
        return false;
    L23:
        if (Intrinsics.c(Float.valueOf(this.f85870d), Float.valueOf(r7.f85870d)) == true) goto L26;
        r3[39] = true;
        return false;
    L26:
        r3[40] = true;
        return true;
    }

    public final float f() {
        boolean[] r3 = a();
        float r4 = this.f85867a;
        r3[10] = true;
        return r4;
    }

    public final float g() {
        boolean[] r3 = a();
        float r4 = this.f85872f;
        r3[17] = true;
        return r4;
    }

    public int hashCode() {
        boolean[] r3 = a();
        int r4 = (((((Float.hashCode(this.f85867a) * 31) + Float.hashCode(this.f85868b)) * 31) + Float.hashCode(this.f85869c)) * 31) + Float.hashCode(this.f85870d);
        r3[33] = true;
        return r4;
    }

    public String toString() {
        boolean[] r3 = a();
        String r4 = "Paddings(top=" + this.f85867a + ", bottom=" + this.f85868b + ", start=" + this.f85869c + ", end=" + this.f85870d + ')';
        r3[32] = true;
        return r4;
    }

    public Paddings(float r3) {
        boolean[] r4 = a();
        this(r3, r3, r3, r3);
        r4[14] = true;
    }

    public Paddings(int r3, int r4, int r5, int r6) {
        boolean[] r7 = a();
        this(r3, r4, r5, r6);
        r7[15] = true;
    }
}
