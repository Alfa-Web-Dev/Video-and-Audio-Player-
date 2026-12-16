package ir.mahozad.android;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lir/mahozad/android/PropertyResource;", "T", "", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)Ljava/lang/Object;", "Lir/mahozad/android/PieChart;", "chart", "Lkotlin/reflect/KProperty;", "property", "", "d", "(Lir/mahozad/android/PieChart;Lkotlin/reflect/KProperty;)I", "newResId", "", "f", "(Lir/mahozad/android/PieChart;Lkotlin/reflect/KProperty;I)V", "a", "I", "c", "()I", "setResId", "(I)V", "resId", "Lkotlin/reflect/KMutableProperty0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/reflect/KMutableProperty0;", "mainProperty", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class PropertyResource<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85761b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85762a;

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85761b;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(2891446560284722694L, "ir/mahozad/android/PropertyResource", 10);
        f85761b = r4;
        return r4;
    L6:
        return r3;
    }

    protected abstract KMutableProperty0 b();

    protected final int c() {
        boolean[] r3 = a();
        int r4 = this.f85762a;
        r3[4] = true;
        return r4;
    }

    public final int d(PieChart r3, KProperty r4) {
        boolean[] r5 = a();
        Intrinsics.h(r3, "chart");
        Intrinsics.h(r4, "property");
        int r6 = this.f85762a;
        r5[6] = true;
        return r6;
    }

    public abstract Object e(Context r3);

    public final void f(PieChart r3, KProperty r4, int r5) {
        boolean[] r6 = a();
        Intrinsics.h(r3, "chart");
        Intrinsics.h(r4, "property");
        this.f85762a = r5;
        r6[7] = true;
        KMutableProperty0 r7 = b();
        Context r8 = r3.getContext();
        Intrinsics.g(r8, "chart.context");
        r7.set(e(r8));
        r6[8] = true;
    }
}
