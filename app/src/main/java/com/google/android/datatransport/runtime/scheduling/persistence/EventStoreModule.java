package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Module;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class EventStoreModule {
    static String a() {
        return "com.google.android.datatransport.events";
    }

    static String b(Context r3) {
        return r3.getPackageName();
    }

    static int c() {
        return SchemaManager.f33327d;
    }

    static EventStoreConfig d() {
        return EventStoreConfig.f33308a;
    }
}
