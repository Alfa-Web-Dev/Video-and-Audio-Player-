package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
abstract class EventStoreConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final EventStoreConfig f33308a = null;

    @AutoValue.Builder
    static abstract class Builder {
        Builder() {
        }

        abstract EventStoreConfig a();

        abstract Builder b(int r3);

        abstract Builder c(long r3);

        abstract Builder d(int r3);

        abstract Builder e(int r3);

        abstract Builder f(long r3);
    }

    static {
        f33308a = a().f(10485760).d(200).b(10000).c(604800000).e(81920).a();
    }

    EventStoreConfig() {
    }

    static Builder a() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
