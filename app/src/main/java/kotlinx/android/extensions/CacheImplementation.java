package kotlinx.android.extensions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation;", "", "<init>", "(Ljava/lang/String;I)V", "a", "Companion", "c", "d", "e", "kotlin-android-extensions-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CacheImplementation extends Enum<CacheImplementation> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f91051a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CacheImplementation f91052b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CacheImplementation f91053c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CacheImplementation f91054d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CacheImplementation f91055e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ CacheImplementation[] f91056f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f91057g = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation$Companion;", "", "<init>", "()V", "kotlin-android-extensions-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f91053c = new CacheImplementation("SPARSE_ARRAY", 0);
        CacheImplementation r3 = new CacheImplementation("HASH_MAP", 1);
        f91054d = r3;
        f91055e = new CacheImplementation("NO_CACHE", 2);
        CacheImplementation[] r4 = d();
        f91056f = r4;
        f91057g = EnumEntriesKt.a(r4);
        f91051a = new Companion(null);
        f91052b = r3;
    }

    private CacheImplementation(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CacheImplementation[] d() {
        return new CacheImplementation[]{f91053c, f91054d, f91055e};
    }

    public static CacheImplementation valueOf(String r3) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, r3);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) f91056f.clone();
    }
}
