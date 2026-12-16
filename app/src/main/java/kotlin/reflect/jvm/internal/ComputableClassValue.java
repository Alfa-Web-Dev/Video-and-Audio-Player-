package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/ComputableClassValue;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/lang/ClassValue;", "Ljava/lang/ref/SoftReference;", "Ljava/lang/Class;", "type", "a", "(Ljava/lang/Class;)Ljava/lang/ref/SoftReference;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "compute", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ComputableClassValue<V> extends ClassValue<SoftReference<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f86801a;

    protected SoftReference a(Class r3) {
        Intrinsics.h(r3, "type");
        return new SoftReference(this.f86801a.invoke(r3));
    }

    @Override // java.lang.ClassValue
    public /* bridge */ /* synthetic */ Object computeValue(Class r3) {
        return a(r3);
    }
}
