package ir.mahozad.android.component;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lir/mahozad/android/component/LayoutDirection;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final enum LayoutDirection extends Enum<LayoutDirection> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LayoutDirection f85856a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LayoutDirection f85857b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LayoutDirection f85858c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ LayoutDirection[] f85859d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85860e;

    static {
        boolean[] r3 = d();
        f85856a = new LayoutDirection("VERTICAL", 0);
        f85857b = new LayoutDirection("HORIZONTAL", 1);
        f85858c = new LayoutDirection("LAYERED", 2);
        f85859d = h();
        r3[4] = true;
    }

    private LayoutDirection(String r3, int r4) {
        boolean[] r5 = d();
        super(r3, r4);
        r5[0] = true;
    }

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85860e;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-6288655464177721486L, "ir/mahozad/android/component/LayoutDirection", 5);
        f85860e = r4;
        return r4;
    L6:
        return r3;
    }

    private static final /* synthetic */ LayoutDirection[] h() {
        boolean[] r3 = d();
        LayoutDirection[] r4 = {f85856a, f85857b, f85858c};
        r3[3] = true;
        return r4;
    }

    public static LayoutDirection valueOf(String r3) {
        boolean[] r4 = d();
        LayoutDirection r5 = (LayoutDirection) Enum.valueOf(LayoutDirection.class, r3);
        r4[2] = true;
        return r5;
    }

    public static LayoutDirection[] values() {
        boolean[] r3 = d();
        LayoutDirection[] r4 = (LayoutDirection[]) f85859d.clone();
        r3[1] = true;
        return r4;
    }
}
