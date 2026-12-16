package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.DoNotMock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
@DoNotMock
public abstract class Traverser<N> {

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$1, reason: invalid class name */
    class AnonymousClass1 extends Traverser<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SuccessorsFunction f37372a;

        @Override // com.google.common.graph.Traverser
        Traversal a() {
            return Traversal.b(this.f37372a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$2, reason: invalid class name */
    class AnonymousClass2 extends Traverser<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SuccessorsFunction f37373a;

        @Override // com.google.common.graph.Traverser
        Traversal a() {
            return Traversal.c(this.f37373a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$3, reason: invalid class name */
    class AnonymousClass3 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f37374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f37375b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f37375b.a().a(this.f37374a.o());
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$4, reason: invalid class name */
    class AnonymousClass4 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f37376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f37377b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f37377b.a().e(this.f37376a.o());
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$5, reason: invalid class name */
    class AnonymousClass5 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f37378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f37379b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f37379b.a().d(this.f37378a.o());
        }
    }

    private static abstract enum InsertionOrder extends Enum<InsertionOrder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InsertionOrder f37380a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final InsertionOrder f37381b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ InsertionOrder[] f37382c = null;

        static {
            final String r3 = "FRONT";
            final int r4 = 0;
            f37380a = new AnonymousClass1(r3, r4);
            final String r5 = "BACK";
            final int r6 = 1;
            f37381b = new AnonymousClass2(r5, r6);
            f37382c = d();
        }

        private InsertionOrder(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ InsertionOrder[] d() {
            return new InsertionOrder[]{f37380a, f37381b};
        }

        public static InsertionOrder valueOf(String r3) {
            return (InsertionOrder) Enum.valueOf(InsertionOrder.class, r3);
        }

        public static InsertionOrder[] values() {
            return (InsertionOrder[]) f37382c.clone();
        }

        abstract void f(Deque r3, Object r4);

        /* synthetic */ InsertionOrder(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    private static abstract class Traversal<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SuccessorsFunction f37383a;

        Traversal(SuccessorsFunction r3) {
            this.f37383a = r3;
        }

        static Traversal b(final SuccessorsFunction r3) {
            final HashSet r4 = new HashSet();
            return new AnonymousClass1(r3, r4);
        }

        static Traversal c(final SuccessorsFunction r3) {
            return new AnonymousClass2(r3);
        }

        private Iterator f(Iterator r3, final InsertionOrder r4) {
            final ArrayDeque r5 = new ArrayDeque();
            r5.add(r3);
            return new AnonymousClass3(this, r5, r4);
        }

        final Iterator a(Iterator r3) {
            return f(r3, InsertionOrder.f37381b);
        }

        final Iterator d(Iterator r3) {
            final ArrayDeque r4 = new ArrayDeque();
            final ArrayDeque r5 = new ArrayDeque();
            r5.add(r3);
            return new AnonymousClass4(this, r5, r4);
        }

        final Iterator e(Iterator r3) {
            return f(r3, InsertionOrder.f37380a);
        }

        abstract Object g(Deque r3);
    }

    abstract Traversal a();
}
