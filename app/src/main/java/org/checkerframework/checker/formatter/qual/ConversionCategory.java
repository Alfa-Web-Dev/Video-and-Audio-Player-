package org.checkerframework.checker.formatter.qual;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringJoiner;
import org.jaudiotagger.tag.id3.ID3v23Frames;

/* JADX INFO: loaded from: classes7.dex */
public final enum ConversionCategory extends Enum<ConversionCategory> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConversionCategory f97467c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConversionCategory f97468d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConversionCategory f97469e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConversionCategory f97470f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConversionCategory f97471g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConversionCategory f97472h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConversionCategory f97473i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ConversionCategory f97474j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ConversionCategory f97475k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ConversionCategory[] f97476l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ConversionCategory[] f97477m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ConversionCategory[] f97478n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ ConversionCategory[] f97479o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class[] f97480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f97481b;

    static {
        ConversionCategory r3 = new ConversionCategory("GENERAL", 0, "bBhHsS", null);
        f97467c = r3;
        ConversionCategory r5 = new ConversionCategory("CHAR", 1, "cC", new Class[]{Character.class, Byte.class, Short.class, Integer.class});
        f97468d = r5;
        ConversionCategory r9 = new ConversionCategory("INT", 2, "doxX", new Class[]{Byte.class, Short.class, Integer.class, Long.class, BigInteger.class});
        f97469e = r9;
        ConversionCategory r10 = new ConversionCategory("FLOAT", 3, "eEfgGaA", new Class[]{Float.class, Double.class, BigDecimal.class});
        f97470f = r10;
        ConversionCategory r11 = new ConversionCategory(ID3v23Frames.FRAME_ID_V3_TIME, 4, "tT", new Class[]{Long.class, Calendar.class, Date.class});
        f97471g = r11;
        ConversionCategory r12 = new ConversionCategory("CHAR_AND_INT", 5, null, new Class[]{Byte.class, Short.class, Integer.class});
        f97472h = r12;
        ConversionCategory r7 = new ConversionCategory("INT_AND_TIME", 6, null, new Class[]{Long.class});
        f97473i = r7;
        ConversionCategory r13 = new ConversionCategory("NULL", 7, null, new Class[0]);
        f97474j = r13;
        f97475k = new ConversionCategory("UNUSED", 8, null, null);
        f97479o = d();
        f97476l = new ConversionCategory[]{r3, r5, r9, r10, r11};
        f97477m = new ConversionCategory[]{r5, r9, r10, r11, r12, r7, r13};
        f97478n = new ConversionCategory[]{r13, r12, r7, r5, r9, r10, r11};
    }

    private ConversionCategory(String r3, int r4, String r5, Class... r6) {
        super(r3, r4);
        this.f97481b = r5;
        if (r6 != null) goto L6;
        this.f97480a = r6;
        return;
    L6:
        ArrayList r7 = new ArrayList(r6.length);
        int r8 = r6.length;
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L12;
        Class r10 = r6[r9];
        r7.add(r10);
        Class r11 = f(r10);
        if (r11 == null) goto L11;
        r7.add(r11);
    L11:
        r9 = r9 + 1;
        goto L7
    L12:
        this.f97480a = (Class[]) r7.toArray(new Class[r7.size()]);
    }

    private static /* synthetic */ ConversionCategory[] d() {
        return new ConversionCategory[]{f97467c, f97468d, f97469e, f97470f, f97471g, f97472h, f97473i, f97474j, f97475k};
    }

    private static Class f(Class r3) {
        if (r3 != Byte.class) goto L7;
        return Byte.TYPE;
    L7:
        if (r3 != Character.class) goto L11;
        return Character.TYPE;
    L11:
        if (r3 != Short.class) goto L15;
        return Short.TYPE;
    L15:
        if (r3 != Integer.class) goto L19;
        return Integer.TYPE;
    L19:
        if (r3 != Long.class) goto L23;
        return Long.TYPE;
    L23:
        if (r3 != Float.class) goto L27;
        return Float.TYPE;
    L27:
        if (r3 != Double.class) goto L31;
        return Double.TYPE;
    L31:
        if (r3 == Boolean.class) goto L33;
        return null;
    L33:
        return Boolean.TYPE;
    }

    public static ConversionCategory valueOf(String r3) {
        return (ConversionCategory) Enum.valueOf(ConversionCategory.class, r3);
    }

    public static ConversionCategory[] values() {
        return (ConversionCategory[]) f97479o.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(name());
        r3.append(" conversion category");
        Class[] r4 = this.f97480a;
        if (r4 == null) goto L13;
        if (r4.length == 0) goto L13;
        StringJoiner r5 = new StringJoiner(", ", "(one of: ", ")");
        Class[] r6 = this.f97480a;
        int r7 = r6.length;
        int r8 = 0;
    L8:
        if (r8 >= r7) goto L10;
        r5.add(r6[r8].getSimpleName());
        r8 = r8 + 1;
        goto L8
    L10:
        r3.append(" ");
        r3.append(r5);
        return r3.toString();
    L13:
        return r3.toString();
    }
}
