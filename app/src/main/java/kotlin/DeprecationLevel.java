package kotlin;

import com.google.android.gms.cast.MediaError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/DeprecationLevel;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum DeprecationLevel extends Enum<DeprecationLevel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeprecationLevel f86103a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DeprecationLevel f86104b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DeprecationLevel f86105c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DeprecationLevel[] f86106d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86107e = null;

    static {
        f86103a = new DeprecationLevel("WARNING", 0);
        f86104b = new DeprecationLevel(MediaError.ERROR_TYPE_ERROR, 1);
        f86105c = new DeprecationLevel("HIDDEN", 2);
        DeprecationLevel[] r3 = d();
        f86106d = r3;
        f86107e = EnumEntriesKt.a(r3);
    }

    private DeprecationLevel(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ DeprecationLevel[] d() {
        return new DeprecationLevel[]{f86103a, f86104b, f86105c};
    }

    public static DeprecationLevel valueOf(String r3) {
        return (DeprecationLevel) Enum.valueOf(DeprecationLevel.class, r3);
    }

    public static DeprecationLevel[] values() {
        return (DeprecationLevel[]) f86106d.clone();
    }
}
