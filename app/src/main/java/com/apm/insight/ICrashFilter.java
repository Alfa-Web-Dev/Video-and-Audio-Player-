package com.apm.insight;

/* JADX INFO: loaded from: classes2.dex */
public interface ICrashFilter {
    boolean onJavaCrashFilter(Throwable r3, Thread r4);

    boolean onNativeCrashFilter(String r3, String r4);
}
