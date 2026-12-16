package com.malmstein.fenster.nanohttpd.core.protocols.http.threading;

import com.malmstein.fenster.nanohttpd.core.protocols.http.ClientHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultAsyncRunner implements IAsyncRunner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f50738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f50739b;

    public DefaultAsyncRunner() {
        this.f50739b = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.threading.IAsyncRunner
    public void a() {
        Iterator r3 = new ArrayList(this.f50739b).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((ClientHandler) r3.next()).a();
        goto L4
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.threading.IAsyncRunner
    public void b(ClientHandler r5) {
        this.f50738a++;
        this.f50739b.add(r5);
        d(r5).start();
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.threading.IAsyncRunner
    public void c(ClientHandler r3) {
        this.f50739b.remove(r3);
    }

    protected Thread d(ClientHandler r4) {
        Thread r3 = new Thread(r4);
        r3.setDaemon(true);
        r3.setName("NanoHttpd Request Processor (#" + this.f50738a + ")");
        return r3;
    }
}
