package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Supplier;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractIdleService implements Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Service f38025a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractIdleService$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class DelegateService extends AbstractService {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AbstractIdleService f38026l;

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return this.f38026l.toString();
        }
    }

    private final class ThreadNameSupplier implements Supplier<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractIdleService f38027a;

        public String a() {
            return this.f38027a.a() + " " + this.f38027a.state();
        }

        @Override // com.google.common.base.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            return a();
        }
    }

    protected String a() {
        return getClass().getSimpleName();
    }

    @Override // com.google.common.util.concurrent.Service
    public final Service.State state() {
        return this.f38025a.state();
    }

    public String toString() {
        return a() + " [" + state() + "]";
    }
}
