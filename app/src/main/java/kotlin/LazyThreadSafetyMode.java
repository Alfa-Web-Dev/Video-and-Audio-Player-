package kotlin;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/LazyThreadSafetyMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum LazyThreadSafetyMode extends Enum<LazyThreadSafetyMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LazyThreadSafetyMode f86117a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LazyThreadSafetyMode f86118b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LazyThreadSafetyMode f86119c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ LazyThreadSafetyMode[] f86120d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86121e = null;

    static {
        f86117a = new LazyThreadSafetyMode("SYNCHRONIZED", 0);
        f86118b = new LazyThreadSafetyMode("PUBLICATION", 1);
        f86119c = new LazyThreadSafetyMode(ListAdTypeShortCode.NONE, 2);
        LazyThreadSafetyMode[] r3 = d();
        f86120d = r3;
        f86121e = EnumEntriesKt.a(r3);
    }

    private LazyThreadSafetyMode(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ LazyThreadSafetyMode[] d() {
        return new LazyThreadSafetyMode[]{f86117a, f86118b, f86119c};
    }

    public static LazyThreadSafetyMode valueOf(String r3) {
        return (LazyThreadSafetyMode) Enum.valueOf(LazyThreadSafetyMode.class, r3);
    }

    public static LazyThreadSafetyMode[] values() {
        return (LazyThreadSafetyMode[]) f86120d.clone();
    }
}
