package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ReflectJavaArrayAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaArrayAnnotationArgument {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f87792c;

    public ReflectJavaArrayAnnotationArgument(Name r3, Object[] r4) {
        Intrinsics.h(r4, "values");
        super(r3, null);
        this.f87792c = r4;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument
    public List getElements() {
        Object[] r3 = this.f87792c;
        ArrayList r4 = new ArrayList(r3.length);
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        Object r7 = r3[r6];
        ReflectJavaAnnotationArgument.Factory r8 = ReflectJavaAnnotationArgument.f87789b;
        Intrinsics.e(r7);
        r4.add(r8.a(r7, null));
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }
}
