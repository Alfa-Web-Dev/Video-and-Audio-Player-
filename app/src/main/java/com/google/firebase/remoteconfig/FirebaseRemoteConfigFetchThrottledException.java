package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigFetchThrottledException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f44468b;

    public FirebaseRemoteConfigFetchThrottledException(long r3) {
        this("Fetch was throttled.", r3);
    }

    public FirebaseRemoteConfigFetchThrottledException(String r3, long r4) {
        super(r3);
        this.f44468b = r4;
    }
}
