package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.errorprone.annotations.Immutable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@Beta
@ElementTypesAreNonnullByDefault
public final class ElementOrder<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f37321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator f37322b;

    /* JADX INFO: renamed from: com.google.common.graph.ElementOrder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37323a = null;

        static {
            int[] r3 = new int[Type.values().length];
            f37323a = r3;
            r3[Type.f37324a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f37323a[Type.f37326c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f37323a[Type.f37325b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f37323a[Type.f37327d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum Type extends Enum<Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Type f37324a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Type f37325b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Type f37326c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Type f37327d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Type[] f37328e = null;

        static {
            f37324a = new Type("UNORDERED", 0);
            f37325b = new Type("STABLE", 1);
            f37326c = new Type("INSERTION", 2);
            f37327d = new Type("SORTED", 3);
            f37328e = d();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Type[] d() {
            return new Type[]{f37324a, f37325b, f37326c, f37327d};
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) f37328e.clone();
        }
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ElementOrder) == true) goto L8;
        return false;
    L8:
        ElementOrder r6 = (ElementOrder) r5;
        if (this.f37321a == r6.f37321a) goto L11;
    L13:
        return false;
    L11:
        if (Objects.a(this.f37322b, r6.f37322b) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.b(new Object[]{this.f37321a, this.f37322b});
    }

    public String toString() {
        MoreObjects.ToStringHelper r3 = MoreObjects.c(this).d("type", this.f37321a);
        Comparator r4 = this.f37322b;
        if (r4 == null) goto L6;
        r3.d("comparator", r4);
    L6:
        return r3.toString();
    }
}
