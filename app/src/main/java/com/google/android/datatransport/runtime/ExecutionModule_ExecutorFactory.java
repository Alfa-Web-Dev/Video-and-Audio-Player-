package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class ExecutionModule_ExecutorFactory implements Factory<Executor> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ExecutionModule_ExecutorFactory f33106a = null;

        static {
            f33106a = new ExecutionModule_ExecutorFactory();
        }

        static /* synthetic */ ExecutionModule_ExecutorFactory a() {
            return f33106a;
        }
    }

    public ExecutionModule_ExecutorFactory() {
    }

    public static ExecutionModule_ExecutorFactory a() {
        return InstanceHolder.a();
    }

    public static Executor b() {
        return (Executor) Preconditions.d(ExecutionModule.a());
    }

    public Executor c() {
        return b();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
