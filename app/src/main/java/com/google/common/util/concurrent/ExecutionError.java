package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public class ExecutionError extends Error {
    private static final long serialVersionUID = 0;

    public ExecutionError(Error r3) {
        super(r3);
    }
}
