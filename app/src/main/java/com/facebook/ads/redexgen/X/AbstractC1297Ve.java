package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1297Ve {
    public static int A00(@CheckForNull List<?> list, Object element) {
        if ((list instanceof RandomAccess) == true) goto L5;
        ListIterator<?> r3 = list.listIterator();
    L8:
        if (r3.hasNext() == false) goto L13;
        if (A5.A01(element, r3.next()) == false) goto L8;
        return r3.previousIndex();
    L13:
        return -1;
    L5:
        return A02(list, element);
    }

    public static int A01(@CheckForNull List<?> list, Object element) {
        if ((list instanceof RandomAccess) == true) goto L5;
        ListIterator<?> r3 = list.listIterator(list.size());
    L8:
        if (r3.hasPrevious() == false) goto L13;
        if (A5.A01(element, r3.previous()) == false) goto L8;
        return r3.nextIndex();
    L13:
        return -1;
    L5:
        return A03(list, element);
    }

    public static int A02(@CheckForNull List<?> list, Object element) {
        int r3 = list.size();
        if (element != null) goto L10;
        int i3 = 0;
    L5:
        if (i3 >= r3) goto L16;
        if (list.get(i3) == null) goto L8;
        i3 = i3 + 1;
        goto L5
    L8:
        return i3;
    L16:
        return -1;
    L10:
        int i4 = 0;
    L11:
        if (i4 >= r3) goto L22;
        if (element.equals(list.get(i4)) == true) goto L14;
        i4 = i4 + 1;
        goto L11
    L14:
        return i4;
    L22:
        return -1;
    }

    public static int A03(@CheckForNull List<?> list, Object element) {
        if (element != null) goto L9;
        int r3 = list.size() - 1;
    L4:
        if (r3 < 0) goto L15;
        if (list.get(r3) == null) goto L7;
        r3 = r3 - 1;
        goto L4
    L7:
        return r3;
    L15:
        return -1;
    L9:
        int i3 = list.size();
        int r4 = i3 - 1;
    L10:
        if (r4 < 0) goto L21;
        if (element.equals(list.get(r4)) == true) goto L13;
        r4 = r4 - 1;
        goto L10
    L13:
        return r4;
    L21:
        return -1;
    }

    public static <E> ArrayList<E> A04() {
        return new ArrayList();
    }

    public static <E> ArrayList<E> A05(Iterator<? extends E> elements) {
        ArrayList<E> list = A04();
        AbstractC1298Vf.A0A(list, elements);
        return list;
    }

    public static boolean A06(@CheckForNull List<?> thisList, Object other) {
        if (other != WZ.A04(thisList)) goto L6;
        return true;
    L6:
        if ((other instanceof List) == true) goto L8;
        return false;
    L8:
        List<?> thisList2 = (List) other;
        int size = thisList.size();
        if (size == thisList2.size()) goto L12;
        return false;
    L12:
        if ((thisList instanceof RandomAccess) == false) goto L23;
        if ((thisList2 instanceof RandomAccess) == false) goto L23;
        int r3 = 0;
    L16:
        if (r3 >= size) goto L21;
        if (A5.A01(thisList.get(r3), thisList2.get(r3)) == false) goto L19;
        r3 = r3 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L23:
        return AbstractC1298Vf.A0F(thisList.iterator(), thisList2.iterator());
    }
}
