package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public interface LLRBNode<K, V> {

    public static final enum Color extends Enum<Color> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Color f42964a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Color f42965b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Color[] f42966c = null;

        static {
            Color r3 = new Color("RED", 0);
            f42964a = r3;
            Color r4 = new Color("BLACK", 1);
            f42965b = r4;
            f42966c = new Color[]{r3, r4};
        }

        private Color(String r3, int r4) {
            super(r3, r4);
        }

        public static Color valueOf(String r3) {
            return (Color) Enum.valueOf(Color.class, r3);
        }

        public static Color[] values() {
            return (Color[]) f42966c.clone();
        }
    }

    public static abstract class NodeVisitor<K, V> implements ShortCircuitingNodeVisitor<K, V> {
        public NodeVisitor() {
        }

        public abstract void a(Object r3, Object r4);
    }

    public interface ShortCircuitingNodeVisitor<K, V> {
    }

    void a(NodeVisitor r3);

    LLRBNode b();

    LLRBNode c();

    boolean d();

    LLRBNode e(Object r3, Object r4, Comparator r5);

    LLRBNode f(Object r3, Comparator r4);

    LLRBNode g(Object r3, Object r4, Color r5, LLRBNode r6, LLRBNode r7);

    Object getKey();

    LLRBNode getMax();

    Object getValue();

    LLRBNode h();

    boolean isEmpty();

    int size();
}
