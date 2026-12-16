package androidx.test.internal.platform.util;

import androidx.annotation.RestrictTo;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TestOutputEmitter {
    private static final TestOutputHandler debugHandler = null;

    static {
        debugHandler = (TestOutputHandler) ServiceLoaderWrapper.loadSingleService(TestOutputHandler.class, new a());
    }

    private TestOutputEmitter() {
    }

    public static /* synthetic */ TestOutputHandler a() {
        return new AnonymousClass1();
    }

    public static boolean addOutputProperties(Map<String, Serializable> r3) {
        return debugHandler.addOutputProperties(r3);
    }

    public static boolean captureWindowHierarchy(String r3) {
        return debugHandler.captureWindowHierarchy(r3);
    }

    public static void dumpThreadStates(String r3) {
        debugHandler.dumpThreadStates(r3);
    }

    public static boolean takeScreenshot(String r3) {
        return debugHandler.takeScreenshot(r3);
    }
}
