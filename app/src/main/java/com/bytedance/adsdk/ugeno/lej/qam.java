package com.bytedance.adsdk.ugeno.lej;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.AttributedCharacterIterator;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static List<lej> nf(BigDecimal r3, String r4, Locale r5, int r6, int r7, int r8) {
        DecimalFormat r9 = qam(Currency.getInstance(r4), r5, r6, r7, r8);     // Catch: Throwable -> L4
        return qam(r9.format(r3), r9.formatToCharacterIterator(r3));
    L5:
        return Collections.EMPTY_LIST;
    }

    public static String qam(BigDecimal r3, String r4, Locale r5, int r6, int r7, int r8) {
        return qam(Currency.getInstance(r4), r5, r6, r7, r8).format(r3);
    L4:
        return "";
    }

    private static DecimalFormat qam(Currency r3, Locale r4, int r5, int r6, int r7) {
        DecimalFormat r8 = (DecimalFormat) NumberFormat.getCurrencyInstance(r4);
        r8.setCurrency(r3);
        if (r5 != 1) goto L5;
        DecimalFormatSymbols r9 = r8.getDecimalFormatSymbols();
        r9.setCurrencySymbol(r3.getCurrencyCode());
        r8.setDecimalFormatSymbols(r9);
        String r10 = r8.toPattern();
        if (r10.contains("¤#") == false) goto L13;
    L14:
        r10 = r10.replace("¤#", "¤ #").replace("¤0", "¤ 0");
    L16:
        if (r10.contains("#¤") == false) goto L18;
    L19:
        r10 = r10.replace("#¤", "# ¤").replace("0¤", "0 ¤");
    L21:
        if (r10.contains("¤-#") == false) goto L23;
    L24:
        r10 = r10.replace("¤-#", "¤ -#").replace("¤-0", "¤ -0");
    L26:
        if (r10.contains("-¤#") == false) goto L28;
    L29:
        r10 = r10.replace("-¤#", "- ¤#").replace("-¤0", "- ¤0");
    L30:
        r8.applyPattern(r10);
    L31:
        r8.setMaximumFractionDigits(r7);
        r8.setMinimumFractionDigits(0);
        r8.setRoundingMode(RoundingMode.HALF_UP);
        return r8;
    L28:
        if (r10.contains("-¤0") == false) goto L30;
    L23:
        if (r10.contains("¤-0") == false) goto L26;
    L18:
        if (r10.contains("0¤") == false) goto L21;
    L13:
        if (r10.contains("¤0") == false) goto L16;
    L5:
        if (r5 != 4) goto L31;
        String r11 = r3.getDisplayName(r4);
        r8.applyPattern(((android.icu.text.DecimalFormat) android.icu.text.NumberFormat.getInstance(r4, 6)).toPattern().replace("¤¤¤", "¤").replace("¤¤", "¤"));     // Catch: Throwable -> L33
    L9:
        DecimalFormatSymbols r12 = r8.getDecimalFormatSymbols();
        r12.setCurrencySymbol(r11);
        r8.setDecimalFormatSymbols(r12);
        goto L31
    }

    private static List<lej> qam(String r7, AttributedCharacterIterator r8) {
        ArrayList r3 = new ArrayList();
        int r4 = r8.getBeginIndex();
        String r5 = null;
        int r6 = -1;
    L4:
        if (r4 >= r8.getEndIndex()) goto L15;
        r8.setIndex(r4);
        Set<AttributedCharacterIterator.Attribute> r9 = r8.getAttributes().keySet();
        if (r9.isEmpty() == true) goto L8;
        String r10 = qam((NumberFormat.Field) r9.iterator().next());
    L10:
        if (r10.equals(r5) == true) goto L14;
        if (r5 == null) goto L13;
        r3.add(new lej(r5, r7.substring(r6, r4), r6, r4));
    L13:
        r6 = r4;
        r5 = r10;
    L14:
        r4 = r4 + 1;
        goto L4
    L8:
        r10 = "literal";
        goto L10
    L15:
        if (r5 == null) goto L18;
        r3.add(new lej(r5, r7.substring(r6, r8.getEndIndex()), r6, r8.getEndIndex()));
    L18:
        return qam(r3);
    }

    private static String qam(NumberFormat.Field r3) {
        if (r3.equals(NumberFormat.Field.CURRENCY) == false) goto L7;
        return "currency";
    L7:
        if (r3.equals(NumberFormat.Field.INTEGER) == false) goto L9;
    L21:
        return TypedValues.Custom.S_INT;
    L9:
        if (r3.equals(NumberFormat.Field.GROUPING_SEPARATOR) == true) goto L21;
        if (r3.equals(NumberFormat.Field.SIGN) == true) goto L21;
        if (r3.equals(NumberFormat.Field.FRACTION) == false) goto L16;
        return "fraction";
    L16:
        if (r3.equals(NumberFormat.Field.DECIMAL_SEPARATOR) == true) goto L22;
        return TypedValues.Custom.S_INT;
    L22:
        return "fraction";
    }

    private static List<lej> qam(List<lej> r9) {
        ArrayList r3 = new ArrayList();
        Iterator<lej> r10 = r9.iterator();
    L3:
        lej r4 = null;
    L5:
        if (r10.hasNext() == false) goto L21;
        lej r5 = r10.next();
        if ("literal".equals(r5.qam()) == true) goto L8;
        if (r4 != null) goto L11;
        r3.add(r5);
        goto L5
    L11:
        if ("currency".equals(r5.qam()) == true) goto L12;
        if (r3.isEmpty() == false) goto L16;
    L18:
        r3.add(new lej(TypedValues.Custom.S_INT, r4.nf(), r4.lej(), r4.sh()));
    L19:
        r3.add(r5);
        goto L3
    L16:
        if ("currency".equals(((lej) r3.get(r3.size() - 1)).qam()) == false) goto L18;
        lej r6 = (lej) r3.remove(r3.size() - 1);
        r3.add(new lej("currency", r6.nf() + r4.nf(), r6.lej(), r4.sh()));
        goto L19
    L12:
        r3.add(new lej("currency", r4.nf() + r5.nf(), r4.lej(), r5.sh()));
        goto L3
    L8:
        r4 = r5;
        goto L5
    L21:
        if (r4 != null) goto L23;
    L29:
        return r3;
    L23:
        if (r3.isEmpty() == true) goto L29;
        lej r11 = (lej) r3.remove(r3.size() - 1);
        if ("currency".equals(r11.qam()) == false) goto L28;
        r3.add(new lej("currency", r11.nf() + r4.nf(), r11.lej(), r4.sh()));
        return r3;
    L28:
        r3.add(r11);
        r3.add(new lej(TypedValues.Custom.S_INT, r4.nf(), r4.lej(), r4.sh()));
        goto L29
    }
}
