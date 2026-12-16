package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class InvalidModuleExceptionKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ModuleCapability f87384a = null;

    static {
        f87384a = new ModuleCapability("InvalidModuleNotifier");
    }

    public static final void a(ModuleDescriptor r3) {
        Intrinsics.h(r3, "<this>");
        InvalidModuleNotifier r4 = (InvalidModuleNotifier) r3.Q(f87384a);
        if (r4 == null) goto L5;
        r4.a(r3);
        Unit r5 = Unit.f86163a;
    L6:
        if (r5 == null) goto L9;
        return;
    L9:
        throw new InvalidModuleException("Accessing invalid module descriptor " + r3);
    L5:
        r5 = null;
        goto L6
    }
}
