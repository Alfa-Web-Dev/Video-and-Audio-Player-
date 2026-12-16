package ir.mahozad.android;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lir/mahozad/android/StringResource;", "Lir/mahozad/android/PropertyResource;", "", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)Ljava/lang/String;", "Lkotlin/reflect/KMutableProperty0;", "c", "Lkotlin/reflect/KMutableProperty0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/reflect/KMutableProperty0;", "mainProperty", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StringResource extends PropertyResource<String> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85775d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KMutableProperty0 f85776c;

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85775d;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(891820737256284964L, "ir/mahozad/android/StringResource", 6);
        f85775d = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // ir.mahozad.android.PropertyResource
    protected KMutableProperty0 b() {
        boolean[] r3 = a();
        KMutableProperty0 r4 = this.f85776c;
        r3[2] = true;
        return r4;
    }

    @Override // ir.mahozad.android.PropertyResource
    public /* bridge */ /* synthetic */ Object e(Context r4) {
        boolean[] r3 = a();
        String r5 = g(r4);
        r3[5] = true;
        return r5;
    }

    public String g(Context r4) {
        boolean[] r3 = a();
        Intrinsics.h(r4, "context");
        r3[3] = true;
        String r5 = r4.getResources().getString(c());
        Intrinsics.g(r5, "context.resources.getString(resId)");
        r3[4] = true;
        return r5;
    }
}
