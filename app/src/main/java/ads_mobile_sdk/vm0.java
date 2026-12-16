package ads_mobile_sdk;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import com.google.gson.JsonObject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class vm0 implements v14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f16971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qm0 f16972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final iz0 f16973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JsonObject f16976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s24 f16977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PointF f16978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PointF f16979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public sm0 f16980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Job f16982l;

    public vm0(Context r3, CoroutineScope r4, qm0 r5, iz0 r6, String r7, String r8, JsonObject r9, s24 r10) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "backgroundScope");
        Intrinsics.h(r5, "debugDialogManager");
        Intrinsics.h(r6, "flags");
        Intrinsics.h(r10, "traceMetaSet");
        this.f16971a = r4;
        this.f16972b = r5;
        this.f16973c = r6;
        this.f16974d = r7;
        this.f16975e = r8;
        this.f16976f = r9;
        this.f16977g = r10;
        this.f16978h = new PointF(-1.0f, -1.0f);
        this.f16979i = new PointF(-1.0f, -1.0f);
        this.f16980j = sm0.f14608d;
        this.f16981k = ViewConfiguration.get(r3).getScaledTouchSlop();
    }

    public static final Object a(vm0 r7, Continuation r8) {
        r7.getClass();
        if ((r8 instanceof um0) == false) goto L8;
        um0 r3 = (um0) r8;
        int r4 = r3.f16197d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L8;
        r3.f16197d = r4 - Integer.MIN_VALUE;
    L7:
        um0 r6 = r3;
        Object r9 = r6.f16195b;
        Object r5 = IntrinsicsKt.g();
        int r10 = r6.f16197d;
        if (r10 == 0) goto L17;
        if (r10 == 1) goto L16;
        if (r10 != 2) goto L15;
        ResultKt.b(r9);
    L24:
        return Unit.f86163a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r7 = r6.f16194a;
        ResultKt.b(r9);
    L20:
        r7.f16980j = sm0.f14607c;
        qm0 r11 = r7.f16972b;
        String r12 = r7.f16974d;
        String r13 = r7.f16975e;
        JsonObject r14 = r7.f16976f;
        s24 r15 = r7.f16977g;
        r6.f16194a = null;
        r6.f16197d = 2;
        r11.getClass();
        if (qm0.a(r11, r12, r13, r14, r15, r6) != r5) goto L24;
    L22:
        return r5;
    L17:
        ResultKt.b(r9);
        iz0 r16 = r7.f16973c;
        r16.getClass();
        Duration.Companion r17 = Duration.f90994b;
        long r18 = ((Duration) r16.a("gads:debug_hold_gesture:time_millis", ar2.a(2, DurationUnit.f91004e, "gads:debug_hold_gesture:time_millis", "key"), ys.f19313j)).d0();
        r6.f16194a = r7;
        r6.f16197d = 1;
        if (DelayKt.c(r18, r6) != r5) goto L20;
    L8:
        r3 = new um0(r7, r8);
        goto L7
    }

    public final boolean a(float r3, float r4, float r5, float r6) {
        if (Math.abs(this.f16978h.x - r3) < this.f16981k) goto L5;
        return false;
    L5:
        if (Math.abs(this.f16978h.y - r4) < this.f16981k) goto L7;
        return false;
    L7:
        if (Math.abs(this.f16979i.x - r5) < this.f16981k) goto L9;
        return false;
    L9:
        if (Math.abs(this.f16979i.y - r6) >= this.f16981k) goto L16;
        return true;
    L16:
        return false;
    }

    public final void a(MotionEvent r10) {
        Intrinsics.h(r10, NotificationCompat.CATEGORY_EVENT);
        int r3 = r10.getActionMasked();
        int r4 = r10.getHistorySize();
        int r5 = r10.getPointerCount();
        if (r3 != 0) goto L6;
        this.f16980j = sm0.f14605a;
        this.f16978h = new PointF(r10.getX(), r10.getY());
        return;
    L6:
        sm0 r6 = this.f16980j;
        if (r6 != sm0.f14608d) goto L10;
        return;
    L10:
        if (r6 != sm0.f14605a) goto L16;
        if (r3 != 5) goto L16;
        this.f16980j = sm0.f14606b;
        this.f16979i = new PointF(r10.getX(1), r10.getY(1));
        this.f16982l = f34.a(this.f16971a, null, new tm0(this, null), 3);
        return;
    L16:
        if (r6 == sm0.f14606b) goto L18;
        return;
    L18:
        if (r5 != 2) goto L31;
        if (r3 != 2) goto L39;
        boolean r7 = false;
        int r8 = 0;
    L22:
        if (r8 >= r4) goto L28;
        if (a(r10.getHistoricalX(0, r8), r10.getHistoricalY(0, r8), r10.getHistoricalX(1, r8), r10.getHistoricalY(1, r8)) == false) goto L25;
        r8 = r8 + 1;
        goto L22
    L25:
        r7 = true;
    L28:
        if (a(r10.getX(), r10.getY(), r10.getX(1), r10.getY(1)) == false) goto L31;
        if (r7 == true) goto L31;
        return;
    L39:
        return;
    L31:
        Job r11 = this.f16982l;
        if (r11 == null) goto L34;
        Job.DefaultImpls.a(r11, null, 1, null);
    L34:
        this.f16980j = sm0.f14608d;
    }
}
