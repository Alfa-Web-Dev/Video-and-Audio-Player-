package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u0005\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/ClassValueCache;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/reflect/jvm/internal/CacheByClass;", "Ljava/lang/Class;", "key", "a", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/ComputableClassValue;", "Lkotlin/reflect/jvm/internal/ComputableClassValue;", "classValue", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
final class ClassValueCache<V> extends CacheByClass<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ComputableClassValue f86800a;

    @Override // kotlin.reflect.jvm.internal.CacheByClass
    public Object a(Class r3) {
        Intrinsics.h(r3, "key");
        ComputableClassValue r4 = this.f86800a;
        Object r5 = ((SoftReference) a.a(r4, r3)).get();
        if (r5 == null) goto L5;
        return r5;
    L5:
        b.a(r4, r3);
        Object r6 = ((SoftReference) a.a(r4, r3)).get();
        if (r6 == null) goto L9;
        return r6;
    L9:
        return r4.f86801a.invoke(r3);
    }
}
