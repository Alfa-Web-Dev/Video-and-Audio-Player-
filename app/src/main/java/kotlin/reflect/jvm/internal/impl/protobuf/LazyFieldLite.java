package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f89458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExtensionRegistryLite f89459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f89460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile MessageLite f89461d;

    protected void a(MessageLite r3) {
        if (this.f89461d != null) goto L25;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.f89461d == null) goto L22;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L22:
        if (this.f89458a == null) goto L15;
        this.f89461d = (MessageLite) r3.getParserForType().c(this.f89458a, this.f89459b);     // Catch: Throwable -> L10 IOException -> L20
    L21:
        goto L16
    L15:
        this.f89461d = r3;     // Catch: Throwable -> L10 IOException -> L20
    L16:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    }

    public int b() {
        if (this.f89460c == false) goto L7;
        return this.f89461d.getSerializedSize();
    L7:
        return this.f89458a.size();
    }

    public MessageLite c(MessageLite r3) {
        a(r3);
        return this.f89461d;
    }

    public MessageLite d(MessageLite r3) {
        MessageLite r4 = this.f89461d;
        this.f89461d = r3;
        this.f89458a = null;
        this.f89460c = true;
        return r4;
    }
}
