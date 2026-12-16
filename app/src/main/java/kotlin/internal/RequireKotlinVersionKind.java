package kotlin.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/internal/RequireKotlinVersionKind;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum RequireKotlinVersionKind extends Enum<RequireKotlinVersionKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RequireKotlinVersionKind f86429a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RequireKotlinVersionKind f86430b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RequireKotlinVersionKind f86431c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ RequireKotlinVersionKind[] f86432d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86433e = null;

    static {
        f86429a = new RequireKotlinVersionKind("LANGUAGE_VERSION", 0);
        f86430b = new RequireKotlinVersionKind("COMPILER_VERSION", 1);
        f86431c = new RequireKotlinVersionKind("API_VERSION", 2);
        RequireKotlinVersionKind[] r3 = d();
        f86432d = r3;
        f86433e = EnumEntriesKt.a(r3);
    }

    private RequireKotlinVersionKind(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ RequireKotlinVersionKind[] d() {
        return new RequireKotlinVersionKind[]{f86429a, f86430b, f86431c};
    }

    public static RequireKotlinVersionKind valueOf(String r3) {
        return (RequireKotlinVersionKind) Enum.valueOf(RequireKotlinVersionKind.class, r3);
    }

    public static RequireKotlinVersionKind[] values() {
        return (RequireKotlinVersionKind[]) f86432d.clone();
    }
}
