package org.apache.http.impl.cookie;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class PublicSuffixListParser {
    private static final int MAX_LINE_LEN = 256;
    private final PublicSuffixFilter filter;

    PublicSuffixListParser(PublicSuffixFilter r3) {
        this.filter = r3;
    }

    private boolean readLine(Reader r8, StringBuilder r9) throws IOException {
        r9.setLength(0);
        boolean r3 = false;
    L3:
        int r4 = r8.read();
        if (r4 == (-1)) goto L18;
        char r5 = (char) r4;
        if (r5 == '\n') goto L18;
        if (Character.isWhitespace(r5) == false) goto L11;
        r3 = true;
    L11:
        if (r3 == true) goto L14;
        r9.append(r5);
    L14:
        if (r9.length() <= 256) goto L3;
        throw new IOException("Line too long");
    L18:
        if (r4 == (-1)) goto L20;
        return true;
    L20:
        return false;
    }

    public void parse(Reader r8) throws IOException {
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        BufferedReader r5 = new BufferedReader(r8);
        StringBuilder r9 = new StringBuilder(256);
        boolean r6 = true;
    L3:
        if (r6 == false) goto L19;
        r6 = readLine(r5, r9);
        String r7 = r9.toString();
        if (r7.length() == 0) goto L3;
        if (r7.startsWith("//") == true) goto L3;
        if (r7.startsWith(".") == false) goto L13;
        r7 = r7.substring(1);
    L13:
        boolean r10 = r7.startsWith("!");
        if (r10 == false) goto L16;
        r7 = r7.substring(1);
    L16:
        if (r10 == true) goto L17;
        r3.add(r7);
        goto L3
    L17:
        r4.add(r7);
        goto L3
    L19:
        this.filter.setPublicSuffixes(r3);
        this.filter.setExceptions(r4);
    }
}
