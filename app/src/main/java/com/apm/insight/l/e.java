package com.apm.insight.l;

import androidx.annotation.NonNull;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends PrintWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MessageDigest f24151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Charset f24152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f24153c;

    public static class a {
        public a() {
        }

        public boolean a(String r3) {
            return true;
        }
    }

    public e(@NonNull OutputStream r3, MessageDigest r4, a r5) {
        super(r3);
        this.f24152b = null;
        this.f24151a = r4;
        this.f24153c = r5;
        if (r4 == null) goto L6;
        this.f24152b = Charset.defaultCharset();
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(@NonNull char[] r3, int r4, int r5) {
        super.write(r3, r4, r5);
        MessageDigest r6 = this.f24151a;
        if (r6 == null) goto L6;
        r6.update(this.f24152b.encode(CharBuffer.wrap(r3)).array());
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(int r3) {
        super.write(r3);
        MessageDigest r4 = this.f24151a;
        if (r4 == null) goto L6;
        r4.update((byte) r3);
        return;
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(@NonNull String r3, int r4, int r5) {
        super.write(r3, r4, r5);
        if (this.f24151a == null) goto L10;
        a r6 = this.f24153c;
        if (r6 != null) goto L7;
    L8:
        this.f24151a.update(this.f24152b.encode(CharBuffer.wrap(r3, r4, r5 + r4)).array());
        return;
    L7:
        if (r6.a(r3) == true) goto L8;
        return;
    }
}
