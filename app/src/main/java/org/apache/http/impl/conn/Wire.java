package org.apache.http.impl.conn;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.logging.Log;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class Wire {
    private final Log log;

    public Wire(Log r3) {
        this.log = r3;
    }

    private void wire(String r5, InputStream r6) throws IOException {
        StringBuilder r3 = new StringBuilder();
    L3:
        int r4 = r6.read();
        if (r4 == (-1)) goto L19;
        if (r4 == 13) goto L7;
        if (r4 == 10) goto L10;
        if (r4 < 32) goto L17;
        if (r4 > 127) goto L17;
        r3.append((char) r4);
    L17:
        r3.append("[0x");
        r3.append(Integer.toHexString(r4));
        r3.append("]");
        goto L3
    L10:
        r3.append("[\\n]\"");
        r3.insert(0, "\"");
        r3.insert(0, r5);
        this.log.debug(r3.toString());
        r3.setLength(0);
        goto L3
    L7:
        r3.append("[\\r]");
        goto L3
    L19:
        if (r3.length() <= 0) goto L35;
        r3.append(TokenParser.DQUOTE);
        r3.insert(0, TokenParser.DQUOTE);
        r3.insert(0, r5);
        this.log.debug(r3.toString());
        return;
    }

    public boolean enabled() {
        return this.log.isDebugEnabled();
    }

    public void input(InputStream r3) throws IOException {
        if (r3 == null) goto L6;
        wire("<< ", r3);
        return;
    L6:
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(InputStream r3) throws IOException {
        if (r3 == null) goto L6;
        wire(">> ", r3);
        return;
    L6:
        throw new IllegalArgumentException("Output may not be null");
    }

    public void input(byte[] r3, int r4, int r5) throws IOException {
        if (r3 == null) goto L6;
        wire("<< ", new ByteArrayInputStream(r3, r4, r5));
        return;
    L6:
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(byte[] r3, int r4, int r5) throws IOException {
        if (r3 == null) goto L6;
        wire(">> ", new ByteArrayInputStream(r3, r4, r5));
        return;
    L6:
        throw new IllegalArgumentException("Output may not be null");
    }

    public void input(byte[] r3) throws IOException {
        if (r3 == null) goto L6;
        wire("<< ", new ByteArrayInputStream(r3));
        return;
    L6:
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(byte[] r3) throws IOException {
        if (r3 == null) goto L6;
        wire(">> ", new ByteArrayInputStream(r3));
        return;
    L6:
        throw new IllegalArgumentException("Output may not be null");
    }

    public void input(int r3) throws IOException {
        input(new byte[]{(byte) r3});
    }

    public void output(int r3) throws IOException {
        output(new byte[]{(byte) r3});
    }

    @Deprecated
    public void input(String r3) throws IOException {
        if (r3 == null) goto L6;
        input(r3.getBytes());
        return;
    L6:
        throw new IllegalArgumentException("Input may not be null");
    }

    @Deprecated
    public void output(String r3) throws IOException {
        if (r3 == null) goto L6;
        output(r3.getBytes());
        return;
    L6:
        throw new IllegalArgumentException("Output may not be null");
    }
}
