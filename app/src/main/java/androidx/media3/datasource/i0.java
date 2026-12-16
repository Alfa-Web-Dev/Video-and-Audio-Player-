package androidx.media3.datasource;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i0 {
    public static /* synthetic */ String a(String r3) {
        int r4 = r3.length();
    L3:
        if (r4 <= 0) goto L9;
        int r5 = Character.codePointBefore(r3, r4);
        if (Character.isWhitespace(r5) == false) goto L9;
        r4 = r4 - Character.charCount(r5);
    L9:
        return r3.substring(0, r4);
    }
}
