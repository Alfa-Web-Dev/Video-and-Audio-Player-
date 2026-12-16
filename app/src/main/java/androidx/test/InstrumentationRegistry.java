package androidx.test;

import android.app.Instrumentation;
import android.content.Context;
import android.os.Bundle;
import com.google.errorprone.annotations.InlineMe;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class InstrumentationRegistry {
    private InstrumentationRegistry() {
    }

    @InlineMe
    @Deprecated
    public static Bundle getArguments() {
        return androidx.test.platform.app.InstrumentationRegistry.getArguments();
    }

    @Deprecated
    public static Context getContext() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().getContext();
    }

    @InlineMe
    @Deprecated
    public static Instrumentation getInstrumentation() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation();
    }

    @Deprecated
    public static Context getTargetContext() {
        return androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().getTargetContext();
    }

    @InlineMe
    @Deprecated
    public static void registerInstance(Instrumentation r3, Bundle r4) {
        androidx.test.platform.app.InstrumentationRegistry.registerInstance(r3, r4);
    }
}
