package ir.mahozad.android.component;

import android.graphics.Canvas;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u001a"}, d2 = {"Lir/mahozad/android/component/EmptyBox;", "Lir/mahozad/android/component/Box;", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "start", "Lir/mahozad/android/component/DrawDirection;", "drawDirection", "", "c", "(FFLir/mahozad/android/component/DrawDirection;)V", "Landroid/graphics/Canvas;", "canvas", "animationFraction", "a", "(Landroid/graphics/Canvas;F)V", "F", "getWidth", "()F", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHeight", "height", "Lir/mahozad/android/component/Margins;", "Lir/mahozad/android/component/Margins;", "()Lir/mahozad/android/component/Margins;", "margins", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EmptyBox implements Box {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85834d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f85835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f85836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Margins f85837c;

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85834d;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(7323426013685354968L, "ir/mahozad/android/component/EmptyBox", 17);
        f85834d = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // ir.mahozad.android.component.Box
    public void a(Canvas r3, float r4) {
        boolean[] r5 = d();
        Intrinsics.h(r3, "canvas");
        r5[15] = true;
    }

    @Override // ir.mahozad.android.component.Box
    public Margins b() {
        boolean[] r3 = d();
        Margins r4 = this.f85837c;
        r3[12] = true;
        return r4;
    }

    @Override // ir.mahozad.android.component.Box
    public void c(float r3, float r4, DrawDirection r5) {
        boolean[] r6 = d();
        Intrinsics.h(r5, "drawDirection");
        r6[14] = true;
    }

    @Override // ir.mahozad.android.component.Box
    public float getHeight() {
        boolean[] r3 = d();
        float r4 = this.f85836b;
        r3[11] = true;
        return r4;
    }

    @Override // ir.mahozad.android.component.Box
    public float getWidth() {
        boolean[] r3 = d();
        float r4 = this.f85835a;
        r3[10] = true;
        return r4;
    }
}
