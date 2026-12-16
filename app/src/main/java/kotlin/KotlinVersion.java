package kotlin;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017¨\u0006 "}, d2 = {"Lkotlin/KotlinVersion;", "", "", "major", "minor", "patch", "<init>", "(III)V", "(II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(III)I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "(Lkotlin/KotlinVersion;)I", "I", "getMajor", "getMinor", "c", "getPatch", "d", "version", "e", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KotlinVersion implements Comparable<KotlinVersion> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f86109e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KotlinVersion f86110f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f86114d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/KotlinVersion$Companion;", "", "<init>", "()V", "MAX_COMPONENT_VALUE", "", "CURRENT", "Lkotlin/KotlinVersion;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86109e = new Companion(null);
        f86110f = KotlinVersionCurrentValue.a();
    }

    public KotlinVersion(int r3, int r4, int r5) {
        this.f86111a = r3;
        this.f86112b = r4;
        this.f86113c = r5;
        this.f86114d = b(r3, r4, r5);
    }

    private final int b(int r3, int r4, int r5) {
        if (r3 < 0) goto L12;
        if (r3 >= 256) goto L12;
        if (r4 < 0) goto L12;
        if (r4 >= 256) goto L12;
        if (r5 < 0) goto L12;
        if (r5 >= 256) goto L12;
        return ((r3 << 16) + (r4 << 8)) + r5;
    L12:
        throw new IllegalArgumentException(("Version components are out of range: " + r3 + '.' + r4 + '.' + r5).toString());
    }

    public int a(KotlinVersion r3) {
        Intrinsics.h(r3, "other");
        return this.f86114d - r3.f86114d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(KotlinVersion r3) {
        return a(r3);
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof KotlinVersion) == false) goto L8;
        KotlinVersion r5 = (KotlinVersion) r4;
    L10:
        if (r5 != null) goto L13;
        return false;
    L13:
        if (this.f86114d != r5.f86114d) goto L15;
        return true;
    L15:
        return false;
    L8:
        r5 = null;
        goto L10
    }

    public int hashCode() {
        return this.f86114d;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f86111a);
        r3.append('.');
        r3.append(this.f86112b);
        r3.append('.');
        r3.append(this.f86113c);
        return r3.toString();
    }

    public KotlinVersion(int r3, int r4) {
        this(r3, r4, 0);
    }
}
