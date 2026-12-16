package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1298Vf {
    public static byte[] A00;
    public static String[] A01;

    public static String A07(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        if (r9[6].length() != r9[1].length()) goto L6;
        String[] r10 = A01;
        r10[4] = "e39X5axlEPHpWOZwt6dGSAqI6KpvofZo";
        r10[5] = "PyZJSPVIBtkFnrexwHSJUxDm1MLb3Emp";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 92);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A08() {
        A00 = new byte[]{49, 51, 38, 37, 42, 36, 34, 53, 38};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T> boolean A0B(Iterator<T> iterator, WW<? super T> predicate) {
        if (A00(iterator, predicate) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0F(Iterator<?> iterator1, Iterator<?> iterator2) {
    L3:
        if (iterator1.hasNext() == false) goto L11;
        if (iterator2.hasNext() == false) goto L6;
        if (A5.A01(iterator1.next(), iterator2.next()) == true) goto L3;
        return false;
    L6:
        return false;
    L11:
        return !iterator2.hasNext();
    }

    static {
        A01 = new String[]{"9N6fClpvr5LogfhEoC3Ym2ZOcMEkPqse", "x6vATfT7Vf", "aFaZ9dc", "0MkqZTlH9L2nw01RphYptsRi2kX68x5e", "l3MmWfWW1bK2VQW7K4iTAOafgi6wKvuU", "qUnT2LTLLCOBUNZqrcPphJ4Y9y0yxiuE", "FSwRZrZn60", "Ot1RG"};
        A08();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> int A00(Iterator<T> iterator, WW<? super T> predicate) {
        WZ.A05(predicate, A07(0, 9, 101));
        int r4 = 0;
    L3:
        boolean r3 = iterator.hasNext();
        String[] r5 = A01;
        String r6 = r5[3];
        String r7 = r5[0];
        int r8 = r6.charAt(31);
        int i3 = r7.charAt(31);
        if (r8 != i3) goto L6;
        A01[7] = "qkIcI";
        if (r3 == false) goto L15;
        boolean r9 = predicate.A4d(iterator.next());
        if (A01[2].length() == 25) goto L6;
        String[] r10 = A01;
        r10[3] = "KgpdcHP4Qu3Yo9bGKYk4wIx2No7jT03e";
        r10[0] = "fT447mfK0jSIpwOFgxTZmIAvIDIY5xBe";
        if (r9 == true) goto L13;
        r4 = r4 + 1;
        goto L3
    L13:
        return r4;
    L15:
        return -1;
    L6:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> VM<T> A01(final Iterator<T> unfiltered, final WW<? super T> retainIfTrue) {
        WZ.A04(unfiltered);
        WZ.A04(retainIfTrue);
        return new C06314b(unfiltered, retainIfTrue);
    }

    public static <T> Iterator<T> A02() {
        return EnumC1299Vg.A02;
    }

    public static <T> VM<T> A03(@ParametricNullness final T value) {
        return new C07519i(value);
    }

    @CheckForNull
    public static <T> T A04(Iterator<T> iterator) {
        if (iterator.hasNext() == false) goto L6;
        T result = iterator.next();
        iterator.remove();
        return result;
    L6:
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    @ParametricNullness
    public static <T> T A05(Iterator<T> iterator, WW<? super T> predicate) {
        WZ.A04(iterator);
        WZ.A04(predicate);
    L4:
        if (iterator.hasNext() == false) goto L13;
        T r4 = iterator.next();
        boolean r3 = predicate.A4d(r4);
        String[] r5 = A01;
        String r6 = r5[6];
        String r7 = r5[1];
        if (r6.length() != r7.length()) goto L8;
        String[] r8 = A01;
        r8[3] = "TLTDT0em8OPGsvbXN9kIxspoKISGsM7e";
        r8[0] = "UEE5niBFp0Eu5JfZ6Tbd8HeREOlvLCve";
        if (r3 == false) goto L4;
        return r4;
    L8:
        throw new RuntimeException();
    L13:
        throw new NoSuchElementException();
    }

    @ParametricNullness
    public static <T> T A06(@ParametricNullness Iterator<? extends T> iterator, T defaultValue) {
        if (iterator.hasNext() == false) goto L6;
        T defaultValue2 = iterator.next();
        return defaultValue2;
    L6:
        return defaultValue;
    }

    public static void A09(Iterator<?> iterator) {
        WZ.A04(iterator);
    L4:
        if (iterator.hasNext() == false) goto L6;
        iterator.next();
        iterator.remove();
        goto L4
    }

    public static <T> boolean A0A(Collection<T> addTo, Iterator<? extends T> iterator) {
        WZ.A04(addTo);
        WZ.A04(iterator);
        boolean r3 = false;
    L3:
        boolean wasModified = iterator.hasNext();
        if (wasModified == false) goto L6;
        boolean wasModified2 = addTo.add(iterator.next());
        r3 = r3 | wasModified2;
        goto L3
    L6:
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> boolean A0C(Iterator<T> removeFrom, WW<? super T> predicate) {
        WZ.A04(predicate);
        boolean r3 = false;
    L3:
        boolean modified = removeFrom.hasNext();
        if (modified == false) goto L12;
        boolean modified2 = predicate.A4d(removeFrom.next());
        if (modified2 == false) goto L3;
        removeFrom.remove();
        if (A01[2].length() == 25) goto L11;
        String[] r4 = A01;
        r4[3] = "sMZfE14AwjxZOYQOlM9o8PsdLIVrvXme";
        r4[0] = "mLE0wws09Z1jmvTbLn99AUGk1x8kjTve";
        r3 = true;
        goto L3
    L11:
        throw new RuntimeException();
    L12:
        return r3;
    }

    public static boolean A0D(@CheckForNull Iterator<?> iterator, Object element) {
        if (element != null) goto L10;
    L5:
        if (iterator.hasNext() == false) goto L18;
        if (iterator.next() != null) goto L5;
        return true;
    L18:
        return false;
    L10:
        if (iterator.hasNext() == false) goto L27;
        boolean r3 = element.equals(iterator.next());
        String[] r4 = A01;
        String r5 = r4[6];
        String r6 = r4[1];
        if (r5.length() != r6.length()) goto L14;
        A01[7] = "MSXYr";
        if (r3 == false) goto L10;
        return true;
    L14:
        throw new RuntimeException();
    L27:
        return false;
    }

    public static boolean A0E(Iterator<?> removeFrom, Collection<?> elementsToRemove) {
        WZ.A04(elementsToRemove);
        boolean r4 = false;
    L3:
        boolean result = removeFrom.hasNext();
        if (result == false) goto L15;
        Object r3 = removeFrom.next();
        String[] r5 = A01;
        String r6 = r5[3];
        String r7 = r5[0];
        if (r6.charAt(31) != r7.charAt(31)) goto L8;
        String[] r8 = A01;
        r8[6] = "BHcJFk2XLj";
        r8[1] = "0i5THSQWJg";
        boolean result2 = elementsToRemove.contains(r3);
        if (result2 == false) goto L3;
        removeFrom.remove();
        String[] r9 = A01;
        String r10 = r9[4];
        String r11 = r9[5];
        if (r10.charAt(13) != r11.charAt(13)) goto L13;
        String[] r12 = A01;
        r12[4] = "tvqKMKL5Tu5RfYCa2YiDxaKi6ksjwumI";
        r12[5] = "kw1WU0ltlxVitFrDWdz1MX63AdvZ1m2E";
        r4 = false;
        goto L3
    L13:
        String[] r13 = A01;
        r13[4] = "eL5kF2HBDH4ajEUG2G4UVtUleJgFeXO0";
        r13[5] = "Y3CBehoSs3ZNPfORsVFCdKcVWTzjmRHZ";
        r4 = true;
        goto L3
    L8:
        throw new RuntimeException();
    L15:
        return r4;
    }
}
