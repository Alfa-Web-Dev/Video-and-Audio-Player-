package org.checkerframework.checker.i18nformatter.qual;

import java.util.Date;
import java.util.StringJoiner;

/* JADX INFO: loaded from: classes7.dex */
public final enum I18nConversionCategory extends Enum<I18nConversionCategory> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I18nConversionCategory f97482c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I18nConversionCategory f97483d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I18nConversionCategory f97484e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I18nConversionCategory f97485f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final I18nConversionCategory[] f97486g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final I18nConversionCategory[] f97487h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ I18nConversionCategory[] f97488i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class[] f97489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f97490b;

    static {
        f97482c = new I18nConversionCategory("UNUSED", 0, null, null);
        f97483d = new I18nConversionCategory("GENERAL", 1, null, null);
        I18nConversionCategory r3 = new I18nConversionCategory("DATE", 2, new Class[]{Date.class, Number.class}, new String[]{"date", "time"});
        f97484e = r3;
        I18nConversionCategory r4 = new I18nConversionCategory("NUMBER", 3, new Class[]{Number.class}, new String[]{"number", "choice"});
        f97485f = r4;
        f97488i = d();
        f97486g = new I18nConversionCategory[]{r3, r4};
        f97487h = new I18nConversionCategory[]{r3, r4};
    }

    private I18nConversionCategory(String r3, int r4, Class[] r5, String[] r6) {
        super(r3, r4);
        this.f97489a = r5;
        this.f97490b = r6;
    }

    private static /* synthetic */ I18nConversionCategory[] d() {
        return new I18nConversionCategory[]{f97482c, f97483d, f97484e, f97485f};
    }

    public static I18nConversionCategory valueOf(String r3) {
        return (I18nConversionCategory) Enum.valueOf(I18nConversionCategory.class, r3);
    }

    public static I18nConversionCategory[] values() {
        return (I18nConversionCategory[]) f97488i.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder r3 = new StringBuilder(name());
        if (this.f97489a != null) goto L5;
        r3.append(" conversion category (all types)");
    L10:
        return r3.toString();
    L5:
        StringJoiner r4 = new StringJoiner(", ", " conversion category (one of: ", ")");
        Class[] r5 = this.f97489a;
        int r6 = r5.length;
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L8;
        r4.add(r5[r7].getCanonicalName());
        r7 = r7 + 1;
        goto L6
    L8:
        r3.append(r4);
        goto L10
    }
}
