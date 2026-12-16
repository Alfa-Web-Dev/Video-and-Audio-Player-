package org.jsoup.nodes;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes6.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f98997d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f98999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f99000c;

    private static class Dataset extends AbstractMap<String, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Attributes f99003a;

        private class DatasetIterator implements Iterator<Map.Entry<String, String>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Iterator f99004a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Attribute f99005b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Dataset f99006c;

            private DatasetIterator(Dataset r3) {
                this.f99006c = r3;
                this.f99004a = Dataset.a(r3).iterator();
            }

            public Map.Entry b() {
                return new Attribute(this.f99005b.c().substring(5), this.f99005b.e());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
            L3:
                if (this.f99004a.hasNext() == false) goto L8;
                Attribute r3 = (Attribute) this.f99004a.next();
                this.f99005b = r3;
                if (r3.j() == false) goto L3;
                return true;
            L8:
                return false;
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Map.Entry<String, String> next() {
                return b();
            }

            @Override // java.util.Iterator
            public void remove() {
                Dataset.a(this.f99006c).P(this.f99005b.c());
            }

            /* synthetic */ DatasetIterator(Dataset r3, AnonymousClass1 r4) {
                this(r3);
            }
        }

        private class EntrySet extends AbstractSet<Map.Entry<String, String>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dataset f99007a;

            private EntrySet(Dataset r3) {
                this.f99007a = r3;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new DatasetIterator(this.f99007a, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                DatasetIterator r3 = new DatasetIterator(this.f99007a, null);
                int r4 = 0;
            L4:
                if (r3.hasNext() == false) goto L6;
                r4 = r4 + 1;
                goto L4
            L6:
                return r4;
            }

            /* synthetic */ EntrySet(Dataset r3, AnonymousClass1 r4) {
                this(r3);
            }
        }

        static /* synthetic */ Attributes a(Dataset r3) {
            return r3.f99003a;
        }

        public String b(String r3, String r4) {
            String r5 = Attributes.g(r3);
            if (this.f99003a.z(r5) == false) goto L5;
            String r6 = this.f99003a.x(r5);
        L6:
            this.f99003a.J(r5, r4);
            return r6;
        L5:
            r6 = null;
            goto L6
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new EntrySet(this, null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
            return b((String) r3, (String) r4);
        }
    }

    static {
        f98997d = new String[0];
    }

    public Attributes() {
        this.f98998a = 0;
        String[] r3 = f98997d;
        this.f98999b = r3;
        this.f99000c = r3;
    }

    private int G(String r3) {
        Validate.e(r3);
        int r4 = 0;
    L4:
        if (r4 >= this.f98998a) goto L9;
        if (r3.equalsIgnoreCase(this.f98999b[r4]) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }

    private void N(int r5) {
        if (r5 < this.f98998a) goto L5;
        boolean r3 = true;
    L6:
        Validate.a(r3);
        int r4 = (this.f98998a - r5) - 1;
        if (r4 <= 0) goto L9;
        String[] r6 = this.f98999b;
        int r7 = r5 + 1;
        System.arraycopy(r6, r7, r6, r5, r4);
        String[] r8 = this.f99000c;
        System.arraycopy(r8, r7, r8, r5, r4);
    L9:
        int r9 = this.f98998a - 1;
        this.f98998a = r9;
        this.f98999b[r9] = null;
        this.f99000c[r9] = null;
        return;
    L5:
        r3 = false;
        goto L6
    }

    static /* synthetic */ int e(Attributes r3) {
        return r3.f98998a;
    }

    static /* synthetic */ void f(Attributes r3, int r4) {
        r3.N(r4);
    }

    static /* synthetic */ String g(String r3) {
        return w(r3);
    }

    private void h(String r3, String r4) {
        o(this.f98998a + 1);
        String[] r5 = this.f98999b;
        int r6 = this.f98998a;
        r5[r6] = r3;
        this.f99000c[r6] = r4;
        this.f98998a = r6 + 1;
    }

    private void o(int r4) {
        if (r4 < this.f98998a) goto L5;
        boolean r3 = true;
    L6:
        Validate.b(r3);
        String[] r5 = this.f98999b;
        int r6 = r5.length;
        if (r6 < r4) goto L9;
        return;
    L9:
        int r7 = 4;
        if (r6 < 4) goto L12;
        r7 = this.f98998a * 2;
    L12:
        if (r4 > r7) goto L15;
        r4 = r7;
    L15:
        this.f98999b = v(r5, r4);
        this.f99000c = v(this.f99000c, r4);
        return;
    L5:
        r3 = false;
        goto L6
    }

    static String s(String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3;
    }

    private static String[] v(String[] r3, int r4) {
        String[] r5 = new String[r4];
        System.arraycopy(r3, 0, r5, 0, Math.min(r3.length, r4));
        return r5;
    }

    private static String w(String r3) {
        return "data-" + r3;
    }

    public boolean A(String r3) {
        if (G(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public String C() {
        StringBuilder r3 = new StringBuilder();
        E(r3, new Document("").w0());     // Catch: IOException -> L6
        return r3.toString();
    L6:
        e = move-exception;
        throw new SerializationException(e);
    }

    final void E(Appendable r11, Document.OutputSettings r12) {
        int r3 = this.f98998a;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        String r5 = this.f98999b[r4];
        String r6 = this.f99000c[r4];
        r11.append(TokenParser.SP).append(r5);
        if (Attribute.n(r5, r6, r12) == true) goto L10;
        r11.append("=\"");
        if (r6 != null) goto L9;
        r6 = "";
    L9:
        Appendable r7 = r11;
        Document.OutputSettings r8 = r12;
        Entities.d(r7, r6, r8, true, false, false);
        r7.append(TokenParser.DQUOTE);
    L11:
        r4 = r4 + 1;
        r11 = r7;
        r12 = r8;
        goto L3
    L10:
        r7 = r11;
        r8 = r12;
        goto L11
    }

    int F(String r3) {
        Validate.e(r3);
        int r4 = 0;
    L4:
        if (r4 >= this.f98998a) goto L9;
        if (r3.equals(this.f98999b[r4]) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }

    public Attributes J(String r3, String r4) {
        int r5 = F(r3);
        if (r5 == (-1)) goto L6;
        this.f99000c[r5] = r4;
        return this;
    L6:
        h(r3, r4);
        return this;
    }

    public Attributes L(Attribute r3) {
        Validate.e(r3);
        J(r3.c(), r3.e());
        r3.f98996c = this;
        return this;
    }

    public void P(String r3) {
        int r4 = F(r3);
        if (r4 == (-1)) goto L6;
        N(r4);
        return;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return u();
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L18;
        Attributes r5 = (Attributes) r4;
        if (this.f98998a == r5.f98998a) goto L14;
        return false;
    L14:
        if (Arrays.equals(this.f98999b, r5.f98999b) == true) goto L17;
        return false;
    L17:
        return Arrays.equals(this.f99000c, r5.f99000c);
    }

    public int hashCode() {
        return (((this.f98998a * 31) + Arrays.hashCode(this.f98999b)) * 31) + Arrays.hashCode(this.f99000c);
    }

    public void i(Attributes r3) {
        if (r3.size() == 0) goto L9;
        o(this.f98998a + r3.f98998a);
        Iterator<Attribute> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        L(r4.next());
        goto L7
    L11:
        return;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new AnonymousClass1(this);
    }

    public List l() {
        ArrayList r3 = new ArrayList(this.f98998a);
        int r4 = 0;
    L4:
        if (r4 >= this.f98998a) goto L11;
        if (this.f99000c[r4] != null) goto L8;
        Cloneable r5 = new BooleanAttribute(this.f98999b[r4]);
    L9:
        r3.add(r5);
        r4 = r4 + 1;
        goto L4
    L8:
        r5 = new Attribute(this.f98999b[r4], this.f99000c[r4], this);
        goto L9
    L11:
        return Collections.unmodifiableList(r3);
    }

    public int size() {
        return this.f98998a;
    }

    public String toString() {
        return C();
    }

    public Attributes u() {
        Attributes r3 = (Attributes) super.clone();     // Catch: CloneNotSupportedException -> L5
        r3.f98998a = this.f98998a;
        this.f98999b = v(this.f98999b, this.f98998a);
        this.f99000c = v(this.f99000c, this.f98998a);
        return r3;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public String x(String r3) {
        int r4 = F(r3);
        if (r4 != (-1)) goto L7;
        return "";
    L7:
        return s(this.f99000c[r4]);
    }

    public String y(String r3) {
        int r4 = G(r3);
        if (r4 != (-1)) goto L7;
        return "";
    L7:
        return s(this.f99000c[r4]);
    }

    public boolean z(String r3) {
        if (F(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
