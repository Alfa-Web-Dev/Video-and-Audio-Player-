package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class StandardGifDecoder implements GifDecoder {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f24514u = "StandardGifDecoder";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f24515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f24516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GifDecoder.BitmapProvider f24517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f24518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f24519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f24520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f24521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f24522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f24523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f24524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f24525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private GifHeader f24526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f24527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f24529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f24532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f24533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f24534t;

    static {
    }

    public StandardGifDecoder(GifDecoder.BitmapProvider r3, GifHeader r4, ByteBuffer r5, int r6) {
        this(r3);
        q(r4, r5, r6);
    }

    private int i(int r10, int r11, int r12) {
        int r3 = r10;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
    L4:
        if (r3 >= (this.f24530p + r10)) goto L12;
        byte[] r9 = this.f24523i;
        if (r3 >= r9.length) goto L12;
        if (r3 >= r11) goto L12;
        int r13 = this.f24515a[r9[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r13 == 0) goto L11;
        r4 = r4 + ((r13 >> 24) & 255);
        r5 = r5 + ((r13 >> 16) & 255);
        r6 = r6 + ((r13 >> 8) & 255);
        r7 = r7 + (r13 & 255);
        r8 = r8 + 1;
    L11:
        r3 = r3 + 1;
    L12:
        int r14 = r10 + r12;
        int r15 = r14;
    L14:
        if (r15 >= (this.f24530p + r14)) goto L22;
        byte[] r16 = this.f24523i;
        if (r15 >= r16.length) goto L22;
        if (r15 >= r11) goto L22;
        int r17 = this.f24515a[r16[r15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r17 == 0) goto L21;
        r4 = r4 + ((r17 >> 24) & 255);
        r5 = r5 + ((r17 >> 16) & 255);
        r6 = r6 + ((r17 >> 8) & 255);
        r7 = r7 + (r17 & 255);
        r8 = r8 + 1;
    L21:
        r15 = r15 + 1;
    L22:
        if (r8 != 0) goto L25;
        return 0;
    L25:
        return ((((r4 / r8) << 24) | ((r5 / r8) << 16)) | ((r6 / r8) << 8)) | (r7 / r8);
    }

    private void j(GifFrame r24) {
        int[] r3 = this.f24524j;
        int r4 = r24.f24489d;
        int r5 = this.f24530p;
        int r6 = r4 / r5;
        int r7 = r24.f24487b / r5;
        int r8 = r24.f24488c / r5;
        int r9 = r24.f24486a / r5;
        if (this.f24525k != 0) goto L5;
        boolean r10 = true;
    L6:
        int r11 = this.f24532r;
        int r12 = this.f24531q;
        byte[] r13 = this.f24523i;
        int[] r14 = this.f24515a;
        Boolean r15 = this.f24533s;
        int r16 = 8;
        int r17 = 0;
        int r18 = 0;
        int r19 = 1;
    L7:
        if (r18 >= r6) goto L56;
        int[] r110 = r3;
        if (r24.f24490e == false) goto L23;
        if (r17 < r6) goto L21;
        int r20 = r19 + 1;
        int r21 = r6;
        if (r20 != 2) goto L14;
        r19 = r20;
        r17 = 4;
    L22:
        int r22 = r17 + r16;
    L24:
        int r23 = r17 + r7;
        if (r5 != 1) goto L27;
        boolean r111 = true;
    L28:
        if (r23 >= r12) goto L53;
        int r25 = r23 * r11;
        int r26 = r25 + r9;
        int r27 = r26 + r8;
        int r28 = r25 + r11;
        if (r28 >= r27) goto L32;
        r27 = r28;
    L32:
        int r29 = r22;
        int r30 = (r18 * r5) * r24.f24488c;
        if (r111 == false) goto L44;
        int r31 = r26;
    L35:
        if (r31 >= r27) goto L43;
        int r112 = r31;
        int r32 = r14[r13[r30] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        if (r32 == 0) goto L39;
        r110[r112] = r32;
    L42:
        r30 = r30 + r5;
        r31 = r112 + 1;
        goto L35
    L39:
        if (r10 == false) goto L42;
        if (r15 != null) goto L42;
        r15 = Boolean.TRUE;
    L43:
        int r113 = r5;
    L54:
        r18 = r18 + 1;
        r5 = r113;
        r3 = r110;
        r6 = r21;
        r17 = r29;
        goto L7
    L44:
        int r33 = ((r27 - r26) * r5) + r30;
        r113 = r5;
        int r34 = r26;
    L45:
        if (r34 >= r27) goto L54;
        int r210 = r27;
        int r35 = i(r30, r33, r24.f24488c);
        if (r35 == 0) goto L49;
        r110[r34] = r35;
    L52:
        r30 = r30 + r113;
        r34 = r34 + 1;
        r27 = r210;
        goto L45
    L49:
        if (r10 == false) goto L52;
        if (r15 != null) goto L52;
        r15 = Boolean.TRUE;
        goto L52
    L53:
        r29 = r22;
        goto L43
    L27:
        r111 = false;
        goto L28
    L14:
        if (r20 != 3) goto L16;
        r19 = r20;
        r16 = 4;
        r17 = 2;
        goto L22
    L16:
        if (r20 == 4) goto L18;
        r19 = r20;
        goto L22
    L18:
        r19 = r20;
        r17 = 1;
        r16 = 2;
        goto L22
    L21:
        r21 = r6;
        goto L22
    L23:
        r21 = r6;
        r22 = r17;
        r17 = r18;
        goto L24
    L56:
        if (this.f24533s != null) goto L74;
        if (r15 != null) goto L59;
        boolean r114 = false;
    L60:
        this.f24533s = Boolean.valueOf(r114);
        return;
    L59:
        r114 = r15.booleanValue();
        goto L60
    L74:
        return;
    L5:
        r10 = false;
        goto L6
    }

    private void k(GifFrame r19) {
        GifFrame r3 = r19;
        int[] r4 = this.f24524j;
        int r5 = r3.f24489d;
        int r6 = r3.f24487b;
        int r7 = r3.f24488c;
        int r8 = r3.f24486a;
        if (this.f24525k != 0) goto L5;
        boolean r9 = true;
    L6:
        int r10 = this.f24532r;
        byte[] r11 = this.f24523i;
        int[] r12 = this.f24515a;
        int r14 = 0;
        byte r15 = -1;
    L7:
        if (r14 >= r5) goto L21;
        int r16 = (r14 + r6) * r10;
        int r17 = r16 + r8;
        int r13 = r17 + r7;
        int r18 = r16 + r10;
        if (r18 >= r13) goto L11;
        r13 = r18;
    L11:
        int r20 = r3.f24488c * r14;
        int r110 = r17;
    L12:
        if (r110 >= r13) goto L20;
        byte r21 = r11[r20];
        int[] r111 = r4;
        int r22 = r21 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r22 == r15) goto L19;
        int r23 = r12[r22];
        if (r23 == 0) goto L18;
        r111[r110] = r23;
        goto L19
    L18:
        r15 = r21;
    L19:
        r20 = r20 + 1;
        r110 = r110 + 1;
        r4 = r111;
        goto L12
    L20:
        r14 = r14 + 1;
        r3 = r19;
        goto L7
    L21:
        Boolean r24 = this.f24533s;
        if (r24 == null) goto L26;
        if (r24.booleanValue() == false) goto L26;
    L30:
        boolean r25 = true;
    L32:
        this.f24533s = Boolean.valueOf(r25);
        return;
    L26:
        if (this.f24533s != null) goto L31;
        if (r9 == false) goto L31;
        if (r15 != (-1)) goto L30;
    L31:
        r25 = false;
        goto L32
    L5:
        r9 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void l(GifFrame r29) {
        StandardGifDecoder r3 = this;
        if (r29 == null) goto L5;
        r3.f24518d.position(r29.f24495j);
    L5:
        if (r29 != null) goto L8;
        GifHeader r4 = r3.f24526l;
        int r5 = r4.f24502f;
        int r6 = r4.f24503g;
    L7:
        int r7 = r5 * r6;
        byte[] r8 = r3.f24523i;
        if (r8 != null) goto L12;
    L13:
        r3.f24523i = r3.f24517c.a(r7);
    L14:
        byte[] r9 = r3.f24523i;
        if (r3.f24520f != null) goto L17;
        r3.f24520f = new short[4096];
    L17:
        short[] r10 = r3.f24520f;
        if (r3.f24521g != null) goto L20;
        r3.f24521g = new byte[4096];
    L20:
        byte[] r11 = r3.f24521g;
        if (r3.f24522h != null) goto L23;
        r3.f24522h = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
    L23:
        byte[] r12 = r3.f24522h;
        int r13 = r3.p();
        int r14 = 1 << r13;
        int r15 = r14 + 1;
        int r16 = r14 + 2;
        int r17 = r13 + 1;
        int r18 = (1 << r17) - 1;
        byte r19 = 0;
        int r110 = 0;
    L24:
        if (r110 >= r14) goto L26;
        r10[r110] = 0;
        r11[r110] = (byte) r110;
        r110 = r110 + 1;
        goto L24
    L26:
        byte[] r111 = r3.f24519e;
        int r23 = r17;
        int r21 = r16;
        int r22 = r18;
        int r20 = 0;
        int r112 = 0;
        int r113 = 0;
        int r114 = 0;
        int r115 = 0;
        int r24 = 0;
        int r25 = 0;
        int r26 = 0;
        int r27 = -1;
    L27:
        if (r20 >= r7) goto L63;
        if (r112 != 0) goto L34;
        r112 = r3.o();
        if (r112 <= 0) goto L31;
        r113 = r19;
        goto L34
    L31:
        r3.f24529o = 3;
    L34:
        r115 = r115 + ((r111[r113] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r114);
        r113 = r113 + 1;
        r112 = r112 - 1;
        int r116 = r114 + 8;
        r21 = r21;
        int r117 = r23;
        int r28 = r27;
        short[] r210 = r10;
        int r30 = r25;
    L35:
        r11 = r11;
        if (r116 < r117) goto L62;
        int r31 = r115 & r22;
        r115 = r115 >> r117;
        r116 = r116 - r117;
        if (r31 == r14) goto L39;
        if (r31 == r15) goto L41;
        byte[] r211 = r12;
        if (r28 == (-1)) goto L45;
        if (r31 < r21) goto L48;
        r211[r26] = (byte) r30;
        r26 = r26 + 1;
        short r32 = r28;
    L49:
        if (r32 < r14) goto L51;
        r211[r26] = r11[r32];
        r26 = r26 + 1;
        r32 = r210[r32];
        goto L49
    L51:
        int r33 = r11[r32] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte r34 = (byte) r33;
        r9[r24] = r34;
    L52:
        r24 = r24 + 1;
        r20 = r20 + 1;
        if (r26 <= 0) goto L56;
        r26 = r26 - 1;
        r9[r24] = r211[r26];
        goto L52
    L56:
        if (r21 >= 4096) goto L61;
        r210[r21] = (short) r28;
        r11[r21] = r34;
        r21 = r21 + 1;
        if ((r21 & r22) != 0) goto L61;
        if (r21 >= 4096) goto L61;
        r117 = r117 + 1;
        r22 = r22 + r21;
    L61:
        r28 = r31;
        r12 = r211;
        r30 = r33;
        goto L35
    L48:
        r32 = r31;
        goto L49
    L45:
        r9[r24] = r11[r31];
        r24 = r24 + 1;
        r20 = r20 + 1;
        r28 = r31;
        r30 = r28;
        r12 = r211;
        goto L35
    L41:
        r25 = r30;
    L42:
        r114 = r116;
        r10 = r210;
        r11 = r11;
        r19 = 0;
        r27 = r28;
        r23 = r117;
        r3 = this;
        goto L27
    L39:
        r117 = r17;
        r21 = r16;
        r22 = r18;
        r28 = -1;
        goto L35
    L62:
        r25 = r30;
    L63:
        Arrays.fill(r9, r24, r7, r19);
        return;
    L12:
        if (r8.length >= r7) goto L14;
    L8:
        r5 = r29.f24488c;
        r6 = r29.f24489d;
        goto L7
    }

    private Bitmap n() {
        Boolean r3 = this.f24533s;
        if (r3 != null) goto L5;
    L8:
        Bitmap.Config r4 = Bitmap.Config.ARGB_8888;
    L9:
        Bitmap r5 = this.f24517c.b(this.f24532r, this.f24531q, r4);
        r5.setHasAlpha(true);
        return r5;
    L5:
        if (r3.booleanValue() == true) goto L8;
        r4 = this.f24534t;
        goto L9
    }

    private int o() {
        int r3 = p();
        if (r3 > 0) goto L5;
        return r3;
    L5:
        ByteBuffer r4 = this.f24518d;
        r4.get(this.f24519e, 0, Math.min(r3, r4.remaining()));
        return r3;
    }

    private int p() {
        return this.f24518d.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private Bitmap r(GifFrame r9, GifFrame r10) {
        int[] r3 = this.f24524j;
        int r4 = 0;
        if (r10 != null) goto L9;
        Bitmap r5 = this.f24527m;
        if (r5 == null) goto L7;
        this.f24517c.c(r5);
    L7:
        this.f24527m = null;
        Arrays.fill(r3, 0);
    L9:
        if (r10 != null) goto L11;
    L15:
        if (r10 == null) goto L38;
        int r6 = r10.f24492g;
        if (r6 <= 0) goto L38;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L38;
        Bitmap r7 = this.f24527m;
        if (r7 == null) goto L38;
        int r8 = this.f24532r;
        r7.getPixels(r3, 0, r8, 0, 0, r8, this.f24531q);
        goto L38
    L21:
        if (r9.f24491f == true) goto L28;
        GifHeader r11 = this.f24526l;
        int r12 = r11.f24508l;
        if (r9.f24496k != null) goto L25;
    L27:
        r4 = r12;
        goto L28
    L25:
        if (r11.f24506j != r9.f24493h) goto L27;
    L28:
        int r13 = r10.f24489d;
        int r14 = this.f24530p;
        int r15 = r13 / r14;
        int r16 = r10.f24487b / r14;
        int r17 = r10.f24488c / r14;
        int r18 = r10.f24486a / r14;
        int r19 = this.f24532r;
        int r20 = (r16 * r19) + r18;
        int r21 = (r15 * r19) + r20;
    L29:
        if (r20 >= r21) goto L38;
        int r110 = r20 + r17;
        int r22 = r20;
    L31:
        if (r22 >= r110) goto L33;
        r3[r22] = r4;
        r22 = r22 + 1;
        goto L31
    L33:
        r20 = r20 + this.f24532r;
    L38:
        l(r9);
        if (r9.f24490e == false) goto L41;
    L44:
        j(r9);
    L46:
        if (this.f24528n == false) goto L54;
        int r23 = r9.f24492g;
        if (r23 == 0) goto L51;
        if (r23 != 1) goto L54;
    L51:
        if (this.f24527m != null) goto L53;
        this.f24527m = n();
    L53:
        Bitmap r24 = this.f24527m;
        int r25 = this.f24532r;
        r24.setPixels(r3, 0, r25, 0, 0, r25, this.f24531q);
    L54:
        Bitmap r26 = n();
        int r27 = this.f24532r;
        r26.setPixels(r3, 0, r27, 0, 0, r27, this.f24531q);
        return r26;
    L41:
        if (this.f24530p != 1) goto L44;
        k(r9);
        goto L46
    L11:
        if (r10.f24492g != 3) goto L15;
        if (this.f24527m != null) goto L15;
        Arrays.fill(r3, 0);
        goto L15
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void a(Bitmap.Config r6) {
        Bitmap.Config r3 = Bitmap.Config.ARGB_8888;
        if (r6 == r3) goto L9;
        Bitmap.Config r4 = Bitmap.Config.RGB_565;
        if (r6 == r4) goto L9;
        throw new IllegalArgumentException("Unsupported format: " + r6 + ", must be one of " + r3 + " or " + r4);
    L9:
        this.f24534t = r6;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void b() {
        this.f24525k = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int c() {
        return this.f24525k;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f24526l = null;
        byte[] r3 = this.f24523i;
        if (r3 == null) goto L5;
        this.f24517c.e(r3);
    L5:
        int[] r4 = this.f24524j;
        if (r4 == null) goto L8;
        this.f24517c.f(r4);
    L8:
        Bitmap r5 = this.f24527m;
        if (r5 == null) goto L11;
        this.f24517c.c(r5);
    L11:
        this.f24527m = null;
        this.f24518d = null;
        this.f24533s = null;
        byte[] r6 = this.f24519e;
        if (r6 == null) goto L15;
        this.f24517c.e(r6);
        return;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int d() {
        return (this.f24518d.limit() + this.f24523i.length) + (this.f24524j.length * 4);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized Bitmap e() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f24526l.f24499c > 0) goto L6;
    L10:
        String r3 = f24514u;     // Catch: Throwable -> L8
        if (Log.isLoggable(r3, 3) == false) goto L13;
        Log.d(r3, "Unable to decode frame, frameCount=" + this.f24526l.f24499c + ", framePointer=" + this.f24525k);     // Catch: Throwable -> L8
    L13:
        this.f24529o = 1;     // Catch: Throwable -> L8
    L14:
        int r4 = this.f24529o;     // Catch: Throwable -> L8
        if (r4 != 1) goto L17;
    L48:
        String r5 = f24514u;     // Catch: Throwable -> L8
        if (Log.isLoggable(r5, 3) == false) goto L51;
        Log.d(r5, "Unable to decode frame, status=" + this.f24529o);     // Catch: Throwable -> L8
    L51:
        monitor-exit(this);
        return null;
    L17:
        if (r4 == 2) goto L48;
        this.f24529o = 0;     // Catch: Throwable -> L8
        if (this.f24519e != null) goto L22;
        this.f24519e = this.f24517c.a(255);     // Catch: Throwable -> L8
    L22:
        GifFrame r6 = (GifFrame) this.f24526l.f24501e.get(this.f24525k);     // Catch: Throwable -> L8
        int r7 = this.f24525k - 1;     // Catch: Throwable -> L8
        if (r7 < 0) goto L25;
        GifFrame r8 = (GifFrame) this.f24526l.f24501e.get(r7);     // Catch: Throwable -> L8
    L26:
        int[] r9 = r6.f24496k;     // Catch: Throwable -> L8
        if (r9 != null) goto L30;
        r9 = this.f24526l.f24497a;     // Catch: Throwable -> L8
    L30:
        this.f24515a = r9;     // Catch: Throwable -> L8
        if (r9 != null) goto L39;
        String r10 = f24514u;     // Catch: Throwable -> L8
        if (Log.isLoggable(r10, 3) == false) goto L35;
        Log.d(r10, "No valid color table found for frame #" + this.f24525k);     // Catch: Throwable -> L8
    L35:
        this.f24529o = 1;     // Catch: Throwable -> L8
        monitor-exit(this);
        return null;
    L39:
        if (r6.f24491f == false) goto L45;
        System.arraycopy(r9, 0, this.f24516b, 0, r9.length);     // Catch: Throwable -> L8
        int[] r11 = this.f24516b;     // Catch: Throwable -> L8
        this.f24515a = r11;     // Catch: Throwable -> L8
        r11[r6.f24493h] = 0;     // Catch: Throwable -> L8
        if (r6.f24492g != 2) goto L45;
        if (this.f24525k != 0) goto L45;
        this.f24533s = Boolean.TRUE;     // Catch: Throwable -> L8
    L45:
        Bitmap r12 = r(r6, r8);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r12;
    L25:
        r8 = null;
        goto L26
    L6:
        if (this.f24525k >= 0) goto L14;
        goto L14
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void f() {
        this.f24525k = (this.f24525k + 1) % this.f24526l.f24499c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int g() {
        return this.f24526l.f24499c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public ByteBuffer getData() {
        return this.f24518d;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int h() {
        if (this.f24526l.f24499c <= 0) goto L9;
        int r3 = this.f24525k;
        if (r3 >= 0) goto L8;
        return 0;
    L8:
        return m(r3);
    L9:
        return 0;
    }

    public int m(int r3) {
        if (r3 < 0) goto L7;
        GifHeader r4 = this.f24526l;
        if (r3 < r4.f24499c) goto L6;
        return -1;
    L6:
        return ((GifFrame) r4.f24501e.get(r3)).f24494i;
    L7:
        return -1;
    }

    public synchronized void q(GifHeader r3, ByteBuffer r4, int r5) {
        monitor-enter(this);
        if (r5 <= 0) goto L16;
        int r6 = Integer.highestOneBit(r5);     // Catch: Throwable -> L10
        this.f24529o = 0;     // Catch: Throwable -> L10
        this.f24526l = r3;     // Catch: Throwable -> L10
        this.f24525k = -1;     // Catch: Throwable -> L10
        ByteBuffer r7 = r4.asReadOnlyBuffer();     // Catch: Throwable -> L10
        this.f24518d = r7;     // Catch: Throwable -> L10
        r7.position(0);     // Catch: Throwable -> L10
        this.f24518d.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L10
        this.f24528n = false;     // Catch: Throwable -> L10
        Iterator r8 = r3.f24501e.iterator();     // Catch: Throwable -> L10
    L6:
        if (r8.hasNext() == false) goto L12;
        if (((GifFrame) r8.next()).f24492g != 3) goto L6;
        this.f24528n = true;     // Catch: Throwable -> L10
    L12:
        this.f24530p = r6;     // Catch: Throwable -> L10
        int r9 = r3.f24502f;     // Catch: Throwable -> L10
        this.f24532r = r9 / r6;     // Catch: Throwable -> L10
        int r10 = r3.f24503g;     // Catch: Throwable -> L10
        this.f24531q = r10 / r6;     // Catch: Throwable -> L10
        this.f24523i = this.f24517c.a(r9 * r10);     // Catch: Throwable -> L10
        this.f24524j = this.f24517c.d(this.f24532r * this.f24531q);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L16:
        throw new IllegalArgumentException("Sample size must be >=0, not: " + r5);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public StandardGifDecoder(GifDecoder.BitmapProvider r3) {
        this.f24516b = new int[256];
        this.f24534t = Bitmap.Config.ARGB_8888;
        this.f24517c = r3;
        this.f24526l = new GifHeader();
    }
}
