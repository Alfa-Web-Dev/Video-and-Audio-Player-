package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MemberScopeKt {
    public static final Set a(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        HashSet r4 = new HashSet();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        Set r6 = ((MemberScope) r5.next()).e();
        if (r6 == null) goto L7;
        CollectionsKt.D(r4, r6);
        goto L4
    L7:
        return null;
    L10:
        return r4;
    }
}
