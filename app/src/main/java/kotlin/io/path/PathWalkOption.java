package kotlin.io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/io/path/PathWalkOption;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental
public final enum PathWalkOption extends Enum<PathWalkOption> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathWalkOption f86569a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PathWalkOption f86570b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PathWalkOption f86571c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ PathWalkOption[] f86572d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86573e = null;

    static {
        f86569a = new PathWalkOption("INCLUDE_DIRECTORIES", 0);
        f86570b = new PathWalkOption("BREADTH_FIRST", 1);
        f86571c = new PathWalkOption("FOLLOW_LINKS", 2);
        PathWalkOption[] r3 = d();
        f86572d = r3;
        f86573e = EnumEntriesKt.a(r3);
    }

    private PathWalkOption(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ PathWalkOption[] d() {
        return new PathWalkOption[]{f86569a, f86570b, f86571c};
    }

    public static PathWalkOption valueOf(String r3) {
        return (PathWalkOption) Enum.valueOf(PathWalkOption.class, r3);
    }

    public static PathWalkOption[] values() {
        return (PathWalkOption[]) f86572d.clone();
    }
}
