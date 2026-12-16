package kotlin.time;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0001\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H$¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0013"}, d2 = {"Lkotlin/time/AbstractLongTimeSource;", "Lkotlin/time/TimeSource$WithComparableMarks;", "", "c", "()J", "f", "Lkotlin/time/ComparableTimeMark;", "a", "()Lkotlin/time/ComparableTimeMark;", "Lkotlin/time/DurationUnit;", "Lkotlin/time/DurationUnit;", "d", "()Lkotlin/time/DurationUnit;", "unit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "e", "zero", "LongTimeMark", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DurationUnit f90985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f90986b;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lkotlin/time/AbstractLongTimeSource$LongTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "startedAt", "Lkotlin/time/AbstractLongTimeSource;", "timeSource", "Lkotlin/time/Duration;", "offset", "<init>", "(JLkotlin/time/AbstractLongTimeSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "d", "()J", "other", "g", "(Lkotlin/time/ComparableTimeMark;)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/time/AbstractLongTimeSource;", "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    private static final class LongTimeMark implements ComparableTimeMark {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f90987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractLongTimeSource f90988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f90989c;

        public /* synthetic */ LongTimeMark(long r3, AbstractLongTimeSource r4, long r5, DefaultConstructorMarker r6) {
            this(r3, r4, r5);
        }

        public int a(ComparableTimeMark r3) {
            return ComparableTimeMark.DefaultImpls.a(this, r3);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(ComparableTimeMark r3) {
            return a(r3);
        }

        @Override // kotlin.time.TimeMark
        public long d() {
            return Duration.S(LongSaturatedMathKt.g(AbstractLongTimeSource.b(this.f90988b), this.f90987a, this.f90988b.d()), this.f90989c);
        }

        public boolean equals(Object r5) {
            if ((r5 instanceof LongTimeMark) == true) goto L5;
            return false;
        L5:
            if (Intrinsics.c(this.f90988b, ((LongTimeMark) r5).f90988b) == true) goto L7;
            return false;
        L7:
            if (Duration.u(g((ComparableTimeMark) r5), Duration.f90994b.c()) == false) goto L13;
            return true;
        L13:
            return false;
        }

        @Override // kotlin.time.ComparableTimeMark
        public long g(ComparableTimeMark r7) {
            Intrinsics.h(r7, "other");
            if ((r7 instanceof LongTimeMark) == false) goto L9;
            LongTimeMark r3 = (LongTimeMark) r7;
            if (Intrinsics.c(this.f90988b, r3.f90988b) == false) goto L9;
            return Duration.T(LongSaturatedMathKt.g(this.f90987a, r3.f90987a, this.f90988b.d()), Duration.S(this.f90989c, r3.f90989c));
        L9:
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + r7);
        }

        public int hashCode() {
            return (Duration.K(this.f90989c) * 37) + Long.hashCode(this.f90987a);
        }

        public String toString() {
            return "LongTimeMark(" + this.f90987a + DurationUnitKt__DurationUnitKt.f(this.f90988b.d()) + " + " + Duration.b0(this.f90989c) + ", " + this.f90988b + ')';
        }

        private LongTimeMark(long r3, AbstractLongTimeSource r4, long r5) {
            Intrinsics.h(r4, "timeSource");
            this.f90987a = r3;
            this.f90988b = r4;
            this.f90989c = r5;
        }
    }

    public static final /* synthetic */ long b(AbstractLongTimeSource r3) {
        return r3.c();
    }

    private final long c() {
        return f() - e();
    }

    private final long e() {
        return ((Number) this.f90986b.getValue()).longValue();
    }

    @Override // kotlin.time.TimeSource.WithComparableMarks
    public ComparableTimeMark a() {
        return new LongTimeMark(c(), this, Duration.f90994b.c(), null);
    }

    protected final DurationUnit d() {
        return this.f90985a;
    }

    protected abstract long f();
}
