package org.chromium.support_lib_boundary;

import java.io.OutputStream;
import java.util.Collection;
import java.util.concurrent.Executor;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface TracingControllerBoundaryInterface {
    boolean isTracing();

    void start(int r3, Collection<String> r4, int r5) throws IllegalStateException, IllegalArgumentException;

    boolean stop(OutputStream r3, Executor r4);
}
