package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public class HttpException extends Exception {
    private static final int FIRST_VALID_CHAR = 32;
    private static final long serialVersionUID = -5437299376222011036L;

    public HttpException() {
    }

    static String clean(String r6) {
        char[] r3 = r6.toCharArray();
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L10;
        if (r3[r5] < ' ') goto L10;
        r5 = r5 + 1;
    L10:
        if (r5 != r3.length) goto L12;
        return r6;
    L12:
        StringBuilder r7 = new StringBuilder(r3.length * 2);
    L14:
        if (r4 >= r3.length) goto L24;
        char r8 = r3[r4];
        if (r8 >= ' ') goto L21;
        r7.append("[0x");
        String r9 = Integer.toHexString(r4);
        if (r9.length() != 1) goto L20;
        r7.append("0");
    L20:
        r7.append(r9);
        r7.append("]");
    L22:
        r4 = r4 + 1;
        goto L14
    L21:
        r7.append(r8);
        goto L22
    L24:
        return r7.toString();
    }

    public HttpException(String r3) {
        super(clean(r3));
    }

    public HttpException(String r3, Throwable r4) {
        super(clean(r3));
        initCause(r4);
    }
}
