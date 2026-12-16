package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public class DFS {

    public static abstract class AbstractNodeHandler<N, R> implements NodeHandler<N, R> {
        public AbstractNodeHandler() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        public boolean b(Object r3) {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        public void c(Object r3) {
        }
    }

    public static abstract class CollectingNodeHandler<N, R, C extends Iterable<R>> extends AbstractNodeHandler<N, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Iterable f90627a;

        private static /* synthetic */ void d(int r7) {
            if (r7 == 1) goto L5;
            String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        L7:
            if (r7 == 1) goto L9;
            int r4 = 3;
        L10:
            Object[] r5 = new Object[r4];
            if (r7 == 1) goto L13;
            r5[0] = "result";
        L14:
            if (r7 == 1) goto L16;
            r5[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
        L17:
            if (r7 == 1) goto L19;
            r5[2] = "<init>";
        L19:
            String r6 = String.format(r3, r5);
            if (r7 == 1) goto L23;
            throw new IllegalArgumentException(r6);
        L23:
            throw new IllegalStateException(r6);
        L16:
            r5[1] = "result";
            goto L17
        L13:
            r5[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            goto L14
        L9:
            r4 = 2;
            goto L10
        L5:
            r3 = "@NotNull method %s.%s must not return null";
            goto L7
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        public /* bridge */ /* synthetic */ Object a() {
            return e();
        }

        public Iterable e() {
            Iterable r3 = this.f90627a;
            if (r3 != null) goto L5;
            d(1);
        L5:
            return r3;
        }
    }

    public interface Neighbors<N> {
        Iterable a(Object r3);
    }

    public interface NodeHandler<N, R> {
        Object a();

        boolean b(Object r3);

        void c(Object r3);
    }

    public static abstract class NodeHandlerWithListResult<N, R> extends CollectingNodeHandler<N, R, LinkedList<R>> {
    }

    public interface Visited<N> {
        boolean a(Object r3);
    }

    public static class VisitedWithSet<N> implements Visited<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f90628a;

        public VisitedWithSet() {
            this(new HashSet());
        }

        private static /* synthetic */ void b(int r3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"}));
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Visited
        public boolean a(Object r3) {
            return this.f90628a.add(r3);
        }

        public VisitedWithSet(Set r3) {
            if (r3 != null) goto L4;
            b(0);
        L4:
            this.f90628a = r3;
        }
    }

    private static /* synthetic */ void a(int r3) {
        Object[] r4 = new Object[3];
        switch(r3) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L4;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L4;
            case 8: goto L10;
            case 9: goto L7;
            case 10: goto L6;
            case 11: goto L10;
            case 12: goto L9;
            case 13: goto L8;
            case 14: goto L6;
            case 15: goto L10;
            case 16: goto L9;
            case 17: goto L4;
            case 18: goto L10;
            case 19: goto L9;
            case 20: goto L4;
            case 21: goto L10;
            case 22: goto L5;
            case 23: goto L10;
            case 24: goto L9;
            case 25: goto L8;
            default: goto L4;
        };
    L4:
        r4[0] = "nodes";
    L11:
        r4[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch(r3) {
            case 7: goto L17;
            case 8: goto L17;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L16;
            case 14: goto L16;
            case 15: goto L16;
            case 16: goto L16;
            case 17: goto L15;
            case 18: goto L15;
            case 19: goto L15;
            case 20: goto L15;
            case 21: goto L15;
            case 22: goto L14;
            case 23: goto L14;
            case 24: goto L14;
            case 25: goto L14;
            default: goto L13;
        };
    L13:
        r4[2] = "dfs";
    L19:
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", r4));
    L14:
        r4[2] = "doDfs";
        goto L19
    L15:
        r4[2] = "topologicalOrder";
        goto L19
    L16:
        r4[2] = "dfsFromNode";
        goto L19
    L17:
        r4[2] = "ifAny";
        goto L19
    L5:
        r4[0] = "current";
        goto L11
    L6:
        r4[0] = "node";
        goto L11
    L7:
        r4[0] = "predicate";
        goto L11
    L8:
        r4[0] = "handler";
        goto L11
    L9:
        r4[0] = "visited";
        goto L11
    L10:
        r4[0] = "neighbors";
        goto L11
    }

    public static Object b(Collection r3, Neighbors r4, NodeHandler r5) {
        if (r3 != null) goto L4;
        a(4);
    L4:
        if (r4 != null) goto L6;
        a(5);
    L6:
        if (r5 != null) goto L9;
        a(6);
    L9:
        return c(r3, r4, new VisitedWithSet(), r5);
    }

    public static Object c(Collection r3, Neighbors r4, Visited r5, NodeHandler r6) {
        if (r3 != null) goto L4;
        a(0);
    L4:
        if (r4 != null) goto L6;
        a(1);
    L6:
        if (r5 != null) goto L8;
        a(2);
    L8:
        if (r6 != null) goto L10;
        a(3);
    L10:
        Iterator r7 = r3.iterator();
    L12:
        if (r7.hasNext() == false) goto L15;
        d(r7.next(), r4, r5, r6);
        goto L12
    L15:
        return r6.a();
    }

    public static void d(Object r3, Neighbors r4, Visited r5, NodeHandler r6) {
        if (r3 != null) goto L4;
        a(22);
    L4:
        if (r4 != null) goto L6;
        a(23);
    L6:
        if (r5 != null) goto L8;
        a(24);
    L8:
        if (r6 != null) goto L11;
        a(25);
    L11:
        if (r5.a(r3) == true) goto L14;
        return;
    L14:
        if (r6.b(r3) == true) goto L16;
        return;
    L16:
        Iterator r7 = r4.a(r3).iterator();
    L18:
        if (r7.hasNext() == false) goto L20;
        d(r7.next(), r4, r5, r6);
        goto L18
    L20:
        r6.c(r3);
    }

    public static Boolean e(Collection r3, Neighbors r4, final Function1 r5) {
        if (r3 != null) goto L4;
        a(7);
    L4:
        if (r4 != null) goto L6;
        a(8);
    L6:
        if (r5 != null) goto L8;
        a(9);
    L8:
        final boolean[] r6 = new boolean[1];
        return (Boolean) b(r3, r4, new AnonymousClass1(r5, r6));
    }
}
