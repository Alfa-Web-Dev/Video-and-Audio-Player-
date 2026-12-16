package org.chromium.net.apihelpers;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public abstract class InMemoryTransformCronetCallback<T> extends ImplicitFlowControlCallback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteArrayOutputStream f97700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WritableByteChannel f97701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f97702m;

    public InMemoryTransformCronetCallback() {
        this.f97702m = new LinkedHashSet();
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final void a(UrlResponseInfo r3, ByteBuffer r4) {
        this.f97701l.write(r4);
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final void b(UrlResponseInfo r3) {
        Iterator r4 = this.f97702m.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((CronetRequestCompletionListener) r4.next()).b(r3);
        goto L4
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final void c(UrlResponseInfo r3, CronetException r4) {
        Iterator r5 = this.f97702m.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((CronetRequestCompletionListener) r5.next()).c(r3, r4);
        goto L4
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final void d(UrlResponseInfo r5) {
        List<String> r6 = r5.getAllHeaders().get("Content-Length");
        long r3 = -1;
        if (r6 == null) goto L10;
        if (r6.size() != 1) goto L10;
        r3 = Long.parseLong(r6.get(0));     // Catch: NumberFormatException -> L19
    L10:
        if (r3 > 2147483639) goto L18;
        if (r3 < 0) goto L14;
        this.f97700k = new ByteArrayOutputStream((int) r3);
    L15:
        this.f97701l = Channels.newChannel(this.f97700k);
        return;
    L14:
        this.f97700k = new ByteArrayOutputStream();
        goto L15
    L18:
        throw new IllegalArgumentException("The body is too large and wouldn't fit in a byte array!");
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final void e(UrlResponseInfo r4) {
        Object r3 = g(r4, this.f97700k.toByteArray());
        Iterator r5 = this.f97702m.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((CronetRequestCompletionListener) r5.next()).a(r4, r3);
        goto L4
    }

    protected abstract Object g(UrlResponseInfo r3, byte[] r4);
}
