package kotlin.coroutines.intrinsics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/coroutines/intrinsics/CoroutineSingletons;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@PublishedApi
public final enum CoroutineSingletons extends Enum<CoroutineSingletons> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineSingletons f86395a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CoroutineSingletons f86396b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CoroutineSingletons f86397c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ CoroutineSingletons[] f86398d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86399e = null;

    static {
        f86395a = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);
        f86396b = new CoroutineSingletons("UNDECIDED", 1);
        f86397c = new CoroutineSingletons("RESUMED", 2);
        CoroutineSingletons[] r3 = d();
        f86398d = r3;
        f86399e = EnumEntriesKt.a(r3);
    }

    private CoroutineSingletons(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CoroutineSingletons[] d() {
        return new CoroutineSingletons[]{f86395a, f86396b, f86397c};
    }

    public static CoroutineSingletons valueOf(String r3) {
        return (CoroutineSingletons) Enum.valueOf(CoroutineSingletons.class, r3);
    }

    public static CoroutineSingletons[] values() {
        return (CoroutineSingletons[]) f86398d.clone();
    }
}
