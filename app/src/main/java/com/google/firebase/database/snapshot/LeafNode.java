package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.LeafNode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LeafNode<T extends LeafNode> implements Node {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Node f43657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43658b;

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.LeafNode$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43659a = null;

        static {
            int[] r3 = new int[Node.HashVersion.values().length];
            f43659a = r3;
            r3[Node.HashVersion.f43670a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f43659a[Node.HashVersion.f43671b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    protected static final enum LeafType extends Enum<LeafType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LeafType f43660a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final LeafType f43661b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final LeafType f43662c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final LeafType f43663d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ LeafType[] f43664e = null;

        static {
            f43660a = new LeafType("DeferredValue", 0);
            f43661b = new LeafType("Boolean", 1);
            f43662c = new LeafType(DataTypes.OBJ_NUMBER, 2);
            f43663d = new LeafType("String", 3);
            f43664e = d();
        }

        private LeafType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LeafType[] d() {
            return new LeafType[]{f43660a, f43661b, f43662c, f43663d};
        }

        public static LeafType valueOf(String r3) {
            return (LeafType) Enum.valueOf(LeafType.class, r3);
        }

        public static LeafType[] values() {
            return (LeafType[]) f43664e.clone();
        }
    }

    LeafNode(Node r3) {
        this.f43657a = r3;
    }

    private static int d(LongNode r3, DoubleNode r4) {
        return Double.valueOf(((Long) r3.getValue()).longValue()).compareTo((Double) r4.getValue());
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String D() {
        if (this.f43658b != null) goto L6;
        this.f43658b = Utilities.i(m(Node.HashVersion.f43670a));
    L6:
        return this.f43658b;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public ChildKey M(ChildKey r3) {
        return null;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean U() {
        return true;
    }

    protected abstract int a(LeafNode r3);

    @Override // com.google.firebase.database.snapshot.Node
    public Iterator a0() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node c(Path r3) {
        if (r3.isEmpty() == false) goto L6;
        return this;
    L6:
        if (r3.s().s() == false) goto L10;
        return this.f43657a;
    L10:
        return EmptyNode.l();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Node r3) {
        return e(r3);
    }

    public int e(Node r4) {
        if (r4.isEmpty() == false) goto L7;
        return 1;
    L7:
        if ((r4 instanceof ChildrenNode) == false) goto L9;
        return -1;
    L9:
        Utilities.g(r4.U(), "Node is not leaf node!");
        if ((this instanceof LongNode) == false) goto L16;
        if ((r4 instanceof DoubleNode) == false) goto L16;
        return d((LongNode) this, (DoubleNode) r4);
    L16:
        if ((this instanceof DoubleNode) == false) goto L22;
        if ((r4 instanceof LongNode) == false) goto L22;
        return d((LongNode) r4, (DoubleNode) this) * (-1);
    L22:
        return i((LeafNode) r4);
    }

    protected abstract LeafType f();

    @Override // com.google.firebase.database.snapshot.Node
    public int getChildCount() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node getPriority() {
        return this.f43657a;
    }

    protected String h(Node.HashVersion r4) {
        int r3 = AnonymousClass1.f43659a[r4.ordinal()];
        if (r3 == 1) goto L10;
        if (r3 == 2) goto L10;
        throw new IllegalArgumentException("Unknown hash version: " + r4);
    L10:
        if (this.f43657a.isEmpty() == false) goto L14;
        return "";
    L14:
        return "priority:" + this.f43657a.m(r4) + ":";
    }

    protected int i(LeafNode r4) {
        LeafType r3 = f();
        LeafType r5 = r4.f();
        if (r3.equals(r5) == false) goto L7;
        return a(r4);
    L7:
        return r3.compareTo(r5);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node j(Path r4, Node r5) {
        ChildKey r3 = r4.s();
        if (r3 != null) goto L6;
        return r5;
    L6:
        if (r5.isEmpty() == true) goto L8;
    L10:
        boolean r6 = true;
        if (r4.s().s() == true) goto L13;
    L16:
        Utilities.f(r6);
        return q(r3, EmptyNode.l().j(r4.w(), r5));
    L13:
        if (r4.size() == 1) goto L16;
        r6 = false;
        goto L16
    L8:
        if (r3.s() == true) goto L10;
        return this;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node n(ChildKey r3) {
        if (r3.s() == false) goto L7;
        return this.f43657a;
    L7:
        return EmptyNode.l();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Node q(ChildKey r3, Node r4) {
        if (r3.s() == false) goto L7;
        return h0(r4);
    L7:
        if (r4.isEmpty() == false) goto L10;
        return this;
    L10:
        return EmptyNode.l().q(r3, r4).h0(this.f43657a);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object r(boolean r3) {
        if (r3 == false) goto L9;
        if (this.f43657a.isEmpty() == true) goto L9;
        HashMap r4 = new HashMap();
        r4.put(".value", getValue());
        r4.put(".priority", this.f43657a.getValue());
        return r4;
    L9:
        return getValue();
    }

    public String toString() {
        String r3 = r(true).toString();
        if (r3.length() > 100) goto L6;
        return r3;
    L6:
        return r3.substring(0, 100) + "...";
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean w0(ChildKey r3) {
        return false;
    }
}
