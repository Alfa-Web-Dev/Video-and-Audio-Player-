package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class Invocation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f99927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f99928b;

    Invocation(Method r3, List r4) {
        this.f99927a = r3;
        this.f99928b = Collections.unmodifiableList(r4);
    }

    public Method a() {
        return this.f99927a;
    }

    public String toString() {
        return String.format("%s.%s() %s", new Object[]{this.f99927a.getDeclaringClass().getName(), this.f99927a.getName(), this.f99928b});
    }
}
