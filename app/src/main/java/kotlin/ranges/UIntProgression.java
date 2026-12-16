package kotlin.ranges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.internal.UProgressionUtilKt;
import kotlin.internal.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0017\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0014¨\u0006#"}, d2 = {"Lkotlin/ranges/UIntProgression;", "", "Lkotlin/UInt;", "start", "endInclusive", "", "step", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "iterator", "()Ljava/util/Iterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "I", "e", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "last", "c", "getStep", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UIntProgression implements Iterable<UInt>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f86719d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86722c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/UIntProgression$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86719d = new Companion(null);
    }

    public /* synthetic */ UIntProgression(int r3, int r4, int r5, DefaultConstructorMarker r6) {
        this(r3, r4, r5);
    }

    public final int e() {
        return this.f86720a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof UIntProgression) == true) goto L5;
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        UIntProgression r4 = (UIntProgression) r3;
        if (this.f86720a == r4.f86720a) goto L11;
        return false;
    L11:
        if (this.f86721b == r4.f86721b) goto L13;
        return false;
    L13:
        if (this.f86722c != r4.f86722c) goto L21;
        return true;
    L21:
        return false;
    L7:
        if (((UIntProgression) r3).isEmpty() == false) goto L8;
        return true;
    }

    public final int f() {
        return this.f86721b;
    }

    public int hashCode() {
        if (isEmpty() == false) goto L7;
        return -1;
    L7:
        return (((this.f86720a * 31) + this.f86721b) * 31) + this.f86722c;
    }

    public boolean isEmpty() {
        if (this.f86722c <= 0) goto L9;
        if (a.a(this.f86720a, this.f86721b) <= 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (a.a(this.f86720a, this.f86721b) >= 0) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<UInt> iterator() {
        return new UIntProgressionIterator(this.f86720a, this.f86721b, this.f86722c, null);
    }

    public String toString() {
        if (this.f86722c <= 0) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(UInt.f(this.f86720a));
        r3.append("..");
        r3.append(UInt.f(this.f86721b));
        r3.append(" step ");
        int r4 = this.f86722c;
    L5:
        r3.append(r4);
        return r3.toString();
    L7:
        r3 = new StringBuilder();
        r3.append(UInt.f(this.f86720a));
        r3.append(" downTo ");
        r3.append(UInt.f(this.f86721b));
        r3.append(" step ");
        r4 = -this.f86722c;
        goto L5
    }

    private UIntProgression(int r3, int r4, int r5) {
        if (r5 == 0) goto L11;
        if (r5 == Integer.MIN_VALUE) goto L9;
        this.f86720a = r3;
        this.f86721b = UProgressionUtilKt.d(r3, r4, r5);
        this.f86722c = r5;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }
}
