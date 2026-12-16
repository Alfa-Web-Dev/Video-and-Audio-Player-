package com.google.firebase.remoteconfig;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f44470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f44471b;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f44472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f44473b;

        public Builder() {
            this.f44472a = 60;
            this.f44473b = ConfigFetchHandler.f44534j;
        }

        static /* synthetic */ long a(Builder r3) {
            return r3.f44472a;
        }

        static /* synthetic */ long b(Builder r3) {
            return r3.f44473b;
        }

        public FirebaseRemoteConfigSettings c() {
            return new FirebaseRemoteConfigSettings(this, null);
        }

        public Builder d(long r3) {
            if (r3 < 0) goto L7;
            this.f44472a = r3;
            return this;
        L7:
            throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", new Object[]{Long.valueOf(r3)}));
        }

        public Builder e(long r4) {
            if (r4 < 0) goto L7;
            this.f44473b = r4;
            return this;
        L7:
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + r4 + " is an invalid argument");
        }
    }

    /* synthetic */ FirebaseRemoteConfigSettings(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public long a() {
        return this.f44470a;
    }

    public long b() {
        return this.f44471b;
    }

    private FirebaseRemoteConfigSettings(Builder r3) {
        this.f44470a = Builder.a(r3);
        this.f44471b = Builder.b(r3);
    }
}
