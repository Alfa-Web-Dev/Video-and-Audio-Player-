package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaPropertyInitializerEvaluator {

    public static final class DoNothing implements JavaPropertyInitializerEvaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DoNothing f88049a = null;

        static {
            f88049a = new DoNothing();
        }

        private DoNothing() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator
        public ConstantValue a(JavaField r3, PropertyDescriptor r4) {
            Intrinsics.h(r3, "field");
            Intrinsics.h(r4, "descriptor");
            return null;
        }
    }

    ConstantValue a(JavaField r3, PropertyDescriptor r4);
}
