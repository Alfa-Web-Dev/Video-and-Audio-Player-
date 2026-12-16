package com.google.firebase.heartbeatinfo;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class SdkHeartBeatResult implements Comparable<SdkHeartBeatResult> {
    public int a(SdkHeartBeatResult r5) {
        if (d() >= r5.d()) goto L6;
        return -1;
    L6:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(SdkHeartBeatResult r3) {
        return a(r3);
    }

    public abstract long d();

    public abstract String e();
}
