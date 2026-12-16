package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class A1<T> extends VM<T> {
    public static String[] A02;
    public W7 A00;

    @CheckForNull
    public T A01;

    @CheckForNull
    public abstract T A02();

    static {
        A02 = new String[]{"4RgbJV0qGf8SuHXq5JbmXVV5TyQTNBlb", "gkkZmAAR9MDQllnBNroz6VYWONmMQjLj", "AIiPPrPbjg7pikgxcl7OJblBXNBjo0Mx", "Uxxr4eTHNmfkI7zvU1LXwIl86PSmkM1a", "jdMA63Gsoe0x1K2j56kjKDqID9j7EL7f", "Cm8HYKLz5mThjHCwoFfqtsHmTVMIGWum", "HrfETukxqcJZpxzMZLOtzPP5sJCVTw", "w75sqtxTSmQjCV5Vlri8FwgUAw8RW0"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A1 != com.google.common.collect.AbstractIterator<T> */
    public A1() {
        this.A00 = W7.A05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A1 != com.google.common.collect.AbstractIterator<T> */
    private boolean A00() {
        this.A00 = W7.A04;
        this.A01 = A02();
        if (this.A00 == W7.A03) goto L6;
        this.A00 = W7.A06;
        return true;
    L6:
        String[] r3 = A02;
        String r4 = r3[5];
        String r5 = r3[0];
        if (r4.charAt(21) == r5.charAt(21)) goto L11;
        A02[6] = "bB8pCNLXoRooIlg3oPZENNRQorRGEH";
        return false;
    L11:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A1 != com.google.common.collect.AbstractIterator<T> */
    @CheckForNull
    public final T A01() {
        this.A00 = W7.A03;
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A1 != com.google.common.collect.AbstractIterator<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A00 == W7.A04) goto L9;
        boolean r3 = true;
    L5:
        WZ.A0D(r3);
        switch(this.A00.ordinal()) {
            case 0: goto L11;
            case 1: goto L8;
            case 2: goto L10;
            default: goto L8;
        };
    L10:
        return false;
    L11:
        return true;
    L8:
        return A00();
    L9:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.A1 != com.google.common.collect.AbstractIterator<T> */
    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        if (hasNext() == false) goto L7;
        this.A00 = W7.A05;
        T r3 = (T) VW.A01(this.A01);
        this.A01 = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }
}
