package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class us1 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iz0 f16279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fm3 f16280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SensorManager f16281c;

    public us1(Context r3, iz0 r4, fm3 r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "flags");
        Intrinsics.h(r5, "sharedSettingsDataStore");
        this.f16279a = r4;
        this.f16280b = r5;
        Object r6 = r3.getSystemService("sensor");
        if ((r6 instanceof SensorManager) == false) goto L5;
        SensorManager r7 = (SensorManager) r6;
    L6:
        this.f16281c = r7;
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final /* synthetic */ iz0 a(us1 r3) {
        return r3.f16279a;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.D;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r9) {
        if ((r9 instanceof rs1) == false) goto L7;
        rs1 r3 = (rs1) r9;
        int r4 = r3.f13978d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f13978d = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f13976b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f13978d;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r10);
    L43:
        return new u21(new qs1((Boolean) r10));
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        us1 r7 = r3.f13975a;
        ResultKt.b(r10);
    L23:
        if (((Boolean) r10).booleanValue() == true) goto L47;
        SensorManager r11 = r7.f16281c;
        if (r11 == null) goto L45;
        Sensor r12 = r11.getDefaultSensor(1);
        if (r12 == null) goto L45;
        r3.f13975a = null;
        r3.f13978d = 2;
        CancellableContinuationImpl r8 = new CancellableContinuationImpl(IntrinsicsKt.d(r3), 1);
        r8.I();
        ts1 r13 = new ts1(r7, r8);
        r8.s(new ss1(r7, r13));
        SensorManager r14 = r7.f16281c;
        if (r14 == null) goto L35;
        if (r14.registerListener(r13, r12, 1) == false) goto L35;
    L37:
        r10 = r8.C();
        if (r10 != IntrinsicsKt.g()) goto L40;
        DebugProbesKt.c(r3);
    L40:
        if (r10 != r5) goto L43;
    L41:
        return r5;
    L35:
        if (r8.isActive() == false) goto L37;
        r8.resumeWith(Result.b(null));
    L45:
        return new u21(new qs1(null));
    L47:
        return new u21(new qs1(null));
    L16:
        ResultKt.b(r10);
        iz0 r15 = this.f16279a;
        r15.getClass();
        Intrinsics.h("gads:is_device_held:enabled", "key");
        if (((Boolean) r15.a("gads:is_device_held:enabled", Boolean.FALSE, ys.f19305b)).booleanValue() == false) goto L47;
        fm3 r16 = this.f16280b;
        r3.f13975a = this;
        r3.f13978d = 1;
        r16.getClass();
        r10 = fm3.b(r16, r3);
        if (r10 == r5) goto L41;
        r7 = this;
    L7:
        r3 = new rs1(this, r9);
        goto L8
    }
}
