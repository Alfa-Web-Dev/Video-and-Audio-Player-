package ir.mahozad.android.component;

import android.graphics.Canvas;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lir/mahozad/android/component/Box;", "", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "start", "Lir/mahozad/android/component/DrawDirection;", "drawDirection", "", "c", "(FFLir/mahozad/android/component/DrawDirection;)V", "Landroid/graphics/Canvas;", "canvas", "animationFraction", "a", "(Landroid/graphics/Canvas;F)V", "getWidth", "()F", "width", "getHeight", "height", "Lir/mahozad/android/component/Margins;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lir/mahozad/android/component/Margins;", "margins", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Box {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static transient /* synthetic */ boolean[] f85810a;

        private static /* synthetic */ boolean[] a() {
            boolean[] r3 = f85810a;
            if (r3 != null) goto L6;
            boolean[] r4 = Offline.a(5874396177728227590L, "ir/mahozad/android/component/Box$DefaultImpls", 4);
            f85810a = r4;
            return r4;
        L6:
            return r3;
        }

        public static /* synthetic */ void b(Box r3, Canvas r4, float r5, int r6, Object r7) {
            boolean[] r8 = a();
            if (r7 == null) goto L5;
            UnsupportedOperationException r9 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw");
            r8[0] = true;
            throw r9;
        L5:
            if ((r6 & 2) != 0) goto L7;
            r8[1] = true;
        L8:
            r3.a(r4, r5);
            r8[3] = true;
            return;
        L7:
            r8[2] = true;
            r5 = 1.0f;
            goto L8
        }
    }

    void a(Canvas r3, float r4);

    Margins b();

    void c(float r3, float r4, DrawDirection r5);

    float getHeight();

    float getWidth();
}
