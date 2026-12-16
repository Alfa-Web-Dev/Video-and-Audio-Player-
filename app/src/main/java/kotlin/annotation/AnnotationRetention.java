package kotlin.annotation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/annotation/AnnotationRetention;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum AnnotationRetention extends Enum<AnnotationRetention> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnnotationRetention f86167a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationRetention f86168b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationRetention f86169c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AnnotationRetention[] f86170d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86171e = null;

    static {
        f86167a = new AnnotationRetention("SOURCE", 0);
        f86168b = new AnnotationRetention("BINARY", 1);
        f86169c = new AnnotationRetention("RUNTIME", 2);
        AnnotationRetention[] r3 = d();
        f86170d = r3;
        f86171e = EnumEntriesKt.a(r3);
    }

    private AnnotationRetention(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ AnnotationRetention[] d() {
        return new AnnotationRetention[]{f86167a, f86168b, f86169c};
    }

    public static AnnotationRetention valueOf(String r3) {
        return (AnnotationRetention) Enum.valueOf(AnnotationRetention.class, r3);
    }

    public static AnnotationRetention[] values() {
        return (AnnotationRetention[]) f86170d.clone();
    }
}
