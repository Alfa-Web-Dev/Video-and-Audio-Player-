package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class ay3 implements ReadWriteProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f810b;

    public /* synthetic */ ay3(Object r3) {
        this(null, r3);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object r3, KProperty r4) {
        Intrinsics.h(r3, "thisRef");
        Intrinsics.h(r4, "property");
        monitor-enter(this);
        Object r5 = this.f810b;     // Catch: Throwable -> L7
        monitor-exit(this);
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object r3, KProperty r4, Object r5) {
        Intrinsics.h(r3, "thisRef");
        Intrinsics.h(r4, "property");
        monitor-enter(this);
        this.f810b = r5;     // Catch: Throwable -> L8
        Function1 r6 = this.f809a;     // Catch: Throwable -> L8
        if (r6 == null) goto L10;
        r6.invoke(r5);     // Catch: Throwable -> L8
        Unit r7 = Unit.f86163a;     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public ay3(Function1 r3, Object r4) {
        this.f809a = r3;
        this.f810b = r4;
    }
}
