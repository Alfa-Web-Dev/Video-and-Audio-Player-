package ir.mahozad.android.labels;

import android.graphics.Canvas;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import ir.mahozad.android.Bounds;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lir/mahozad/android/labels/Labels;", "", "Lir/mahozad/android/Bounds;", "availableBounds", "", "Lir/mahozad/android/labels/SliceProperties;", "slicesProperties", "Lir/mahozad/android/labels/LabelProperties;", "labelsProperties", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lir/mahozad/android/Bounds;Ljava/util/List;Ljava/util/List;)V", "c", "()Lir/mahozad/android/Bounds;", "Landroid/graphics/Canvas;", "canvas", "", "animationFraction", "a", "(Landroid/graphics/Canvas;F)V", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Labels {
    void a(Canvas r3, float r4);

    void b(Bounds r3, List r4, List r5);

    Bounds c();
}
