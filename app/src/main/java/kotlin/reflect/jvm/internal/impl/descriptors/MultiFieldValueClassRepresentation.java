package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiFieldValueClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f87392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f87393b;

    public MultiFieldValueClassRepresentation(List r3) {
        Intrinsics.h(r3, "underlyingPropertyNamesToTypes");
        super(null);
        this.f87392a = r3;
        Map r4 = MapsKt.w(a());
        if (r4.size() != a().size()) goto L7;
        this.f87393b = r4;
        return;
    L7:
        throw new IllegalArgumentException("Some properties have the same names");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    public List a() {
        return this.f87392a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + a() + ')';
    }
}
