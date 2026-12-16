package org.chromium.support_lib_boundary;

import android.os.Handler;
import java.lang.reflect.InvocationHandler;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebMessagePortBoundaryInterface {
    void close();

    void postMessage(InvocationHandler r3);

    void setWebMessageCallback(InvocationHandler r3);

    void setWebMessageCallback(InvocationHandler r3, Handler r4);
}
