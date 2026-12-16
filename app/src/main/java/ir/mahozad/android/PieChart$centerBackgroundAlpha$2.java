package ir.mahozad.android;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class PieChart$centerBackgroundAlpha$2 extends Lambda implements Function1<Float, Float> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PieChart$centerBackgroundAlpha$2 f85522i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85523j;

    static {
        boolean[] r3 = d();
        f85522i = new PieChart$centerBackgroundAlpha$2();
        r3[3] = true;
    }

    PieChart$centerBackgroundAlpha$2() {
        boolean[] r3 = d();
        super(1);
        r3[0] = true;
    }

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85523j;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(839252101663126697L, "ir/mahozad/android/PieChart$centerBackgroundAlpha$2", 4);
        f85523j = r4;
        return r4;
    L6:
        return r3;
    }

    public final float g(float r4) {
        boolean[] r3 = d();
        float r5 = RangesKt.k(r4, 0.0f, 1.0f);
        r3[1] = true;
        return r5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r4) {
        boolean[] r3 = d();
        Float r5 = Float.valueOf(g(((Number) r4).floatValue()));
        r3[2] = true;
        return r5;
    }
}
