package ads_mobile_sdk;

import androidx.datastore.core.Serializer;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wj implements Serializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wj f17708a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oj f17709b = null;

    static {
        f17708a = new wj();
        f17709b = oj.v();
    }

    public wj() {
    }

    @Override // androidx.datastore.core.Serializer
    public final Object getDefaultValue() {
        return f17709b;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream r3, Continuation r4) {
        oj r5 = oj.a(r3);     // Catch: Exception -> L4
        Intrinsics.e(r5);     // Catch: Exception -> L4
        return r5;
    L4:
        oj r6 = f17709b;
        Intrinsics.e(r6);
        return r6;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object writeTo(Object r3, OutputStream r4, Continuation r5) {
        ((oj) r3).writeTo(r4);
        return Unit.f86163a;
    }
}
