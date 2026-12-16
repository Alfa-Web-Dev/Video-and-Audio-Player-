package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes7.dex */
public final class FieldDescriptorImpl extends AnnotatedImpl implements FieldDescriptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PropertyDescriptor f87579b;

    public FieldDescriptorImpl(Annotations r3, PropertyDescriptor r4) {
        Intrinsics.h(r3, "annotations");
        Intrinsics.h(r4, "correspondingProperty");
        super(r3);
        this.f87579b = r4;
    }
}
