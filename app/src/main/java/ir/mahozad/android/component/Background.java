package ir.mahozad.android.component;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Lir/mahozad/android/component/Background;", "", "", "color", "", "cornerRadius", "alpha", "<init>", "(IFF)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "d", "()F", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Background {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85799d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f85802c;

    public Background(int r3, float r4, float r5) {
        boolean[] r6 = a();
        this.f85800a = r3;
        this.f85801b = r4;
        this.f85802c = r5;
        r6[0] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85799d;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-4904286048986348574L, "ir/mahozad/android/component/Background", 31);
        f85799d = r4;
        return r4;
    L6:
        return r3;
    }

    public final float b() {
        boolean[] r3 = a();
        float r4 = this.f85802c;
        r3[10] = true;
        return r4;
    }

    public final int c() {
        boolean[] r3 = a();
        int r4 = this.f85800a;
        r3[8] = true;
        return r4;
    }

    public final float d() {
        boolean[] r3 = a();
        float r4 = this.f85801b;
        r3[9] = true;
        return r4;
    }

    public boolean equals(Object r6) {
        boolean[] r3 = a();
        if (this != r6) goto L7;
        r3[24] = true;
        return true;
    L7:
        if ((r6 instanceof Background) == true) goto L10;
        r3[25] = true;
        return false;
    L10:
        Background r7 = (Background) r6;
        if (this.f85800a == r7.f85800a) goto L15;
        r3[26] = true;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.f85801b), Float.valueOf(r7.f85801b)) == true) goto L19;
        r3[27] = true;
        return false;
    L19:
        if (Intrinsics.c(Float.valueOf(this.f85802c), Float.valueOf(r7.f85802c)) == true) goto L22;
        r3[28] = true;
        return false;
    L22:
        r3[29] = true;
        return true;
    }

    public int hashCode() {
        boolean[] r3 = a();
        int r4 = (((Integer.hashCode(this.f85800a) * 31) + Float.hashCode(this.f85801b)) * 31) + Float.hashCode(this.f85802c);
        r3[23] = true;
        return r4;
    }

    public String toString() {
        boolean[] r3 = a();
        String r4 = "Background(color=" + this.f85800a + ", cornerRadius=" + this.f85801b + ", alpha=" + this.f85802c + ')';
        r3[22] = true;
        return r4;
    }

    public /* synthetic */ Background(int r4, float r5, float r6, int r7, DefaultConstructorMarker r8) {
        boolean[] r9 = a();
        if ((r7 & 1) != 0) goto L5;
        r9[1] = true;
    L7:
        if ((r7 & 2) != 0) goto L9;
        r9[3] = true;
    L11:
        if ((r7 & 4) != 0) goto L13;
        r9[5] = true;
    L14:
        this(r4, r5, r6);
        r9[7] = true;
        return;
    L13:
        r6 = ((r4 >> 24) & 255) / 255.0f;
        r9[6] = true;
        goto L14
    L9:
        r9[4] = true;
        r5 = 0.0f;
        goto L11
    L5:
        r9[2] = true;
        r4 = 0;
        goto L7
    }
}
