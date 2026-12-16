package org.junit.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/* JADX INFO: loaded from: classes7.dex */
public class TextListener extends RunListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrintStream f99319a;

    public TextListener(PrintStream r3) {
        this.f99319a = r3;
    }

    private PrintStream k() {
        return this.f99319a;
    }

    @Override // org.junit.runner.notification.RunListener
    public void b(Failure r3) {
        this.f99319a.append('E');
    }

    @Override // org.junit.runner.notification.RunListener
    public void d(Description r3) {
        this.f99319a.append('I');
    }

    @Override // org.junit.runner.notification.RunListener
    public void e(Result r3) {
        o(r3.k());
        m(r3);
        n(r3);
    }

    @Override // org.junit.runner.notification.RunListener
    public void g(Description r3) {
        this.f99319a.append('.');
    }

    protected String j(long r4) {
        return NumberFormat.getInstance().format(r4 / 1000.0d);
    }

    protected void l(Failure r3, String r4) {
        k().println(r4 + ") " + r3.h());
        k().print(r3.i());
    }

    protected void m(Result r5) {
        List r6 = r5.i();
        if (r6.isEmpty() == true) goto L13;
        int r3 = 1;
        if (r6.size() != 1) goto L8;
        k().println("There was " + r6.size() + " failure:");
    L9:
        Iterator r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L15;
        Failure r4 = (Failure) r7.next();
        StringBuilder r8 = new StringBuilder();
        r8.append("");
        r8.append(r3);
        l(r4, r8.toString());
        r3 = r3 + 1;
        goto L11
    L15:
        return;
    L8:
        k().println("There were " + r6.size() + " failures:");
        goto L9
    }

    protected void n(Result r4) {
        if (r4.m() == false) goto L9;
        k().println();
        k().print("OK");
        PrintStream r3 = k();
        StringBuilder r5 = new StringBuilder();
        r5.append(" (");
        r5.append(r4.j());
        r5.append(" test");
        if (r4.j() != 1) goto L7;
        String r6 = "";
    L8:
        r5.append(r6);
        r5.append(")");
        r3.println(r5.toString());
    L10:
        k().println();
        return;
    L7:
        r6 = CmcdData.STREAMING_FORMAT_SS;
        goto L8
    L9:
        k().println();
        k().println("FAILURES!!!");
        k().println("Tests run: " + r4.j() + ",  Failures: " + r4.h());
        goto L10
    }

    protected void o(long r4) {
        k().println();
        k().println("Time: " + j(r4));
    }
}
