package com.bytedance.adsdk.ugeno.lej;

import android.icu.number.FormattedNumber;
import android.icu.number.FractionPrecision;
import android.icu.number.LocalizedNumberFormatter;
import android.icu.number.Notation;
import android.icu.text.NumberFormat;
import android.icu.util.Currency;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import h.a;
import h.b;
import h.c;
import h.d;
import h.e;
import h.f;
import h.g;
import h.h;
import h.i;
import h.j;
import h.k;
import h.l;
import h.m;
import h.n;
import h.o;
import h.p;
import h.q;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private static FormattedNumber lej(BigDecimal r5, String r6, Locale r7, int r8, int r9, int r10) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 30) goto L24;
        Currency r11 = Currency.getInstance(r6);
        Notation r4 = i.a();
        if (r9 != 1) goto L8;
        r4 = i.a();
    L12:
        FractionPrecision r12 = d.a(r10);
        LocalizedNumberFormatter r13 = k.a(l.a(k.a(j.a(k.a(g.a(k.a(f.a(e.a(r7), r11)), r4)), r12)), RoundingMode.HALF_UP));
        if (r8 != 1) goto L15;
        LocalizedNumberFormatter r14 = k.a(n.a(r13, m.a()));
    L23:
        return b.a(r14, r5);
    L15:
        if (r8 != 3) goto L17;
        r14 = k.a(n.a(r13, o.a()));
        goto L23
    L17:
        if (r8 == 4) goto L19;
        r14 = k.a(n.a(r13, q.a()));
        goto L23
    L19:
        r14 = k.a(n.a(r13, p.a()));
        goto L23
    L8:
        if (r9 != 2) goto L12;
        if (r3 != 30) goto L11;
        r4 = i.a();
        goto L12
    L11:
        r4 = c.a();
        goto L12
    L24:
        return null;
    }

    public static List<lej> nf(BigDecimal r3, String r4, Locale r5, int r6, int r7, int r8) {
        FormattedNumber r9 = lej(r3, r4, r5, r6, r7, r8);     // Catch: Throwable -> L8
        if (r9 == null) goto L7;
        return qam(r9);
    L7:
        return Collections.EMPTY_LIST;
    }

    public static String qam(BigDecimal r3, String r4, Locale r5, int r6, int r7, int r8) {
        FormattedNumber r9 = lej(r3, r4, r5, r6, r7, r8);     // Catch: Throwable -> L8
        if (r9 == null) goto L6;
        return a.a(r9);
    L6:
        return "";
    L11:
        return "";
    }

    private static List<lej> qam(FormattedNumber r7) {
        if (Build.VERSION.SDK_INT < 30) goto L25;
        if (r7 == null) goto L6;
        String r3 = a.a(r7);
        if (r3.isEmpty() == true) goto L10;
        AttributedCharacterIterator r8 = h.a(r7);
        ArrayList r4 = new ArrayList();
        int r5 = r8.getBeginIndex();
    L13:
        if (r5 >= r8.getEndIndex()) goto L23;
        r8.setIndex(r5);
        int r6 = r8.getRunStart();
        int r9 = r8.getRunLimit();
        Iterator<AttributedCharacterIterator.Attribute> r10 = r8.getAttributes().keySet().iterator();
    L16:
        if (r10.hasNext() == false) goto L20;
        AttributedCharacterIterator.Attribute r11 = r10.next();
        if ((r11 instanceof NumberFormat.Field) == false) goto L16;
        NumberFormat.Field r12 = (NumberFormat.Field) r11;
    L21:
        r4.add(new lej(qam(r12), r3.substring(r6, r9), r6, r9));
        r5 = r9;
        goto L13
    L20:
        r12 = null;
        goto L21
    L23:
        return qam(r4);
    L10:
        return Collections.EMPTY_LIST;
    L6:
        return Collections.EMPTY_LIST;
    L25:
        return Collections.EMPTY_LIST;
    }

    private static String qam(NumberFormat.Field r3) {
        if (r3 != null) goto L6;
        return "literal";
    L6:
        if (r3.toString().toLowerCase().contains("compact") == false) goto L9;
        return "compact";
    L9:
        if (r3.equals(NumberFormat.Field.CURRENCY) == false) goto L13;
        return "currency";
    L13:
        if (r3.equals(NumberFormat.Field.INTEGER) == false) goto L15;
        return TypedValues.Custom.S_INT;
    L15:
        if (r3.equals(NumberFormat.Field.GROUPING_SEPARATOR) == false) goto L17;
        return TypedValues.Custom.S_INT;
    L17:
        if (r3.equals(NumberFormat.Field.SIGN) == false) goto L20;
        return TypedValues.Custom.S_INT;
    L20:
        if (r3.equals(NumberFormat.Field.FRACTION) == false) goto L22;
        return "fraction";
    L22:
        if (r3.equals(NumberFormat.Field.DECIMAL_SEPARATOR) == true) goto L29;
        return "literal";
    L29:
        return "fraction";
    }

    private static List<lej> qam(List<lej> r13) {
        if (r13 == null) goto L53;
        if (r13.isEmpty() == true) goto L53;
        ArrayList r3 = new ArrayList();
        lej r4 = r13.get(0);
        lej r5 = new lej(r4.qam(), r4.nf(), r4.lej(), r4.sh());
        int r6 = 1;
    L8:
        if (r6 >= r13.size()) goto L45;
        lej r7 = r13.get(r6);
        if (r5.sh() != r7.lej()) goto L12;
        boolean r8 = true;
    L13:
        boolean r9 = r5.qam().equals(r7.qam());
        String r10 = "currency";
        if (r5.qam().equals("currency") == false) goto L18;
        if (r7.qam().equals("literal") == false) goto L18;
    L21:
        boolean r11 = true;
    L24:
        if (r5.qam().equals("compact") == false) goto L28;
        if (r7.qam().equals("literal") == false) goto L28;
    L31:
        boolean r12 = true;
    L33:
        if (r8 == false) goto L43;
        if (r9 == true) goto L37;
        if (r11 == true) goto L37;
        if (r12 == false) goto L43;
    L37:
        if (r11 == true) goto L42;
        if (r12 == false) goto L41;
        r10 = "compact";
        goto L42
    L41:
        r10 = r5.qam();
    L42:
        r5.qam(r10);
        r5.nf(r5.nf() + r7.nf());
        r5.qam(r7.sh());
    L44:
        r6 = r6 + 1;
    L43:
        r3.add(r5);
        r5 = new lej(r7.qam(), r7.nf(), r7.lej(), r7.sh());
    L28:
        if (r5.qam().equals("literal") == true) goto L30;
    L32:
        r12 = false;
        goto L33
    L30:
        if (r7.qam().equals("compact") == false) goto L32;
    L18:
        if (r5.qam().equals("literal") == true) goto L20;
    L22:
        r11 = false;
        goto L24
    L20:
        if (r7.qam().equals("currency") == false) goto L22;
    L12:
        r8 = false;
        goto L13
    L45:
        r3.add(r5);
        ArrayList r14 = new ArrayList();
        Iterator r15 = r3.iterator();
    L47:
        if (r15.hasNext() == false) goto L51;
        lej r16 = (lej) r15.next();
        if ("literal".equals(r16.qam()) == true) goto L47;
        r14.add(r16);
        goto L47
    L51:
        return r14;
    L53:
        return Collections.EMPTY_LIST;
    }
}
