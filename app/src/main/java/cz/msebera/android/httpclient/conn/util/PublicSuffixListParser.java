package cz.msebera.android.httpclient.conn.util;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public final class PublicSuffixListParser {
    public PublicSuffixListParser() {
    }

    public PublicSuffixList parse(Reader r6) throws IOException {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        BufferedReader r5 = new BufferedReader(r6);
    L3:
        String r7 = r5.readLine();
        if (r7 == null) goto L21;
        if (r7.isEmpty() == true) goto L3;
        if (r7.startsWith("//") == true) goto L3;
        if (r7.startsWith(".") == false) goto L14;
        r7 = r7.substring(1);
    L14:
        boolean r8 = r7.startsWith("!");
        if (r8 == false) goto L17;
        r7 = r7.substring(1);
    L17:
        if (r8 == true) goto L18;
        r3.add(r7);
        goto L3
    L18:
        r4.add(r7);
        goto L3
    L21:
        return new PublicSuffixList(DomainType.UNKNOWN, r3, r4);
    }

    public List<PublicSuffixList> parseByType(Reader r9) throws IOException {
        ArrayList r3 = new ArrayList(2);
        BufferedReader r4 = new BufferedReader(r9);
    L3:
        DomainType r5 = null;
        ArrayList r6 = null;
        ArrayList r7 = null;
    L4:
        String r8 = r4.readLine();
        if (r8 == null) goto L39;
        if (r8.isEmpty() == true) goto L4;
        if (r8.startsWith("//") == true) goto L11;
        if (r5 == null) goto L4;
        if (r8.startsWith(".") == false) goto L29;
        r8 = r8.substring(1);
    L29:
        boolean r10 = r8.startsWith("!");
        if (r10 == false) goto L32;
        r8 = r8.substring(1);
    L32:
        if (r10 == true) goto L33;
        if (r6 != null) goto L38;
        r6 = new ArrayList();
    L38:
        r6.add(r8);
        goto L4
    L33:
        if (r7 != null) goto L35;
        r7 = new ArrayList();
    L35:
        r7.add(r8);
        goto L4
    L11:
        if (r5 == null) goto L13;
        if (r8.contains("===END ICANN DOMAINS===") == true) goto L22;
        if (r8.contains("===END PRIVATE DOMAINS===") == false) goto L4;
    L22:
        if (r6 == null) goto L3;
        r3.add(new PublicSuffixList(r5, r6, r7));
        goto L3
    L13:
        if (r8.contains("===BEGIN ICANN DOMAINS===") == true) goto L14;
        if (r8.contains("===BEGIN PRIVATE DOMAINS===") == false) goto L4;
        r5 = DomainType.PRIVATE;
        goto L4
    L14:
        r5 = DomainType.ICANN;
        goto L4
    L39:
        return r3;
    }
}
