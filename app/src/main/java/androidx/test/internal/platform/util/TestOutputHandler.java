package androidx.test.internal.platform.util;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface TestOutputHandler {
    boolean addOutputProperties(Map<String, Serializable> r3);

    boolean captureWindowHierarchy(String r3);

    void dumpThreadStates(String r3);

    boolean takeScreenshot(String r3);
}
