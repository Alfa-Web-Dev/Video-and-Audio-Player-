package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class DescriptorBasedDeprecationInfoKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CallableDescriptor.UserDataKey f89754a = null;

    static {
        f89754a = new DescriptorBasedDeprecationInfoKt$DEPRECATED_FUNCTION_KEY$1();
    }

    public static final CallableDescriptor.UserDataKey a() {
        return f89754a;
    }
}
