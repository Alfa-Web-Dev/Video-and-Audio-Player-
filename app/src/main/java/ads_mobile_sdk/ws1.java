package ads_mobile_sdk;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ws1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f17861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f17862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f17867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f17869i;

    public ws1(Iterable<ByteBuffer> r6) {
        this.f17861a = r6.iterator();
        this.f17863c = 0;
        Iterator<ByteBuffer> r7 = r6.iterator();
        long r3 = 0;
    L4:
        if (r7.hasNext() == false) goto L6;
        ByteBuffer r4 = r7.next();
        this.f17863c++;
        r3 = r3 + ((long) r4.remaining());
        goto L4
    L6:
        this.f17869i = r3;
        this.f17864d = -1;
        if (a() == true) goto L11;
        this.f17862b = rk1.f13846b;
        this.f17865e = 0;
        return;
    }

    private boolean a() {
    L2:
        this.f17864d++;
        if (this.f17861a.hasNext() == false) goto L4;
        ByteBuffer r3 = this.f17861a.next();
        this.f17862b = r3;
        if (r3.hasRemaining() == false) goto L2;
        this.f17865e = this.f17862b.position();
        if (this.f17862b.hasArray() == false) goto L10;
        this.f17866f = true;
        this.f17867g = this.f17862b.array();
        this.f17868h = this.f17862b.arrayOffset();
    L11:
        return true;
    L10:
        this.f17866f = false;
        this.f17867g = null;
        goto L11
    L4:
        return false;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.f17869i, 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f17864d != this.f17863c) goto L7;
        return -1;
    L7:
        if (this.f17866f == false) goto L10;
        int r3 = this.f17867g[this.f17865e + this.f17868h] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        a(1);
        return r3;
    L10:
        int r4 = this.f17862b.get(this.f17865e) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        a(1);
        return r4;
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (this.f17864d != this.f17863c) goto L6;
        return -1;
    L6:
        int r3 = this.f17862b.limit();
        int r7 = this.f17865e;
        int r8 = r3 - r7;
        if (r6 <= r8) goto L10;
        r6 = r8;
    L10:
        if (this.f17866f == false) goto L13;
        System.arraycopy(this.f17867g, r7 + this.f17868h, r4, r5, r6);
        a(r6);
        return r6;
    L13:
        int r9 = this.f17862b.position();
        zs1.a(this.f17862b, this.f17865e);
        this.f17862b.get(r4, r5, r6);
        zs1.a(this.f17862b, r9);
        a(r6);
        return r6;
    }

    private void a(int r6) {
        int r3 = this.f17865e + r6;
        this.f17865e = r3;
        this.f17869i -= (long) r6;
        if (r3 != this.f17862b.limit()) goto L6;
        a();
        return;
    }
}
