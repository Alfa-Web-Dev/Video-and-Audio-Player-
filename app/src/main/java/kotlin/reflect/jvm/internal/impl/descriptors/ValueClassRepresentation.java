package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class ValueClassRepresentation<Type extends SimpleTypeMarker> {
    public /* synthetic */ ValueClassRepresentation(DefaultConstructorMarker r3) {
        this();
    }

    public abstract List a();

    public final ValueClassRepresentation b(Function1 r5) {
        Intrinsics.h(r5, "transform");
        if ((this instanceof InlineClassRepresentation) == false) goto L7;
        InlineClassRepresentation r3 = (InlineClassRepresentation) this;
        return new InlineClassRepresentation(r3.c(), (SimpleTypeMarker) r5.invoke(r3.d()));
    L7:
        if ((this instanceof MultiFieldValueClassRepresentation) == false) goto L15;
        List r4 = a();
        ArrayList r6 = new ArrayList(CollectionsKt.y(r4, 10));
        Iterator r7 = r4.iterator();
    L10:
        if (r7.hasNext() == false) goto L13;
        Pair r8 = (Pair) r7.next();
        r6.add(TuplesKt.a((Name) r8.d(), r5.invoke((SimpleTypeMarker) r8.g())));
        goto L10
    L13:
        return new MultiFieldValueClassRepresentation(r6);
    L15:
        throw new NoWhenBranchMatchedException();
    }

    private ValueClassRepresentation() {
    }
}
