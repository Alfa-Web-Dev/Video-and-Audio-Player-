package org.junit.runner;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/* JADX INFO: loaded from: classes3.dex */
public class Result implements Serializable {
    private static final ObjectStreamField[] serialPersistentFields = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f99445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f99446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f99447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArrayList f99448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicLong f99449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicLong f99450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SerializedForm f99451g;

    /* JADX INFO: renamed from: org.junit.runner.Result$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @RunListener.ThreadSafe
    private class Listener extends RunListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Result f99452a;

        @Override // org.junit.runner.notification.RunListener
        public void a(Failure r3) {
            Result.b(this.f99452a).getAndIncrement();
        }

        @Override // org.junit.runner.notification.RunListener
        public void b(Failure r3) {
            Result.g(this.f99452a).add(r3);
        }

        @Override // org.junit.runner.notification.RunListener
        public void c(Description r3) {
            Result.f(this.f99452a).getAndIncrement();
        }

        @Override // org.junit.runner.notification.RunListener
        public void d(Description r3) {
            Result.a(this.f99452a).getAndIncrement();
        }

        @Override // org.junit.runner.notification.RunListener
        public void e(Result r5) {
            long r3 = System.currentTimeMillis();
            Result.d(this.f99452a).addAndGet(r3 - Result.c(this.f99452a).get());
        }

        @Override // org.junit.runner.notification.RunListener
        public void f(Description r3) {
            Result.c(this.f99452a).set(System.currentTimeMillis());
        }
    }

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f99453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f99454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f99455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f99456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f99457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f99458f;

        public SerializedForm(Result r3) {
            this.f99453a = Result.f(r3);
            this.f99454b = Result.a(r3);
            this.f99455c = Result.b(r3);
            this.f99456d = Collections.synchronizedList(new ArrayList(Result.g(r3)));
            this.f99457e = Result.d(r3).longValue();
            this.f99458f = Result.c(r3).longValue();
        }

        static /* synthetic */ AtomicInteger a(SerializedForm r3) {
            return r3.f99453a;
        }

        static /* synthetic */ AtomicInteger b(SerializedForm r3) {
            return r3.f99454b;
        }

        static /* synthetic */ AtomicInteger c(SerializedForm r3) {
            return r3.f99455c;
        }

        static /* synthetic */ List d(SerializedForm r3) {
            return r3.f99456d;
        }

        static /* synthetic */ long f(SerializedForm r3) {
            return r3.f99457e;
        }

        static /* synthetic */ long g(SerializedForm r3) {
            return r3.f99458f;
        }

        public static SerializedForm h(ObjectInputStream r3) {
            return new SerializedForm(r3.readFields());
        }

        public void i(ObjectOutputStream r5) {
            ObjectOutputStream.PutField r3 = r5.putFields();
            r3.put("fCount", this.f99453a);
            r3.put("fIgnoreCount", this.f99454b);
            r3.put("fFailures", this.f99456d);
            r3.put("fRunTime", this.f99457e);
            r3.put("fStartTime", this.f99458f);
            r3.put("assumptionFailureCount", this.f99455c);
            r5.writeFields();
        }

        private SerializedForm(ObjectInputStream.GetField r6) {
            this.f99453a = (AtomicInteger) r6.get("fCount", null);
            this.f99454b = (AtomicInteger) r6.get("fIgnoreCount", null);
            this.f99455c = (AtomicInteger) r6.get("assumptionFailureCount", null);
            this.f99456d = (List) r6.get("fFailures", null);
            this.f99457e = r6.get("fRunTime", 0);
            this.f99458f = r6.get("fStartTime", 0);
        }
    }

    static {
        serialPersistentFields = ObjectStreamClass.lookup(SerializedForm.class).getFields();
    }

    private Result(SerializedForm r4) {
        this.f99445a = SerializedForm.a(r4);
        this.f99446b = SerializedForm.b(r4);
        this.f99447c = SerializedForm.c(r4);
        this.f99448d = new CopyOnWriteArrayList(SerializedForm.d(r4));
        this.f99449e = new AtomicLong(SerializedForm.f(r4));
        this.f99450f = new AtomicLong(SerializedForm.g(r4));
    }

    static /* synthetic */ AtomicInteger a(Result r3) {
        return r3.f99446b;
    }

    static /* synthetic */ AtomicInteger b(Result r3) {
        return r3.f99447c;
    }

    static /* synthetic */ AtomicLong c(Result r3) {
        return r3.f99450f;
    }

    static /* synthetic */ AtomicLong d(Result r3) {
        return r3.f99449e;
    }

    static /* synthetic */ AtomicInteger f(Result r3) {
        return r3.f99445a;
    }

    static /* synthetic */ CopyOnWriteArrayList g(Result r3) {
        return r3.f99448d;
    }

    private void readObject(ObjectInputStream r3) throws ClassNotFoundException, IOException {
        this.f99451g = SerializedForm.h(r3);
    }

    private Object readResolve() {
        return new Result(this.f99451g);
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        new SerializedForm(this).i(r3);
    }

    public int h() {
        return this.f99448d.size();
    }

    public List i() {
        return this.f99448d;
    }

    public int j() {
        return this.f99445a.get();
    }

    public long k() {
        return this.f99449e.get();
    }

    public boolean m() {
        if (h() != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
