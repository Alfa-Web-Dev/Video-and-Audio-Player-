package org.objectweb.asm.commons;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Method {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f99617c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99619b;

    static {
        HashMap r3 = new HashMap();
        r3.put("void", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        r3.put("byte", "B");
        r3.put("char", "C");
        r3.put("double", "D");
        r3.put(TypedValues.Custom.S_FLOAT, "F");
        r3.put("int", "I");
        r3.put("long", "J");
        r3.put("short", ExifInterface.LATITUDE_SOUTH);
        r3.put(TypedValues.Custom.S_BOOLEAN, "Z");
        f99617c = r3;
    }

    public Method(String r3, String r4) {
        this.f99618a = r3;
        this.f99619b = r4;
    }

    private static String a(String r4, boolean r5) {
        if ("".equals(r4) == false) goto L5;
        return r4;
    L5:
        StringBuilder r3 = new StringBuilder();
        int r6 = 0;
    L6:
        r6 = r4.indexOf("[]", r6) + 1;
        if (r6 <= 0) goto L9;
        r3.append('[');
        goto L6
    L9:
        String r7 = r4.substring(0, r4.length() - (r3.length() * 2));
        String r8 = (String) f99617c.get(r7);
        if (r8 == null) goto L12;
        r3.append(r8);
    L20:
        return r3.toString();
    L12:
        r3.append('L');
        if (r7.indexOf(46) >= 0) goto L17;
        if (r5 == true) goto L16;
        r3.append("java/lang/");
    L16:
        r3.append(r7);
    L18:
        r3.append(';');
        goto L20
    L17:
        r3.append(r7.replace('.', '/'));
        goto L18
    }

    public static Method b(String r3) {
        return c(r3, false);
    }

    public static Method c(String r9, boolean r10) {
        int r3 = r9.indexOf(32);
        int r4 = r9.indexOf(40, r3);
        int r5 = r4 + 1;
        int r6 = r9.indexOf(41, r5);
        if (r3 == (-1)) goto L16;
        if (r5 == 0) goto L16;
        if (r6 == (-1)) goto L16;
        String r7 = r9.substring(0, r3);
        String r8 = r9.substring(r3 + 1, r4).trim();
        StringBuilder r11 = new StringBuilder();
        r11.append('(');
    L7:
        int r12 = r9.indexOf(44, r5);
        if (r12 != (-1)) goto L10;
        String r13 = a(r9.substring(r5, r6).trim(), r10);
    L11:
        r11.append(r13);
        if (r12 != (-1)) goto L7;
        r11.append(')');
        r11.append(a(r7, r10));
        return new Method(r8, r11.toString());
    L10:
        r13 = a(r9.substring(r5, r12).trim(), r10);
        r5 = r12 + 1;
    L16:
        throw new IllegalArgumentException();
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Method) == true) goto L5;
        return false;
    L5:
        Method r5 = (Method) r4;
        if (this.f99618a.equals(r5.f99618a) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f99619b.equals(r5.f99619b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return this.f99618a.hashCode() ^ this.f99619b.hashCode();
    }

    public String toString() {
        return this.f99618a + this.f99619b;
    }
}
