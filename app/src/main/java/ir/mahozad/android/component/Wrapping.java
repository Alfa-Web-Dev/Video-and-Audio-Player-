package ir.mahozad.android.component;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lir/mahozad/android/component/Wrapping;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final enum Wrapping extends Enum<Wrapping> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Wrapping f85936a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Wrapping f85937b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Wrapping f85938c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Wrapping f85939d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ Wrapping[] f85940e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85941f;

    static {
        boolean[] r3 = d();
        f85936a = new Wrapping("WRAP", 0);
        f85937b = new Wrapping("CLIP", 1);
        f85938c = new Wrapping("SCROLL", 2);
        f85939d = new Wrapping("PAGINATE", 3);
        f85940e = h();
        r3[4] = true;
    }

    private Wrapping(String r3, int r4) {
        boolean[] r5 = d();
        super(r3, r4);
        r5[0] = true;
    }

    private static /* synthetic */ boolean[] d() {
        boolean[] r3 = f85941f;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-4539206754780456995L, "ir/mahozad/android/component/Wrapping", 5);
        f85941f = r4;
        return r4;
    L6:
        return r3;
    }

    private static final /* synthetic */ Wrapping[] h() {
        boolean[] r3 = d();
        Wrapping[] r4 = {f85936a, f85937b, f85938c, f85939d};
        r3[3] = true;
        return r4;
    }

    public static Wrapping valueOf(String r3) {
        boolean[] r4 = d();
        Wrapping r5 = (Wrapping) Enum.valueOf(Wrapping.class, r3);
        r4[2] = true;
        return r5;
    }

    public static Wrapping[] values() {
        boolean[] r3 = d();
        Wrapping[] r4 = (Wrapping[]) f85940e.clone();
        r3[1] = true;
        return r4;
    }
}
