package ir.mahozad.android.component;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lir/mahozad/android/component/DrawDirection;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final enum DrawDirection extends Enum<DrawDirection> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DrawDirection f85830a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DrawDirection f85831b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ DrawDirection[] f85832c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85833d;

    static {
        boolean[] r3 = d();
        f85830a = new DrawDirection("RTL", 0);
        f85831b = new DrawDirection("LTR", 1);
        f85832c = h();
        r3[4] = true;
    }

    private DrawDirection(String r3, int r4) {
        boolean[] r5 = d();
        super(r3, r4);
        r5[0] = true;
    }

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85833d;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(5582542822172821435L, "ir/mahozad/android/component/DrawDirection", 5);
        f85833d = r4;
        return r4;
    L6:
        return r3;
    }

    private static final /* synthetic */ DrawDirection[] h() {
        boolean[] r3 = d();
        DrawDirection[] r4 = {f85830a, f85831b};
        r3[3] = true;
        return r4;
    }

    public static DrawDirection valueOf(String r3) {
        boolean[] r4 = d();
        DrawDirection r5 = (DrawDirection) Enum.valueOf(DrawDirection.class, r3);
        r4[2] = true;
        return r5;
    }

    public static DrawDirection[] values() {
        boolean[] r3 = d();
        DrawDirection[] r4 = (DrawDirection[]) f85832c.clone();
        r3[1] = true;
        return r4;
    }
}
