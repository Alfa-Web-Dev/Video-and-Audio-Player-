package kotlin.reflect;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/KVisibility;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum KVisibility extends Enum<KVisibility> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KVisibility f86755a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KVisibility f86756b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KVisibility f86757c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KVisibility f86758d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ KVisibility[] f86759e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86760f = null;

    static {
        f86755a = new KVisibility("PUBLIC", 0);
        f86756b = new KVisibility("PROTECTED", 1);
        f86757c = new KVisibility("INTERNAL", 2);
        f86758d = new KVisibility("PRIVATE", 3);
        KVisibility[] r3 = d();
        f86759e = r3;
        f86760f = EnumEntriesKt.a(r3);
    }

    private KVisibility(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ KVisibility[] d() {
        return new KVisibility[]{f86755a, f86756b, f86757c, f86758d};
    }

    public static KVisibility valueOf(String r3) {
        return (KVisibility) Enum.valueOf(KVisibility.class, r3);
    }

    public static KVisibility[] values() {
        return (KVisibility[]) f86759e.clone();
    }
}
