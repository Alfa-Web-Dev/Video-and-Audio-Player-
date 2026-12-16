package ads_mobile_sdk;

import androidx.datastore.core.Serializer;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l8 implements Serializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l8 f9216a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h8 f9217b = null;

    static {
        f9216a = new l8();
        f9217b = h8.v();
    }

    public l8() {
    }

    @Override // androidx.datastore.core.Serializer
    public final Object getDefaultValue() {
        return f9217b;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream r3, Continuation r4) {
        h8 r5 = h8.a(r3);     // Catch: Exception -> L4
        Intrinsics.e(r5);     // Catch: Exception -> L4
        return r5;
    L4:
        h8 r6 = f9217b;
        Intrinsics.e(r6);
        return r6;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object writeTo(Object r3, OutputStream r4, Continuation r5) {
        ((h8) r3).writeTo(r4);
        return Unit.f86163a;
    }
}
