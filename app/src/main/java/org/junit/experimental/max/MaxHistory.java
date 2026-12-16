package org.junit.experimental.max;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/* JADX INFO: loaded from: classes6.dex */
public class MaxHistory implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f99271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f99272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f99273c;

    /* JADX INFO: renamed from: org.junit.experimental.max.MaxHistory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class RememberingListener extends RunListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f99274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f99275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaxHistory f99276c;

        @Override // org.junit.runner.notification.RunListener
        public void b(Failure r4) {
            this.f99276c.g(r4.d(), this.f99274a);
        }

        @Override // org.junit.runner.notification.RunListener
        public void c(Description r6) {
            long r3 = System.nanoTime();
            long r4 = ((Long) this.f99275b.get(r6)).longValue();
            this.f99276c.f(r6, r3 - r4);
        }

        @Override // org.junit.runner.notification.RunListener
        public void e(Result r3) {
            MaxHistory.a(this.f99276c);
        }

        @Override // org.junit.runner.notification.RunListener
        public void g(Description r4) {
            this.f99275b.put(r4, Long.valueOf(System.nanoTime()));
        }
    }

    private class TestComparator implements Comparator<Description> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaxHistory f99277a;

        private Long b(Description r3) {
            Long r4 = this.f99277a.b(r3);
            if (r4 == null) goto L5;
            return r4;
        L5:
            return 0L;
        }

        public int a(Description r3, Description r4) {
            if (this.f99277a.d(r3) == false) goto L7;
            return -1;
        L7:
            if (this.f99277a.d(r4) == false) goto L10;
            return 1;
        L10:
            int r5 = b(r4).compareTo(b(r3));
            if (r5 == 0) goto L14;
            return r5;
        L14:
            return this.f99277a.c(r3).compareTo(this.f99277a.c(r4));
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Description r3, Description r4) {
            return a(r3, r4);
        }
    }

    static /* synthetic */ void a(MaxHistory r3) {
        r3.h();
    }

    private void h() {
        ObjectOutputStream r3 = new ObjectOutputStream(new FileOutputStream(this.f99273c));     // Catch: Throwable -> L9
        r3.writeObject(this);     // Catch: Throwable -> L7
        r3.close();
        return;
    L7:
        Throwable th = th;
    L11:
        if (r3 == null) goto L13;
        r3.close();
    L13:
        throw th;
    L9:
        th = move-exception;
        r3 = null;
        th = th;
        goto L11
    }

    Long b(Description r3) {
        return (Long) this.f99272b.get(r3.toString());
    }

    Long c(Description r3) {
        return (Long) this.f99271a.get(r3.toString());
    }

    boolean d(Description r3) {
        return !this.f99271a.containsKey(r3.toString());
    }

    void f(Description r3, long r4) {
        this.f99271a.put(r3.toString(), Long.valueOf(r4));
    }

    void g(Description r3, long r4) {
        this.f99272b.put(r3.toString(), Long.valueOf(r4));
    }
}
