package ir.mahozad.android;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
final /* synthetic */ class PieChart$startAngle$2 extends FunctionReferenceImpl implements Function1<Integer, Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PieChart$startAngle$2 f85726b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85727c;

    static {
        boolean[] r3 = i();
        f85726b = new PieChart$startAngle$2();
        r3[3] = true;
    }

    PieChart$startAngle$2() {
        boolean[] r3 = i();
        super(1, SizeUtilKt.class, "normalizeAngle", "normalizeAngle(I)I", 1);
        r3[0] = true;
    }

    private static /* synthetic */ boolean[] i() {
        boolean[] r3 = f85727c;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-3820184662167244396L, "ir/mahozad/android/PieChart$startAngle$2", 4);
        f85727c = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r4) {
        boolean[] r3 = i();
        Integer r5 = Integer.valueOf(s(((Number) r4).intValue()));
        r3[2] = true;
        return r5;
    }

    public final int s(int r3) {
        boolean[] r4 = i();
        int r5 = SizeUtilKt.E(r3);
        r4[1] = true;
        return r5;
    }
}
