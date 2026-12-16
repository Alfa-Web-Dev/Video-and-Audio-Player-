package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmNameResolverKt {
    public static final List a(List r4) {
        Intrinsics.h(r4, "<this>");
        ArrayList r3 = new ArrayList();
        r3.ensureCapacity(r4.size());
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        JvmProtoBuf.StringTableTypes.Record r6 = (JvmProtoBuf.StringTableTypes.Record) r5.next();
        int r7 = r6.D();
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L4;
        r3.add(r6);
        r8 = r8 + 1;
        goto L6
    L8:
        r3.trimToSize();
        return r3;
    }
}
