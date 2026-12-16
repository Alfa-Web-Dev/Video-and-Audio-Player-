package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"kotlinx/serialization/descriptors/SerialDescriptorKt$elementDescriptors$1$1", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "hasNext", "()Z", "c", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "a", "I", "elementsLeft", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SerialDescriptorKt$elementDescriptors$1$1 implements Iterator<SerialDescriptor>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f92950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SerialDescriptor f92951b;

    SerialDescriptorKt$elementDescriptors$1$1(SerialDescriptor r3) {
        this.f92951b = r3;
        this.f92950a = r3.e();
    }

    public SerialDescriptor c() {
        SerialDescriptor r3 = this.f92951b;
        int r4 = r3.e();
        int r5 = this.f92950a;
        this.f92950a = r5 - 1;
        return r3.d(r4 - r5);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f92950a <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ SerialDescriptor next() {
        return c();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
