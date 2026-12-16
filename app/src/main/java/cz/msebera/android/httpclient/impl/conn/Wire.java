package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.message.TokenParser;
import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class Wire {
    private final String id;
    private final HttpClientAndroidLog log;

    public Wire(HttpClientAndroidLog r3, String r4) {
        this.log = r3;
        this.id = r4;
    }

    private void wire(String r7, InputStream r8) throws IOException {
        StringBuilder r3 = new StringBuilder();
    L3:
        int r4 = r8.read();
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
        r3.insert(0, r7);
        this.log.debug(this.id + " " + r3.toString());
        r3.setLength(0);
        goto L3
    L7:
        r3.append("[\\r]");
        goto L3
    L19:
        if (r3.length() <= 0) goto L35;
        r3.append(TokenParser.DQUOTE);
        r3.insert(0, TokenParser.DQUOTE);
        r3.insert(0, r7);
        this.log.debug(this.id + " " + r3.toString());
        return;
    }

    public boolean enabled() {
        return this.log.isDebugEnabled();
    }

    public void input(InputStream r3) throws IOException {
        Args.notNull(r3, "Input");
        wire("<< ", r3);
    }

    public void output(InputStream r3) throws IOException {
        Args.notNull(r3, "Output");
        wire(">> ", r3);
    }

    public void input(byte[] r3, int r4, int r5) throws IOException {
        Args.notNull(r3, "Input");
        wire("<< ", new ByteArrayInputStream(r3, r4, r5));
    }

    public void output(byte[] r3, int r4, int r5) throws IOException {
        Args.notNull(r3, "Output");
        wire(">> ", new ByteArrayInputStream(r3, r4, r5));
    }

    public Wire(HttpClientAndroidLog r3) {
        this(r3, "");
    }

    public void input(byte[] r3) throws IOException {
        Args.notNull(r3, "Input");
        wire("<< ", new ByteArrayInputStream(r3));
    }

    public void output(byte[] r3) throws IOException {
        Args.notNull(r3, "Output");
        wire(">> ", new ByteArrayInputStream(r3));
    }

    public void input(int r3) throws IOException {
        input(new byte[]{(byte) r3});
    }

    public void output(int r3) throws IOException {
        output(new byte[]{(byte) r3});
    }

    public void input(String r3) throws IOException {
        Args.notNull(r3, "Input");
        input(r3.getBytes());
    }

    public void output(String r3) throws IOException {
        Args.notNull(r3, "Output");
        output(r3.getBytes());
    }
}
