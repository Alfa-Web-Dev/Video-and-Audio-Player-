package org.junit.runners.model;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InitializationError extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99535a;

    public InitializationError(List r3) {
        this.f99535a = r3;
    }

    public List d() {
        return this.f99535a;
    }

    public InitializationError(Throwable r3) {
        this(Arrays.asList(new Throwable[]{r3}));
    }
}
