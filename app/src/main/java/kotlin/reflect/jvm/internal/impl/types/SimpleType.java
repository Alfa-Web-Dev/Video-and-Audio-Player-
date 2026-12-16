package kotlin.reflect.jvm.internal.impl.types;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
    public SimpleType() {
        super(null);
    }

    public abstract SimpleType O0(boolean r3);

    public abstract SimpleType P0(TypeAttributes r3);

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator<AnnotationDescriptor> r4 = getAnnotations().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        AnnotationDescriptor r5 = r4.next();
        StringsKt.s(r3, new String[]{"[", DescriptorRenderer.s(DescriptorRenderer.f89566j, r5, null, 2, null), "] "});
        goto L4
    L6:
        r3.append(H0());
        if (F0().isEmpty() == true) goto L10;
        CollectionsKt.z0(F0(), r3, ", ", "<", ">", 0, null, null, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, null);
    L10:
        if (I0() == false) goto L12;
        r3.append("?");
    L12:
        String r6 = r3.toString();
        Intrinsics.g(r6, "StringBuilder().apply(builderAction).toString()");
        return r6;
    }
}
