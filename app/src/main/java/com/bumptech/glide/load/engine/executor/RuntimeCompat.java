package com.bumptech.glide.load.engine.executor;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class RuntimeCompat {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.RuntimeCompat$1, reason: invalid class name */
    class AnonymousClass1 implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pattern f24959a;

        @Override // java.io.FilenameFilter
        public boolean accept(File r3, String r4) {
            return this.f24959a.matcher(r4).matches();
        }
    }

    static int a() {
        return Runtime.getRuntime().availableProcessors();
    }
}
