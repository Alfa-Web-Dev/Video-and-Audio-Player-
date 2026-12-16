package kotlin.contracts;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.internal.ContractsDsl;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@ContractsDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/contracts/InvocationKind;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalContracts
public final enum InvocationKind extends Enum<InvocationKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InvocationKind f86374a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InvocationKind f86375b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InvocationKind f86376c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final InvocationKind f86377d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ InvocationKind[] f86378e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86379f = null;

    static {
        f86374a = new InvocationKind("AT_MOST_ONCE", 0);
        f86375b = new InvocationKind("AT_LEAST_ONCE", 1);
        f86376c = new InvocationKind("EXACTLY_ONCE", 2);
        f86377d = new InvocationKind("UNKNOWN", 3);
        InvocationKind[] r3 = d();
        f86378e = r3;
        f86379f = EnumEntriesKt.a(r3);
    }

    private InvocationKind(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ InvocationKind[] d() {
        return new InvocationKind[]{f86374a, f86375b, f86376c, f86377d};
    }

    public static InvocationKind valueOf(String r3) {
        return (InvocationKind) Enum.valueOf(InvocationKind.class, r3);
    }

    public static InvocationKind[] values() {
        return (InvocationKind[]) f86378e.clone();
    }
}
