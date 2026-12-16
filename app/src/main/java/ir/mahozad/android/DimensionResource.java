package ir.mahozad.android;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import ir.mahozad.android.unit.Dimension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lir/mahozad/android/DimensionResource;", "Lir/mahozad/android/PropertyResource;", "Lir/mahozad/android/unit/Dimension;", "Landroid/content/Context;", "context", "Lir/mahozad/android/unit/Dimension$PX;", "g", "(Landroid/content/Context;)Lir/mahozad/android/unit/Dimension$PX;", "Lkotlin/reflect/KMutableProperty0;", "c", "Lkotlin/reflect/KMutableProperty0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/reflect/KMutableProperty0;", "mainProperty", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DimensionResource extends PropertyResource<Dimension> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85324d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KMutableProperty0 f85325c;

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85324d;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(3491048561134718243L, "ir/mahozad/android/DimensionResource", 6);
        f85324d = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // ir.mahozad.android.PropertyResource
    protected KMutableProperty0 b() {
        boolean[] r3 = a();
        KMutableProperty0 r4 = this.f85325c;
        r3[2] = true;
        return r4;
    }

    @Override // ir.mahozad.android.PropertyResource
    public /* bridge */ /* synthetic */ Object e(Context r4) {
        boolean[] r3 = a();
        Dimension.PX r5 = g(r4);
        r3[5] = true;
        return r5;
    }

    public Dimension.PX g(Context r5) {
        boolean[] r3 = a();
        Intrinsics.h(r5, "context");
        r3[3] = true;
        Dimension.PX r4 = new Dimension.PX(r5.getResources().getDimension(c()));
        r3[4] = true;
        return r4;
    }
}
