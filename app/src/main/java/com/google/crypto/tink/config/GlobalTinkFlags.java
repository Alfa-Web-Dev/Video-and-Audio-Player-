package com.google.crypto.tink.config;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class GlobalTinkFlags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TinkFlag f38774a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFlag f38775b = null;

    private static class TinkFlagImpl implements TinkFlag {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f38776a;

        TinkFlagImpl(boolean r3) {
            this.f38776a = new AtomicBoolean(r3);
        }

        @Override // com.google.crypto.tink.config.TinkFlag
        public boolean getValue() {
            return this.f38776a.get();
        }
    }

    static {
        f38774a = new TinkFlagImpl(false);
        f38775b = new TinkFlagImpl(false);
    }
}
