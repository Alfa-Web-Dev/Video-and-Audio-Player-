package kotlin.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lkotlin/time/TimedValue;", "T", "", "value", "Lkotlin/time/Duration;", TypedValues.TransitionType.S_DURATION, "<init>", "(Ljava/lang/Object;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "d", "J", "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental
public final class TimedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f91032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f91033b;

    public /* synthetic */ TimedValue(Object r3, long r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    public final Object a() {
        return this.f91032a;
    }

    public final long b() {
        return this.f91033b;
    }

    public final long c() {
        return this.f91033b;
    }

    public final Object d() {
        return this.f91032a;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof TimedValue) == true) goto L8;
        return false;
    L8:
        TimedValue r9 = (TimedValue) r8;
        if (Intrinsics.c(this.f91032a, r9.f91032a) == true) goto L12;
        return false;
    L12:
        if (Duration.u(this.f91033b, r9.f91033b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        Object r3 = this.f91032a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return (r4 * 31) + Duration.K(this.f91033b);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "TimedValue(value=" + this.f91032a + ", duration=" + Duration.b0(this.f91033b) + ')';
    }

    private TimedValue(Object r3, long r4) {
        this.f91032a = r3;
        this.f91033b = r4;
    }
}
