package org.jacoco.agent.rt.internal_8ff85ea.core.data;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class IncompatibleExecDataVersionException extends IOException {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f98809a;

    public IncompatibleExecDataVersionException(int r3) {
        super(String.format("Cannot read execution data version 0x%x. This version of JaCoCo uses execution data version 0x%x.", new Object[]{Integer.valueOf(r3), Integer.valueOf(ExecutionDataWriter.f98807b)}));
        this.f98809a = r3;
    }
}
