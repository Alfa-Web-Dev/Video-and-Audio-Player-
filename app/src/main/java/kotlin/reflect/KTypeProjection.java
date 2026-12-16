package kotlin.reflect;

import androidx.webkit.ProxyConfig;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001b"}, d2 = {"Lkotlin/reflect/KTypeProjection;", "", "Lkotlin/reflect/KVariance;", "variance", "Lkotlin/reflect/KType;", "type", "<init>", "(Lkotlin/reflect/KVariance;Lkotlin/reflect/KType;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "()Lkotlin/reflect/KVariance;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/reflect/KType;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/reflect/KVariance;", "d", "Lkotlin/reflect/KType;", "c", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTypeProjection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f86745c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KTypeProjection f86746d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KVariance f86747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KType f86748b;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bR\u0011\u0010\r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/KTypeProjection$Companion;", "", "<init>", "()V", "Lkotlin/reflect/KType;", "type", "Lkotlin/reflect/KTypeProjection;", "d", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KTypeProjection;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "()Lkotlin/reflect/KTypeProjection;", "STAR", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final KTypeProjection a(KType r3) {
            Intrinsics.h(r3, "type");
            return new KTypeProjection(KVariance.f86751b, r3);
        }

        public final KTypeProjection b(KType r3) {
            Intrinsics.h(r3, "type");
            return new KTypeProjection(KVariance.f86752c, r3);
        }

        public final KTypeProjection c() {
            return KTypeProjection.f86746d;
        }

        public final KTypeProjection d(KType r3) {
            Intrinsics.h(r3, "type");
            return new KTypeProjection(KVariance.f86750a, r3);
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86749a = null;

        static {
            int[] r3 = new int[KVariance.values().length];
            r3[KVariance.f86750a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[KVariance.f86751b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[KVariance.f86752c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f86749a = r3;
        }
    }

    static {
        f86745c = new Companion(null);
        f86746d = new KTypeProjection(null, null);
    }

    public KTypeProjection(KVariance r4, KType r5) {
        this.f86747a = r4;
        this.f86748b = r5;
        boolean r3 = false;
        if (r4 != null) goto L5;
        boolean r6 = true;
    L6:
        if (r5 != null) goto L8;
        r3 = true;
    L8:
        if (r6 != r3) goto L10;
        return;
    L10:
        if (r4 != null) goto L12;
        String r7 = "Star projection must have no type specified.";
    L14:
        throw new IllegalArgumentException(r7.toString());
    L12:
        r7 = "The projection variance " + r4 + " requires type to be specified.";
        goto L14
    L5:
        r6 = false;
        goto L6
    }

    public final KVariance a() {
        return this.f86747a;
    }

    public final KType b() {
        return this.f86748b;
    }

    public final KType c() {
        return this.f86748b;
    }

    public final KVariance d() {
        return this.f86747a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KTypeProjection) == true) goto L8;
        return false;
    L8:
        KTypeProjection r6 = (KTypeProjection) r5;
        if (this.f86747a == r6.f86747a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f86748b, r6.f86748b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        KVariance r3 = this.f86747a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        KType r7 = this.f86748b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        KVariance r3 = this.f86747a;
        if (r3 != null) goto L5;
        int r4 = -1;
    L6:
        if (r4 != (-1)) goto L8;
        return ProxyConfig.MATCH_ALL_SCHEMES;
    L8:
        if (r4 == 1) goto L20;
        if (r4 == 2) goto L18;
        if (r4 != 3) goto L16;
        return "out " + this.f86748b;
    L16:
        throw new NoWhenBranchMatchedException();
    L18:
        return "in " + this.f86748b;
    L20:
        return String.valueOf(this.f86748b);
    L5:
        r4 = WhenMappings.f86749a[r3.ordinal()];
        goto L6
    }
}
