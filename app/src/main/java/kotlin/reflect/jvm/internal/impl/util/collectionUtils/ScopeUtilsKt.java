package kotlin.reflect.jvm.internal.impl.util.collectionUtils;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScopeUtilsKt {
    public static final Collection a(Collection r3, Collection r4) {
        Intrinsics.h(r4, "collection");
        if (r4.isEmpty() == false) goto L5;
        return r3;
    L5:
        if (r3 != null) goto L8;
        return r4;
    L8:
        if ((r3 instanceof LinkedHashSet) == false) goto L11;
        ((LinkedHashSet) r3).addAll(r4);
        return r3;
    L11:
        LinkedHashSet r5 = new LinkedHashSet(r3);
        r5.addAll(r4);
        return r5;
    }

    public static final SmartList b(Iterable r4) {
        Intrinsics.h(r4, "scopes");
        SmartList r3 = new SmartList();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        Object r6 = r5.next();
        MemberScope r7 = (MemberScope) r6;
        if (r7 == null) goto L4;
        if (r7 == MemberScope.Empty.f89836b) goto L4;
        r3.add(r6);
        goto L4
    L10:
        return r3;
    }
}
