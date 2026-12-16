package com.facebook.appevents.codeless;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/appevents/codeless/ViewIndexingTrigger;", "Landroid/hardware/SensorEventListener;", "()V", "onShakeListener", "Lcom/facebook/appevents/codeless/ViewIndexingTrigger$OnShakeListener;", "onAccuracyChanged", "", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onSensorChanged", NotificationCompat.CATEGORY_EVENT, "Landroid/hardware/SensorEvent;", "setOnShakeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "OnShakeListener", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewIndexingTrigger implements SensorEventListener {

    @NotNull
    public static final Companion Companion = null;
    private static final double SHAKE_THRESHOLD_GRAVITY = 2.3d;

    @Nullable
    private OnShakeListener onShakeListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/facebook/appevents/codeless/ViewIndexingTrigger$Companion;", "", "()V", "SHAKE_THRESHOLD_GRAVITY", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/facebook/appevents/codeless/ViewIndexingTrigger$OnShakeListener;", "", "onShake", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnShakeListener {
        void onShake();
    }

    static {
        Companion = new Companion(null);
    }

    public ViewIndexingTrigger() {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(@NotNull Sensor r3, int r4) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return;
    L10:
        Intrinsics.h(r3, "sensor");     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(@NotNull SensorEvent r9) {
        if (CrashShieldHandler.isObjectCrashing(this) == true) goto L19;
        Intrinsics.h(r9, NotificationCompat.CATEGORY_EVENT);     // Catch: Throwable -> L11
        OnShakeListener r3 = this.onShakeListener;     // Catch: Throwable -> L11
        if (r3 == null) goto L13;
        float[] r10 = r9.values;     // Catch: Throwable -> L11
        float r4 = r10[0];     // Catch: Throwable -> L11
        double r5 = r4 / 9.80665f;     // Catch: Throwable -> L11
        double r6 = r10[1] / 9.80665f;     // Catch: Throwable -> L11
        double r7 = r10[2] / 9.80665f;     // Catch: Throwable -> L11
        if (Math.sqrt(((r5 * r5) + (r6 * r6)) + (r7 * r7)) <= SHAKE_THRESHOLD_GRAVITY) goto L18;
        r3.onShake();     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L13:
        return;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return;
    }

    public final void setOnShakeListener(@Nullable OnShakeListener r3) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L10;
        return;
    L10:
        this.onShakeListener = r3;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
    }
}
