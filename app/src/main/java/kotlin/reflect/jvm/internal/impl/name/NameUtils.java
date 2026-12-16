package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class NameUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NameUtils f89307a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Regex f89308b = null;

    static {
        f89307a = new NameUtils();
        f89308b = new Regex("[^\\p{L}\\p{Digit}]");
    }

    private NameUtils() {
    }

    public static final Name a(int r3) {
        Name r4 = Name.i("_context_receiver_" + r3);
        Intrinsics.g(r4, "identifier(\"_context_receiver_$index\")");
        return r4;
    }

    public static final String b(String r3) {
        Intrinsics.h(r3, "name");
        return f89308b.m(r3, "_");
    }
}
