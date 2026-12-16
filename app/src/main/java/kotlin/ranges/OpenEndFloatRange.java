package kotlin.ranges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0018"}, d2 = {"Lkotlin/ranges/OpenEndFloatRange;", "Lkotlin/ranges/OpenEndRange;", "", "", "c", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "F", "_start", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "_endExclusive", "()Ljava/lang/Float;", "start", "endExclusive", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class OpenEndFloatRange implements OpenEndRange<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f86717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f86718b;

    public Float a() {
        return Float.valueOf(this.f86718b);
    }

    public Float b() {
        return Float.valueOf(this.f86717a);
    }

    public boolean c() {
        if (this.f86717a < this.f86718b) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable d() {
        return a();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof OpenEndFloatRange) == true) goto L5;
        return false;
    L5:
        if (c() == true) goto L7;
    L8:
        OpenEndFloatRange r4 = (OpenEndFloatRange) r3;
        if (this.f86717a == r4.f86717a) goto L11;
        return false;
    L11:
        if (this.f86718b != r4.f86718b) goto L18;
        return true;
    L18:
        return false;
    L7:
        if (((OpenEndFloatRange) r3).c() == false) goto L8;
        return true;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return b();
    }

    public int hashCode() {
        if (c() == false) goto L7;
        return -1;
    L7:
        return (Float.hashCode(this.f86717a) * 31) + Float.hashCode(this.f86718b);
    }

    public String toString() {
        return this.f86717a + "..<" + this.f86718b;
    }
}
