package retrofit2;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ MethodHandle a(MethodHandles.Lookup r3, Method r4, Class r5) {
        return r3.unreflectSpecial(r4, r5);
    }
}
