package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public interface Node extends Comparable<Node>, Iterable<NamedNode> {
    public static final ChildrenNode np = null;

    public static final enum HashVersion extends Enum<HashVersion> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashVersion f43670a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashVersion f43671b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ HashVersion[] f43672c = null;

        static {
            f43670a = new HashVersion("V1", 0);
            f43671b = new HashVersion("V2", 1);
            f43672c = d();
        }

        private HashVersion(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ HashVersion[] d() {
            return new HashVersion[]{f43670a, f43671b};
        }

        public static HashVersion valueOf(String r3) {
            return (HashVersion) Enum.valueOf(HashVersion.class, r3);
        }

        public static HashVersion[] values() {
            return (HashVersion[]) f43672c.clone();
        }
    }

    static {
        np = new AnonymousClass1();
    }

    String D();

    ChildKey M(ChildKey r3);

    boolean U();

    Iterator a0();

    Node c(Path r3);

    int getChildCount();

    Node getPriority();

    Object getValue();

    Node h0(Node r3);

    boolean isEmpty();

    Node j(Path r3, Node r4);

    String m(HashVersion r3);

    Node n(ChildKey r3);

    Node q(ChildKey r3, Node r4);

    Object r(boolean r3);

    boolean w0(ChildKey r3);
}
