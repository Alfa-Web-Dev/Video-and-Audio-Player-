package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class GlobalLibraryVersionRegistrar {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile GlobalLibraryVersionRegistrar f44439b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f44440a;

    GlobalLibraryVersionRegistrar() {
        this.f44440a = new HashSet();
    }

    public static GlobalLibraryVersionRegistrar a() {
        GlobalLibraryVersionRegistrar r3 = f44439b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        monitor-enter(GlobalLibraryVersionRegistrar.class);
        GlobalLibraryVersionRegistrar r4 = f44439b;     // Catch: Throwable -> L9
        if (r4 != null) goto L11;
        r4 = new GlobalLibraryVersionRegistrar();     // Catch: Throwable -> L9
        f44439b = r4;     // Catch: Throwable -> L9
    L11:
        monitor-exit(GlobalLibraryVersionRegistrar.class);     // Catch: Throwable -> L9
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    Set b() {
        Set r3 = this.f44440a;
        monitor-enter(r3);
        Set r4 = Collections.unmodifiableSet(this.f44440a);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }
}
