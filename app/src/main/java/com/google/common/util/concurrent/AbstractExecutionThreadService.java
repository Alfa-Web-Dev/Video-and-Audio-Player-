package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractExecutionThreadService implements Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f37989b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Service f37990a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractService {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AbstractExecutionThreadService f37991l;

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return this.f37991l.toString();
        }
    }

    static {
        f37989b = Logger.getLogger(AbstractExecutionThreadService.class.getName());
    }

    protected String a() {
        return getClass().getSimpleName();
    }

    @Override // com.google.common.util.concurrent.Service
    public final Service.State state() {
        return this.f37990a.state();
    }

    public String toString() {
        return a() + " [" + state() + "]";
    }
}
