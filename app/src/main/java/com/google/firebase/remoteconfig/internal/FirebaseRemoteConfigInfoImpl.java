package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigInfoImpl implements FirebaseRemoteConfigInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f44617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseRemoteConfigSettings f44619c;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.FirebaseRemoteConfigInfoImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f44620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private FirebaseRemoteConfigSettings f44622c;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public FirebaseRemoteConfigInfoImpl a() {
            return new FirebaseRemoteConfigInfoImpl(this.f44620a, this.f44621b, this.f44622c, null);
        }

        Builder b(FirebaseRemoteConfigSettings r3) {
            this.f44622c = r3;
            return this;
        }

        Builder c(int r3) {
            this.f44621b = r3;
            return this;
        }

        public Builder d(long r3) {
            this.f44620a = r3;
            return this;
        }

        private Builder() {
        }
    }

    /* synthetic */ FirebaseRemoteConfigInfoImpl(long r3, int r4, FirebaseRemoteConfigSettings r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo
    public int a() {
        return this.f44618b;
    }

    private FirebaseRemoteConfigInfoImpl(long r3, int r4, FirebaseRemoteConfigSettings r5) {
        this.f44617a = r3;
        this.f44618b = r4;
        this.f44619c = r5;
    }
}
