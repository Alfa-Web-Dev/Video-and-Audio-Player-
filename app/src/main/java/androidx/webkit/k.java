package androidx.webkit;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ boolean a(String r5) {
        int r3 = r5.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        int r6 = r5.codePointAt(r4);
        if (Character.isWhitespace(r6) == false) goto L6;
        r4 = r4 + Character.charCount(r6);
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
