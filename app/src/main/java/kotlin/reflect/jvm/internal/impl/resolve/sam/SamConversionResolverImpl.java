package kotlin.reflect.jvm.internal.impl.resolve.sam;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNullableValues;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class SamConversionResolverImpl implements SamConversionResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f89787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheWithNullableValues f89788b;

    public SamConversionResolverImpl(StorageManager r3, Iterable r4) {
        Intrinsics.h(r3, "storageManager");
        Intrinsics.h(r4, "samWithReceiverResolvers");
        this.f89787a = r4;
        this.f89788b = r3.h();
    }
}
