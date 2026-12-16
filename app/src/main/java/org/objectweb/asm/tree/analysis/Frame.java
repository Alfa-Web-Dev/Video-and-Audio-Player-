package org.objectweb.asm.tree.analysis;

import cz.msebera.android.httpclient.message.TokenParser;
import org.objectweb.asm.tree.analysis.Value;

/* JADX INFO: loaded from: classes4.dex */
public class Frame<V extends Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Value[] f99649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f99650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f99651c;

    public Value a(int r4) {
        if (r4 >= this.f99650b) goto L7;
        return this.f99649a[r4];
    L7:
        throw new IndexOutOfBoundsException("Trying to get an inexistant local variable " + r4);
    }

    public int b() {
        return this.f99650b;
    }

    public Value c(int r3) {
        return this.f99649a[this.f99650b + r3];
    }

    public int d() {
        return this.f99651c;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= b()) goto L6;
        r3.append(a(r5));
        r5 = r5 + 1;
        goto L4
    L6:
        r3.append(TokenParser.SP);
    L8:
        if (r4 >= d()) goto L11;
        r3.append(c(r4).toString());
        r4 = r4 + 1;
        goto L8
    L11:
        return r3.toString();
    }
}
