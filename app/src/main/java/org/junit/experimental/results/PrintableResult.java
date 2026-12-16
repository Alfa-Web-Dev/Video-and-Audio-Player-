package org.junit.experimental.results;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.internal.TextListener;
import org.junit.runner.Result;

/* JADX INFO: loaded from: classes6.dex */
public class PrintableResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Result f99278a;

    public int a() {
        return this.f99278a.i().size();
    }

    public List b() {
        return this.f99278a.i();
    }

    public String toString() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        new TextListener(new PrintStream(r3)).e(this.f99278a);
        return r3.toString();
    }
}
