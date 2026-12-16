package ir.mahozad.android.component;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lir/mahozad/android/component/Alignment;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final enum Alignment extends Enum<Alignment> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Alignment f85780a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Alignment f85781b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Alignment f85782c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ Alignment[] f85783d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85784e;

    static {
        boolean[] r3 = d();
        f85780a = new Alignment("START", 0);
        f85781b = new Alignment("CENTER", 1);
        f85782c = new Alignment("END", 2);
        f85783d = h();
        r3[4] = true;
    }

    private Alignment(String r3, int r4) {
        boolean[] r5 = d();
        super(r3, r4);
        r5[0] = true;
    }

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85784e;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-8283793715652958012L, "ir/mahozad/android/component/Alignment", 5);
        f85784e = r4;
        return r4;
    L6:
        return r3;
    }

    private static final /* synthetic */ Alignment[] h() {
        boolean[] r3 = d();
        Alignment[] r4 = {f85780a, f85781b, f85782c};
        r3[3] = true;
        return r4;
    }

    public static Alignment valueOf(String r3) {
        boolean[] r4 = d();
        Alignment r5 = (Alignment) Enum.valueOf(Alignment.class, r3);
        r4[2] = true;
        return r5;
    }

    public static Alignment[] values() {
        boolean[] r3 = d();
        Alignment[] r4 = (Alignment[]) f85783d.clone();
        r3[1] = true;
        return r4;
    }
}
