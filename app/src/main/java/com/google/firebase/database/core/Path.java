package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Path implements Iterable<ChildKey>, Comparable<Path> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Path f43181d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ChildKey[] f43182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43184c;

    static {
        f43181d = new Path("");
    }

    public Path(ChildKey... r6) {
        this.f43182a = (ChildKey[]) Arrays.copyOf(r6, r6.length);
        this.f43183b = 0;
        this.f43184c = r6.length;
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (r6[r4] == null) goto L7;
        boolean r5 = true;
    L8:
        Utilities.g(r5, "Can't construct a path with a null value!");
        r4 = r4 + 1;
        goto L3
    L7:
        r5 = false;
        goto L8
    }

    static /* synthetic */ int a(Path r3) {
        return r3.f43183b;
    }

    static /* synthetic */ int d(Path r3) {
        return r3.f43184c;
    }

    static /* synthetic */ ChildKey[] e(Path r3) {
        return r3.f43182a;
    }

    public static Path p() {
        return f43181d;
    }

    public static Path v(Path r3, Path r4) {
        ChildKey r5 = r3.s();
        ChildKey r6 = r4.s();
        if (r5 != null) goto L6;
        return r4;
    L6:
        if (r5.equals(r6) == false) goto L10;
        return v(r3.w(), r4.w());
    L10:
        throw new DatabaseException("INTERNAL ERROR: " + r4 + " is not contained in " + r3);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Path r3) {
        return k(r3);
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof Path) == true) goto L6;
        return false;
    L6:
        if (this != r7) goto L8;
        return true;
    L8:
        Path r8 = (Path) r7;
        if (size() == r8.size()) goto L11;
        return false;
    L11:
        int r3 = this.f43183b;
        int r4 = r8.f43183b;
    L13:
        if (r3 >= this.f43184c) goto L20;
        if (r4 >= r8.f43184c) goto L20;
        if (this.f43182a[r3].equals(r8.f43182a[r4]) == false) goto L18;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L13
    L18:
        return false;
    L20:
        return true;
    }

    public List f() {
        ArrayList r3 = new ArrayList(size());
        Iterator<ChildKey> r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.next().d());
        goto L4
    L6:
        return r3;
    }

    public Path h(Path r7) {
        int r3 = size() + r7.size();
        ChildKey[] r4 = new ChildKey[r3];
        System.arraycopy(this.f43182a, this.f43183b, r4, 0, size());
        System.arraycopy(r7.f43182a, r7.f43183b, r4, size(), r7.size());
        return new Path(r4, 0, r3);
    }

    public int hashCode() {
        int r3 = this.f43183b;
        int r4 = 0;
    L4:
        if (r3 >= this.f43184c) goto L6;
        r4 = (r4 * 37) + this.f43182a[r3].hashCode();
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    public Path i(ChildKey r7) {
        int r3 = size();
        int r4 = r3 + 1;
        ChildKey[] r5 = new ChildKey[r4];
        System.arraycopy(this.f43182a, this.f43183b, r5, 0, r3);
        r5[r3] = r7;
        return new Path(r5, 0, r4);
    }

    public boolean isEmpty() {
        if (this.f43183b < this.f43184c) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<ChildKey> iterator() {
        return new AnonymousClass1(this);
    }

    public int k(Path r5) {
        int r3 = this.f43183b;
        int r4 = r5.f43183b;
    L3:
        int r6 = this.f43184c;
        if (r3 >= r6) goto L11;
        if (r4 >= r5.f43184c) goto L11;
        int r7 = this.f43182a[r3].e(r5.f43182a[r4]);
        if (r7 != 0) goto L9;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L3
    L9:
        return r7;
    L11:
        if (r3 == r6) goto L13;
    L16:
        if (r3 != r6) goto L19;
        return -1;
    L19:
        return 1;
    L13:
        if (r4 != r5.f43184c) goto L16;
        return 0;
    }

    public boolean l(Path r6) {
        if (size() <= r6.size()) goto L5;
        return false;
    L5:
        int r3 = this.f43183b;
        int r4 = r6.f43183b;
    L7:
        if (r3 >= this.f43184c) goto L12;
        if (this.f43182a[r3].equals(r6.f43182a[r4]) == false) goto L10;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public ChildKey o() {
        if (isEmpty() == false) goto L5;
        return null;
    L5:
        return this.f43182a[this.f43184c - 1];
    }

    public ChildKey s() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return this.f43182a[this.f43183b];
    }

    public int size() {
        return this.f43184c - this.f43183b;
    }

    public String toString() {
        if (isEmpty() == false) goto L5;
        return "/";
    L5:
        StringBuilder r3 = new StringBuilder();
        int r4 = this.f43183b;
    L7:
        if (r4 >= this.f43184c) goto L10;
        r3.append("/");
        r3.append(this.f43182a[r4].d());
        r4 = r4 + 1;
        goto L7
    L10:
        return r3.toString();
    }

    public Path u() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return new Path(this.f43182a, this.f43183b, this.f43184c - 1);
    }

    public Path w() {
        int r3 = this.f43183b;
        if (isEmpty() == true) goto L6;
        r3 = r3 + 1;
    L6:
        return new Path(this.f43182a, r3, this.f43184c);
    }

    public String x() {
        if (isEmpty() == false) goto L5;
        return "/";
    L5:
        StringBuilder r3 = new StringBuilder();
        int r4 = this.f43183b;
    L7:
        if (r4 >= this.f43184c) goto L13;
        if (r4 <= this.f43183b) goto L11;
        r3.append("/");
    L11:
        r3.append(this.f43182a[r4].d());
        r4 = r4 + 1;
        goto L7
    L13:
        return r3.toString();
    }

    public Path(List r7) {
        this.f43182a = new ChildKey[r7.size()];
        Iterator r3 = r7.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        this.f43182a[r4] = ChildKey.f((String) r3.next());
        r4 = r4 + 1;
        goto L4
    L6:
        this.f43183b = 0;
        this.f43184c = r7.size();
    }

    public Path(String r8) {
        String[] r9 = r8.split("/", -1);
        int r3 = r9.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (r9[r4].length() <= 0) goto L7;
        r5 = r5 + 1;
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        this.f43182a = new ChildKey[r5];
        int r6 = r9.length;
        int r7 = 0;
        int r10 = 0;
    L9:
        if (r7 >= r6) goto L14;
        String r11 = r9[r7];
        if (r11.length() <= 0) goto L13;
        this.f43182a[r10] = ChildKey.f(r11);
        r10 = r10 + 1;
    L13:
        r7 = r7 + 1;
        goto L9
    L14:
        this.f43183b = 0;
        this.f43184c = this.f43182a.length;
    }

    private Path(ChildKey[] r3, int r4, int r5) {
        this.f43182a = r3;
        this.f43183b = r4;
        this.f43184c = r5;
    }
}
