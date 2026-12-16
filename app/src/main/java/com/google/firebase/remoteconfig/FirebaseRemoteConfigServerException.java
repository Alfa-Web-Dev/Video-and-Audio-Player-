package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44469b;

    public FirebaseRemoteConfigServerException(int r3, String r4) {
        super(r4);
        this.f44469b = r3;
    }

    public int d() {
        return this.f44469b;
    }

    public FirebaseRemoteConfigServerException(int r3, String r4, Throwable r5) {
        super(r4, r5);
        this.f44469b = r3;
    }

    public FirebaseRemoteConfigServerException(String r3, FirebaseRemoteConfigException.Code r4) {
        super(r3, r4);
        this.f44469b = -1;
    }

    public FirebaseRemoteConfigServerException(int r3, String r4, FirebaseRemoteConfigException.Code r5) {
        super(r4, r5);
        this.f44469b = r3;
    }
}
