package ir.mahozad.android;

import android.graphics.RectF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b \u0010\rR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b!\u0010\rR\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b#\u0010\r¨\u0006%"}, d2 = {"Lir/mahozad/android/Bounds;", "", "", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "<init>", "(FFFF)V", "Landroid/graphics/RectF;", "rectF", "(Landroid/graphics/RectF;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "c", "d", "e", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", CmcdData.STREAMING_FORMAT_HLS, "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", CampaignEx.JSON_KEY_AD_K, "width", "g", "height", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Bounds {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85302g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f85303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f85305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f85306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f85307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f85308f;

    public Bounds(float r3, float r4, float r5, float r6) {
        boolean[] r7 = a();
        this.f85303a = r3;
        this.f85304b = r4;
        this.f85305c = r5;
        this.f85306d = r6;
        this.f85307e = r5 - r3;
        this.f85308f = r6 - r4;
        r7[0] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85302g;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-1665852263882574635L, "ir/mahozad/android/Bounds", 32);
        f85302g = r4;
        return r4;
    L6:
        return r3;
    }

    public final float b() {
        boolean[] r3 = a();
        float r4 = this.f85303a;
        r3[9] = true;
        return r4;
    }

    public final float c() {
        boolean[] r3 = a();
        float r4 = this.f85304b;
        r3[10] = true;
        return r4;
    }

    public final float d() {
        boolean[] r3 = a();
        float r4 = this.f85305c;
        r3[11] = true;
        return r4;
    }

    public final float e() {
        boolean[] r3 = a();
        float r4 = this.f85306d;
        r3[12] = true;
        return r4;
    }

    public boolean equals(Object r6) {
        boolean[] r3 = a();
        if (this != r6) goto L7;
        r3[25] = true;
        return true;
    L7:
        if ((r6 instanceof Bounds) == true) goto L10;
        r3[26] = true;
        return false;
    L10:
        Bounds r7 = (Bounds) r6;
        if (Intrinsics.c(Float.valueOf(this.f85303a), Float.valueOf(r7.f85303a)) == true) goto L15;
        r3[27] = true;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.f85304b), Float.valueOf(r7.f85304b)) == true) goto L19;
        r3[28] = true;
        return false;
    L19:
        if (Intrinsics.c(Float.valueOf(this.f85305c), Float.valueOf(r7.f85305c)) == true) goto L23;
        r3[29] = true;
        return false;
    L23:
        if (Intrinsics.c(Float.valueOf(this.f85306d), Float.valueOf(r7.f85306d)) == true) goto L26;
        r3[30] = true;
        return false;
    L26:
        r3[31] = true;
        return true;
    }

    public final float f() {
        boolean[] r3 = a();
        float r4 = this.f85306d;
        r3[4] = true;
        return r4;
    }

    public final float g() {
        boolean[] r3 = a();
        float r4 = this.f85308f;
        r3[8] = true;
        return r4;
    }

    public final float h() {
        boolean[] r3 = a();
        float r4 = this.f85303a;
        r3[1] = true;
        return r4;
    }

    public int hashCode() {
        boolean[] r3 = a();
        int r4 = (((((Float.hashCode(this.f85303a) * 31) + Float.hashCode(this.f85304b)) * 31) + Float.hashCode(this.f85305c)) * 31) + Float.hashCode(this.f85306d);
        r3[24] = true;
        return r4;
    }

    public final float i() {
        boolean[] r3 = a();
        float r4 = this.f85305c;
        r3[3] = true;
        return r4;
    }

    public final float j() {
        boolean[] r3 = a();
        float r4 = this.f85304b;
        r3[2] = true;
        return r4;
    }

    public final float k() {
        boolean[] r3 = a();
        float r4 = this.f85307e;
        r3[7] = true;
        return r4;
    }

    public String toString() {
        boolean[] r3 = a();
        String r4 = "Bounds(left=" + this.f85303a + ", top=" + this.f85304b + ", right=" + this.f85305c + ", bottom=" + this.f85306d + ')';
        r3[23] = true;
        return r4;
    }

    public Bounds(RectF r6) {
        boolean[] r3 = a();
        Intrinsics.h(r6, "rectF");
        r3[5] = true;
        this(r6.left, r6.top, r6.right, r6.bottom);
        r3[6] = true;
    }
}
