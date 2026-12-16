package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.core.view.ViewCompat;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes2.dex */
public class GifHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f24510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f24511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GifHeader f24512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24513d;

    public GifHeaderParser() {
        this.f24510a = new byte[256];
        this.f24513d = 0;
    }

    private boolean b() {
        if (this.f24512c.f24498b == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private int d() {
        return this.f24511b.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L5:
        this.f24512c.f24498b = 1;
        return 0;
    }

    private void e() {
        this.f24512c.f24500d.f24486a = n();
        this.f24512c.f24500d.f24487b = n();
        this.f24512c.f24500d.f24488c = n();
        this.f24512c.f24500d.f24489d = n();
        int r3 = d();
        boolean r4 = false;
        if ((r3 & 128) == 0) goto L5;
        boolean r5 = true;
    L6:
        int r6 = (int) Math.pow(2.0d, (r3 & 7) + 1);
        GifFrame r7 = this.f24512c.f24500d;
        if ((r3 & 64) == 0) goto L9;
        r4 = true;
    L9:
        r7.f24490e = r4;
        if (r5 == false) goto L12;
        r7.f24496k = g(r6);
    L13:
        this.f24512c.f24500d.f24495j = this.f24511b.position();
        r();
        if (b() == false) goto L16;
        return;
    L16:
        GifHeader r8 = this.f24512c;
        r8.f24499c++;
        r8.f24501e.add(r8.f24500d);
        return;
    L12:
        r7.f24496k = null;
        goto L13
    L5:
        r5 = false;
        goto L6
    }

    private void f() {
        int r3 = d();
        this.f24513d = r3;
        if (r3 <= 0) goto L18;
        int r4 = 0;
        int r5 = 0;
    L15:
        int r6 = this.f24513d;     // Catch: Exception -> L9
        if (r4 >= r6) goto L19;
        r5 = r6 - r4;     // Catch: Exception -> L9
        this.f24511b.get(this.f24510a, r4, r5);     // Catch: Exception -> L9
        r4 = r4 + r5;
        goto L15
    L19:
        return;
    L9:
        e = move-exception;
        if (Log.isLoggable("GifHeaderParser", 3) == false) goto L13;
        Log.d("GifHeaderParser", "Error Reading Block n: " + r4 + " count: " + r5 + " blockSize: " + this.f24513d, e);
    L13:
        this.f24512c.f24498b = 1;
        return;
    }

    private int[] g(int r10) {
        byte[] r3 = new byte[r10 * 3];
        int[] r4 = null;
        this.f24511b.get(r3);     // Catch: BufferUnderflowException -> L7
        r4 = new int[256];     // Catch: BufferUnderflowException -> L7
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r10) goto L9;
        int r7 = r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: BufferUnderflowException -> L7
        int r8 = r6 + 2;     // Catch: BufferUnderflowException -> L7
        int r9 = r3[r6 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: BufferUnderflowException -> L7
        r6 = r6 + 3;     // Catch: BufferUnderflowException -> L7
        int r11 = r5 + 1;     // Catch: BufferUnderflowException -> L7
        r4[r5] = ((r9 << 8) | ((r7 << 16) | ViewCompat.MEASURED_STATE_MASK)) | (r3[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: BufferUnderflowException -> L7
        r5 = r11;
        goto L4
    L9:
        return r4;
    L7:
        e = move-exception;
        if (Log.isLoggable("GifHeaderParser", 3) == false) goto L13;
        Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
    L13:
        this.f24512c.f24498b = 1;
        return r4;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int r6) {
        boolean r3 = false;
    L3:
        if (r3 == true) goto L40;
        if (b() == true) goto L71;
        if (this.f24512c.f24499c > r6) goto L72;
        int r4 = d();
        if (r4 != 33) goto L11;
        int r5 = d();
        if (r5 != 1) goto L23;
        q();
        goto L3
    L23:
        if (r5 != 249) goto L25;
        this.f24512c.f24500d = new GifFrame();
        j();
        goto L3
    L25:
        if (r5 != 254) goto L27;
        q();
        goto L3
    L27:
        if (r5 != 255) goto L28;
        f();
        StringBuilder r7 = new StringBuilder();
        int r8 = 0;
    L31:
        if (r8 >= 11) goto L34;
        r7.append((char) this.f24510a[r8]);
        r8 = r8 + 1;
        goto L31
    L34:
        if (r7.toString().equals("NETSCAPE2.0") == true) goto L35;
        q();
        goto L3
    L35:
        m();
        goto L3
    L28:
        q();
        goto L3
    L11:
        if (r4 != 44) goto L13;
        GifHeader r9 = this.f24512c;
        if (r9.f24500d != null) goto L19;
        r9.f24500d = new GifFrame();
    L19:
        e();
        goto L3
    L13:
        if (r4 != 59) goto L14;
        r3 = true;
        goto L3
    L14:
        this.f24512c.f24498b = 1;
        goto L3
    L72:
        return;
    L71:
        return;
    }

    private void j() {
        d();
        int r3 = d();
        GifFrame r4 = this.f24512c.f24500d;
        int r5 = (r3 & 28) >> 2;
        r4.f24492g = r5;
        boolean r6 = true;
        if (r5 != 0) goto L6;
        r4.f24492g = 1;
    L6:
        if ((r3 & 1) != 0) goto L9;
        r6 = false;
    L9:
        r4.f24491f = r6;
        int r7 = n();
        if (r7 >= 2) goto L12;
        r7 = 10;
    L12:
        GifFrame r8 = this.f24512c.f24500d;
        r8.f24494i = r7 * 10;
        r8.f24493h = d();
        d();
    }

    private void k() {
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
    L4:
        if (r4 >= 6) goto L7;
        r3.append((char) d());
        r4 = r4 + 1;
        goto L4
    L7:
        if (r3.toString().startsWith(ImageFormats.V22_GIF_FORMAT) == true) goto L10;
        this.f24512c.f24498b = 1;
        return;
    L10:
        l();
        if (this.f24512c.f24504h == true) goto L13;
        return;
    L13:
        if (b() == true) goto L18;
        GifHeader r5 = this.f24512c;
        r5.f24497a = g(r5.f24505i);
        GifHeader r6 = this.f24512c;
        r6.f24508l = r6.f24497a[r6.f24506j];
        return;
    }

    private void l() {
        this.f24512c.f24502f = n();
        this.f24512c.f24503g = n();
        int r3 = d();
        GifHeader r4 = this.f24512c;
        if ((r3 & 128) == 0) goto L5;
        boolean r5 = true;
    L6:
        r4.f24504h = r5;
        r4.f24505i = (int) Math.pow(2.0d, (r3 & 7) + 1);
        this.f24512c.f24506j = d();
        this.f24512c.f24507k = d();
        return;
    L5:
        r5 = false;
        goto L6
    }

    private void m() {
    L2:
        f();
        byte[] r3 = this.f24510a;
        if (r3[0] != 1) goto L6;
        int r4 = r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r3[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = (r5 << 8) | r4;
        this.f24512c.f24509m = r6;
    L6:
        if (this.f24513d <= 0) goto L9;
        if (b() == false) goto L2;
        return;
    }

    private int n() {
        return this.f24511b.getShort();
    }

    private void o() {
        this.f24511b = null;
        Arrays.fill(this.f24510a, (byte) 0);
        this.f24512c = new GifHeader();
        this.f24513d = 0;
    }

    private void q() {
    L2:
        int r3 = d();
        int r4 = Math.min(this.f24511b.position() + r3, this.f24511b.limit());
        this.f24511b.position(r4);
        if (r3 > 0) goto L2;
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f24511b = null;
        this.f24512c = null;
    }

    public GifHeader c() {
        if (this.f24511b == null) goto L16;
        if (b() == true) goto L7;
        k();
        if (b() == true) goto L14;
        h();
        GifHeader r3 = this.f24512c;
        if (r3.f24499c >= 0) goto L14;
        r3.f24498b = 1;
    L14:
        return this.f24512c;
    L7:
        return this.f24512c;
    L16:
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public GifHeaderParser p(ByteBuffer r3) {
        o();
        ByteBuffer r4 = r3.asReadOnlyBuffer();
        this.f24511b = r4;
        r4.position(0);
        this.f24511b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
