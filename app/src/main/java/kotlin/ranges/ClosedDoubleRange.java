package kotlin.ranges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/ClosedDoubleRange;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "e", "(DD)Z", "value", "(D)Z", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "D", "_start", "_endInclusive", "d", "()Ljava/lang/Double;", "start", "c", "endInclusive", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class ClosedDoubleRange implements ClosedFloatingPointRange<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f86687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f86688b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedFloatingPointRange
    public /* bridge */ /* synthetic */ boolean a(Comparable r3, Comparable r4) {
        return e(((Number) r3).doubleValue(), ((Number) r4).doubleValue());
    }

    public boolean b(double r3) {
        if (r3 >= this.f86687a) goto L5;
        return false;
    L5:
        if (r3 > this.f86688b) goto L10;
        return true;
    L10:
        return false;
    }

    public Double c() {
        return Double.valueOf(this.f86688b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedFloatingPointRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable r3) {
        return b(((Number) r3).doubleValue());
    }

    public Double d() {
        return Double.valueOf(this.f86687a);
    }

    public boolean e(double r3, double r4) {
        if (r3 > r4) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof ClosedDoubleRange) == true) goto L5;
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        ClosedDoubleRange r6 = (ClosedDoubleRange) r5;
        if (this.f86687a == r6.f86687a) goto L11;
        return false;
    L11:
        if (this.f86688b != r6.f86688b) goto L18;
        return true;
    L18:
        return false;
    L7:
        if (((ClosedDoubleRange) r5).isEmpty() == false) goto L8;
        return true;
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return c();
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return d();
    }

    public int hashCode() {
        if (isEmpty() == false) goto L7;
        return -1;
    L7:
        return (Double.hashCode(this.f86687a) * 31) + Double.hashCode(this.f86688b);
    }

    @Override // kotlin.ranges.ClosedFloatingPointRange, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
        if (this.f86687a <= this.f86688b) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return this.f86687a + ".." + this.f86688b;
    }
}
