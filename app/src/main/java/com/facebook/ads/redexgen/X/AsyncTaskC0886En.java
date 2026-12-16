package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.En, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AsyncTaskC0886En extends AsyncTask<String, Void, Bitmap[]> implements InterfaceC2093l6 {
    public static byte[] A0A;
    public static String[] A0B;
    public int A00;
    public int A01;
    public InterfaceC2619th A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final WeakReference<C2616te> A06;
    public final WeakReference<C0952Hc> A07;
    public final WeakReference<ImageView> A08;
    public final WeakReference<ViewGroup> A09;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0A = new byte[]{-89, -91, -82, -91, -78, -87, -93};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final Bitmap[] A03(String... r13) {
        if (AbstractC2313oi.A02(this) == false) goto L26;
        return null;
    L26:
        String r4 = r13[0];     // Catch: Throwable -> L21
        Bitmap r7 = null;
        Bitmap r5 = null;
        C0952Hc r3 = this.A07.get();     // Catch: Throwable -> L21
        if (r3 == null) goto L9;
        r7 = new C2088kz(r3).A0O(r4, this.A00, this.A01);     // Catch: Throwable -> L17
        if (r7 == null) goto L20;
        if (this.A03 == true) goto L20;
        if (this.A04 == 0) goto L20;
        r5 = AbstractC2438qm.A01(r3, r7, this.A04, this.A05);     // Catch: Throwable -> L17
    L20:
        return new Bitmap[]{r7, r5};
    L17:
        th = move-exception;
        r3.A08().ABz(A00(0, 7, 16), AbstractC2128lf.A1V, new C2129lg(th));     // Catch: Throwable -> L21
        goto L20
    L9:
        return new Bitmap[]{null, null};
    L21:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    }

    static {
        A0B = new String[]{"Y", "r8ye64eLoQHeOJVpmB1uxWw1zCCHhuzX", "pvZIfONmKv3cVbimQPa9", "RLgA2SApOIsDDawooMs2KL5D8ZiCWoW1", "kM6akDIqkvY", "0vJdyNO9qrz2JF8Kt31GcmRDql8haFQB", "b8N1ZLVb0I2QrMIKflin5UtA7D7V4D", "X"};
        A01();
    }

    public AsyncTaskC0886En(ViewGroup r3, int r4, int r5, C0952Hc r6) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r6);
        this.A06 = null;
        this.A08 = null;
        this.A09 = new WeakReference(r3);
        this.A04 = r4;
        this.A05 = r5;
    }

    public AsyncTaskC0886En(ViewGroup r3, C0952Hc r4) {
        this(r3, 12, 16, r4);
    }

    public AsyncTaskC0886En(ImageView r4, C0952Hc r5) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r5);
        this.A06 = null;
        this.A08 = new WeakReference(r4);
        this.A09 = null;
        this.A04 = 0;
        this.A05 = 1;
    }

    public AsyncTaskC0886En(C2616te r3, C0952Hc r4) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r4);
        this.A06 = new WeakReference(r3);
        this.A08 = null;
        this.A09 = null;
        this.A04 = 12;
        this.A05 = 16;
    }

    private final void A02(Bitmap[] result) {
        if (AbstractC2313oi.A02(this) == false) goto L40;
        return;
    L40:
    L37:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (this.A08 == null) goto L20;
        ImageView imageView = this.A08.get();     // Catch: Throwable -> L37
        if (result[1] != null) goto L11;
    L17:
        if (imageView == null) goto L20;
        imageView.setImageBitmap(result[0]);     // Catch: Throwable -> L37
        goto L20
    L11:
        if (this.A03 == true) goto L17;
        if (this.A04 == 0) goto L17;
        if (imageView == null) goto L17;
        imageView.setImageBitmap(result[1]);     // Catch: Throwable -> L37
        return;
    L20:
        if (this.A06 == null) goto L25;
        C2616te r3 = this.A06.get();     // Catch: Throwable -> L37
        if (r3 == null) goto L25;
        r3.setImage(result[0], result[1]);     // Catch: Throwable -> L37
    L25:
        if (this.A09 == null) goto L34;
        if (this.A09.get() == null) goto L34;
        if (result[1] == null) goto L34;
        C0952Hc context = this.A07.get();     // Catch: Throwable -> L37
        if (context == null) goto L34;
        AbstractC2428qc.A0W(this.A09.get(), new BitmapDrawable(context.getResources(), result[1]));     // Catch: Throwable -> L37
    L34:
        if (this.A02 == null) goto L41;
        this.A02.AFA(new C2618tg(result[0]));     // Catch: Throwable -> L37
        return;
    }

    public final AsyncTaskC0886En A04() {
        this.A00 = -1;
        this.A01 = -1;
        return this;
    }

    public final AsyncTaskC0886En A05(int r3, int r4) {
        this.A00 = r3;
        this.A01 = r4;
        return this;
    }

    public final AsyncTaskC0886En A06(InterfaceC2619th r3) {
        this.A02 = r3;
        return this;
    }

    public final void A07(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L5;
        executeOnExecutor(ExecutorC2433qh.A06, new String[]{r4});
        return;
    L5:
        if (this.A02 == null) goto L10;
        this.A02.AFA(new C2618tg(null));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2093l6
    public final C0952Hc A7M() {
        return this.A07.get();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Bitmap[] doInBackground(String[] r4) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return null;
    L11:
        return A03(r4);
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Bitmap[] r4) {
        if (AbstractC2313oi.A02(this) == false) goto L15;
        return;
    L15:
        A02(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        String[] r3 = A0B;
        String r5 = r3[0];
        String r6 = r3[7];
        if (r5.length() != r6.length()) goto L12;
        String[] r7 = A0B;
        r7[0] = "X";
        r7[7] = "y";
        return;
    L12:
        throw new RuntimeException();
    }
}
