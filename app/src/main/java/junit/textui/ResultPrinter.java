package junit.textui;

import androidx.exifinterface.media.ExifInterface;
import java.io.PrintStream;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestListener;

/* JADX INFO: loaded from: classes7.dex */
public class ResultPrinter implements TestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    PrintStream f86064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f86065b;

    @Override // junit.framework.TestListener
    public void a(Test r3, Throwable r4) {
        e().print(ExifInterface.LONGITUDE_EAST);
    }

    @Override // junit.framework.TestListener
    public void b(Test r3, AssertionFailedError r4) {
        e().print("F");
    }

    @Override // junit.framework.TestListener
    public void c(Test r3) {
    }

    @Override // junit.framework.TestListener
    public void d(Test r3) {
        e().print(".");
        int r4 = this.f86065b;
        this.f86065b = r4 + 1;
        if (r4 < 40) goto L6;
        e().println();
        this.f86065b = 0;
        return;
    }

    public PrintStream e() {
        return this.f86064a;
    }
}
