package com.unity3d.services.core.di;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\f\u001a\u00020\u0006\"\u0006\b\u0000\u0010\r\u0018\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\b\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0011H\u0086\bø\u0001\u0000J.\u0010\u0012\u001a\u00020\u0006\"\u0006\b\u0000\u0010\r\u0018\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\b\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0011H\u0086\bø\u0001\u0000J$\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0015\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0007H\u0016J \u0010\u0016\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086\b¢\u0006\u0002\u0010\u0017J'\u0010\u0018\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0016¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u0004\u0018\u0001H\r\"\u0006\b\u0000\u0010\r\u0018\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086\b¢\u0006\u0002\u0010\u0017J\u001b\u0010\u001c\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u001dR\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/unity3d/services/core/di/ServicesRegistry;", "Lcom/unity3d/services/core/di/IServicesRegistry;", "<init>", "()V", "_services", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/unity3d/services/core/di/ServiceKey;", "Lkotlin/Lazy;", "services", "", "getServices", "()Ljava/util/Map;", "single", "T", "named", "", "instance", "Lkotlin/Function0;", "factory", "updateService", "", "key", "get", "(Ljava/lang/String;)Ljava/lang/Object;", "getService", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "getOrNull", "resolveService", "(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;", "resolveServiceOrNull", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ServicesRegistry implements IServicesRegistry {

    @NotNull
    private final ConcurrentHashMap<ServiceKey, Lazy<?>> _services;

    public ServicesRegistry() {
        this._services = new ConcurrentHashMap();
    }

    public static /* synthetic */ ServiceKey factory$default(ServicesRegistry r3, String r4, Function0 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L5;
        r4 = "";
    L5:
        Intrinsics.h(r4, "named");
        Intrinsics.h(r5, "instance");
        Intrinsics.n(4, "T");
        ServiceKey r8 = new ServiceKey(r4, Reflection.b(Object.class));
        r3.updateService(r8, ServiceFactoryKt.factoryOf(r5));
        return r8;
    }

    public static /* synthetic */ Object get$default(ServicesRegistry r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L5;
        r4 = "";
    L5:
        Intrinsics.h(r4, "named");
        Intrinsics.n(4, "T");
        return r3.resolveService(new ServiceKey(r4, Reflection.b(Object.class)));
    }

    public static /* synthetic */ Object getOrNull$default(ServicesRegistry r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L5;
        r4 = "";
    L5:
        Intrinsics.h(r4, "named");
        Intrinsics.n(4, "T");
        return r3.resolveServiceOrNull(new ServiceKey(r4, Reflection.b(Object.class)));
    }

    public static /* synthetic */ ServiceKey single$default(ServicesRegistry r3, String r4, Function0 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L5;
        r4 = "";
    L5:
        Intrinsics.h(r4, "named");
        Intrinsics.h(r5, "instance");
        Intrinsics.n(4, "T");
        ServiceKey r8 = new ServiceKey(r4, Reflection.b(Object.class));
        r3.updateService(r8, LazyKt.b(r5));
        return r8;
    }

    public final /* synthetic */ <T> ServiceKey factory(String r4, Function0<? extends T> r5) {
        Intrinsics.h(r4, "named");
        Intrinsics.h(r5, "instance");
        Intrinsics.n(4, "T");
        ServiceKey r3 = new ServiceKey(r4, Reflection.b(Object.class));
        updateService(r3, ServiceFactoryKt.factoryOf(r5));
        return r3;
    }

    public final /* synthetic */ <T> T get(String r4) {
        Intrinsics.h(r4, "named");
        Intrinsics.n(4, "T");
        return (T) resolveService(new ServiceKey(r4, Reflection.b(Object.class)));
    }

    public final /* synthetic */ <T> T getOrNull(String r4) {
        Intrinsics.h(r4, "named");
        Intrinsics.n(4, "T");
        return (T) resolveServiceOrNull(new ServiceKey(r4, Reflection.b(Object.class)));
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T getService(@NotNull String r3, @NotNull KClass<?> r4) {
        Intrinsics.h(r3, "named");
        Intrinsics.h(r4, "instance");
        return (T) resolveService(new ServiceKey(r3, r4));
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    @NotNull
    public Map<ServiceKey, Lazy<?>> getServices() {
        return this._services;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> T resolveService(@NotNull ServiceKey r4) {
        Intrinsics.h(r4, "key");
        Lazy<?> r3 = getServices().get(r4);
        if (r3 == null) goto L7;
        return (T) r3.getValue();
    L7:
        throw new IllegalStateException("No service instance found for " + r4);
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    @Nullable
    public <T> T resolveServiceOrNull(@NotNull ServiceKey r3) {
        Intrinsics.h(r3, "key");
        Lazy<?> r4 = getServices().get(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return (T) r4.getValue();
    }

    public final /* synthetic */ <T> ServiceKey single(String r4, Function0<? extends T> r5) {
        Intrinsics.h(r4, "named");
        Intrinsics.h(r5, "instance");
        Intrinsics.n(4, "T");
        ServiceKey r3 = new ServiceKey(r4, Reflection.b(Object.class));
        updateService(r3, LazyKt.b(r5));
        return r3;
    }

    @Override // com.unity3d.services.core.di.IServicesRegistry
    public <T> void updateService(@NotNull ServiceKey r3, @NotNull Lazy<? extends T> r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "instance");
        if (getServices().containsKey(r3) == true) goto L7;
        this._services.put(r3, r4);
        return;
    L7:
        throw new IllegalStateException(("Cannot have multiple identical services: " + r3).toString());
    }
}
