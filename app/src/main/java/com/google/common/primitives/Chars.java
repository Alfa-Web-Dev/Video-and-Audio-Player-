package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Chars {

    @GwtCompatible
    private static class CharArrayAsList extends AbstractList<Character> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final char[] f37824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37826c;

        CharArrayAsList(char[] r3, int r4, int r5) {
            this.f37824a = r3;
            this.f37825b = r4;
            this.f37826c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Character) == true) goto L5;
            return false;
        L5:
            if (Chars.a(this.f37824a, ((Character) r4).charValue(), this.f37825b, this.f37826c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Character d(int r3) {
            Preconditions.r(r3, size());
            return Character.valueOf(this.f37824a[this.f37825b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof CharArrayAsList) == false) goto L18;
            CharArrayAsList r9 = (CharArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37824a[this.f37825b + r4] != r9.f37824a[r9.f37825b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Character f(int r4, Character r5) {
            Preconditions.r(r4, size());
            char[] r3 = this.f37824a;
            int r6 = this.f37825b;
            char r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Character) Preconditions.t(r5)).charValue();
            return Character.valueOf(r7);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37825b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37826c) goto L6;
            r4 = (r4 * 31) + Chars.g(this.f37824a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Character) == false) goto L8;
            int r5 = Chars.a(this.f37824a, ((Character) r4).charValue(), this.f37825b, this.f37826c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37825b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Character) == false) goto L8;
            int r5 = Chars.b(this.f37824a, ((Character) r4).charValue(), this.f37825b, this.f37826c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37825b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Character) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37826c - this.f37825b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            char[] r3 = this.f37824a;
            int r6 = this.f37825b;
            return new CharArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 3);
            r3.append('[');
            r3.append(this.f37824a[this.f37825b]);
            int r4 = this.f37825b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37826c) goto L6;
            r3.append(", ");
            r3.append(this.f37824a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<char[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37827a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37828b = null;

        static {
            f37827a = new LexicographicalComparator("INSTANCE", 0);
            f37828b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37827a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37828b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(char[] r3, char[] r4) {
            return f(r3, r4);
        }

        public int f(char[] r5, char[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = Chars.d(r5[r4], r6[r4]);
            if (r7 != 0) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r7;
        L9:
            return r5.length - r6.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Chars.lexicographicalComparator()";
        }
    }

    static /* synthetic */ int a(char[] r3, char r4, int r5, int r6) {
        return h(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(char[] r3, char r4, int r5, int r6) {
        return i(r3, r4, r5, r6);
    }

    public static char c(long r3) {
        char r4 = (char) r3;
        if (r4 != r3) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.i(r5, "Out of range: %s", r3);
        return r4;
    L5:
        r5 = false;
        goto L6
    }

    public static int d(char r3, char r4) {
        return r3 - r4;
    }

    public static boolean e(char[] r4, char r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r4[r6] == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static char f(byte r3, byte r4) {
        return (char) ((r3 << 8) | (r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public static int g(char r3) {
        return r3;
    }

    private static int h(char[] r3, char r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L7;
        if (r3[r5] == r4) goto L5;
        r5 = r5 + 1;
        goto L2
    L5:
        return r5;
    L7:
        return -1;
    }

    private static int i(char[] r3, char r4, int r5, int r6) {
        int r7 = r6 - 1;
    L3:
        if (r7 < r5) goto L8;
        if (r3[r7] == r4) goto L6;
        r7 = r7 - 1;
        goto L3
    L6:
        return r7;
    L8:
        return -1;
    }
}
