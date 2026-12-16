package ads_mobile_sdk;

import androidx.javascriptengine.JavaScriptSandbox;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class oe3 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oe3 f11581a = null;

    static {
        f11581a = new oe3();
    }

    public oe3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean r3 = JavaScriptSandbox.isSupported();     // Catch: Throwable -> L4
    L6:
        return Boolean.valueOf(r3);
    L4:
        r3 = false;
        goto L6
    }
}
