package com.facebook.ads.redexgen.X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C7R extends IR {
    public static TimeInterpolator A0B;
    public static String[] A0C;
    public ArrayList<AbstractC1980jE> A00;
    public ArrayList<ArrayList<AbstractC1980jE>> A01;
    public ArrayList<AbstractC1980jE> A02;
    public ArrayList<ArrayList<C1935iT>> A03;
    public ArrayList<AbstractC1980jE> A04;
    public ArrayList<ArrayList<C1936iU>> A05;
    public ArrayList<AbstractC1980jE> A06;
    public ArrayList<AbstractC1980jE> A07;
    public ArrayList<C1935iT> A08;
    public ArrayList<C1936iU> A09;
    public ArrayList<AbstractC1980jE> A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final void A0H() {
        int r3 = this.A09.size() - 1;
    L4:
        if (r3 < 0) goto L6;
        C1936iU r4 = this.A09.get(r3);
        View r5 = r4.A04.A0H;
        r5.setTranslationY(0.0f);
        r5.setTranslationX(0.0f);
        A0U(r4.A04);
        this.A09.remove(r3);
        r3 = r3 - 1;
        goto L4
    L6:
        int r6 = this.A0A.size() - 1;
    L7:
        if (r6 < 0) goto L9;
        A0V(this.A0A.get(r6));
        this.A0A.remove(r6);
        r6 = r6 - 1;
        goto L7
    L9:
        int r7 = this.A07.size() - 1;
    L11:
        if (r7 < 0) goto L13;
        AbstractC1980jE r8 = this.A07.get(r7);
        r8.A0H.setAlpha(1.0f);
        A0T(r8);
        this.A07.remove(r7);
        r7 = r7 - 1;
        goto L11
    L13:
        int r9 = this.A08.size() - 1;
    L14:
        if (r9 < 0) goto L16;
        A00(this.A08.get(r9));
        r9 = r9 - 1;
        goto L14
    L16:
        this.A08.clear();
        if (A0M() == true) goto L19;
        return;
    L19:
        int r10 = this.A05.size() - 1;
    L20:
        if (r10 < 0) goto L28;
        ArrayList<C1936iU> r11 = this.A05.get(r10);
        int r12 = r11.size() - 1;
    L22:
        if (r12 < 0) goto L27;
        C1936iU r13 = r11.get(r12);
        View r14 = r13.A04.A0H;
        r14.setTranslationY(0.0f);
        r14.setTranslationX(0.0f);
        A0U(r13.A04);
        r11.remove(r12);
        if (r11.isEmpty() == false) goto L26;
        this.A05.remove(r11);
    L26:
        r12 = r12 - 1;
        goto L22
    L27:
        r10 = r10 - 1;
        goto L20
    L28:
        int r15 = this.A01.size() - 1;
    L29:
        if (r15 < 0) goto L37;
        ArrayList<AbstractC1980jE> r16 = this.A01.get(r15);
        int r17 = r16.size() - 1;
    L31:
        if (r17 < 0) goto L36;
        AbstractC1980jE r18 = r16.get(r17);
        r18.A0H.setAlpha(1.0f);
        A0T(r18);
        r16.remove(r17);
        if (r16.isEmpty() == false) goto L35;
        this.A01.remove(r16);
    L35:
        r17 = r17 - 1;
        goto L31
    L36:
        r15 = r15 - 1;
        goto L29
    L37:
        int r19 = this.A03.size() - 1;
    L38:
        if (r19 < 0) goto L46;
        ArrayList<C1935iT> r20 = this.A03.get(r19);
        int r21 = r20.size() - 1;
    L40:
        if (r21 < 0) goto L45;
        A00(r20.get(r21));
        if (r20.isEmpty() == false) goto L44;
        this.A03.remove(r20);
    L44:
        r21 = r21 - 1;
        goto L40
    L45:
        r19 = r19 - 1;
        goto L38
    L46:
        A03(this.A06);
        A03(this.A04);
        A03(this.A00);
        A03(this.A02);
        A0G();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final void A0I() {
        boolean r8 = !this.A0A.isEmpty();
        boolean r11 = !this.A09.isEmpty();
        boolean r10 = !this.A08.isEmpty();
        boolean r4 = !this.A07.isEmpty();
        if (r8 == true) goto L8;
        if (r11 == true) goto L8;
        if (r4 == true) goto L8;
        if (r10 == true) goto L8;
        return;
    L8:
        Iterator<AbstractC1980jE> r3 = this.A0A.iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        A01(r3.next());
        goto L10
    L12:
        this.A0A.clear();
        if (r11 == false) goto L17;
        ArrayList<C1936iU> r5 = new ArrayList();
        r5.addAll(this.A09);
        this.A05.add(r5);
        this.A09.clear();
        RunnableC1927iL r6 = new RunnableC1927iL(this, r5);
        if (r8 == false) goto L41;
        AbstractC1882hb.A0E(r5.get(0).A04.A0H, r6, A0D());
        goto L17
    L41:
        r6.run();
    L17:
        if (r10 == false) goto L21;
        ArrayList<C1935iT> r7 = new ArrayList();
        r7.addAll(this.A08);
        this.A03.add(r7);
        this.A08.clear();
        RunnableC1928iM r9 = new RunnableC1928iM(this, r7);
        if (r8 == false) goto L40;
        AbstractC1882hb.A0E(r7.get(0).A05.A0H, r9, A0D());
        goto L21
    L40:
        r9.run();
    L21:
        if (r4 == false) goto L45;
        ArrayList<AbstractC1980jE> r12 = new ArrayList();
        r12.addAll(this.A07);
        this.A01.add(r12);
        this.A07.clear();
        RunnableC1929iN r13 = new RunnableC1929iN(this, r12);
        if (r8 == true) goto L26;
        if (r11 == true) goto L26;
        if (r10 == true) goto L26;
        r13.run();
        return;
    L26:
        long r14 = 0;
        if (A0C[0].charAt(3) == 'S') goto L43;
        String[] r15 = A0C;
        r15[4] = "oGS3g0YSOogxL8fDiPQ9wWzcLRV8E0qu";
        r15[3] = "UwBhVdK7HoWqzQqehBBKiWd5H5AJwN9O";
        if (r8 == false) goto L38;
        long r16 = A0D();
    L31:
        if (r11 == false) goto L37;
        long r17 = A0C();
    L33:
        if (r10 == false) goto L35;
        r14 = A0B();
    L35:
        AbstractC1882hb.A0E(r12.get(0).A0H, r13, Math.max(r17, r14) + r16);
        return;
    L37:
        r17 = 0;
        goto L33
    L38:
        r16 = 0;
        goto L31
    L43:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.IR
    public final boolean A0Z(AbstractC1980jE r9, int r10, int r11, int r12, int r13) {
        View r3 = r9.A0H;
        int r4 = r10 + ((int) r9.A0H.getTranslationX());
        int r5 = r11 + ((int) r9.A0H.getTranslationY());
        A02(r9);
        int r6 = r12 - r4;
        int r7 = r13 - r5;
        if (r6 != 0) goto L7;
        if (r7 != 0) goto L7;
        A0U(r9);
        return false;
    L7:
        if (r6 == 0) goto L9;
        r3.setTranslationX(-r6);
    L9:
        if (r7 == 0) goto L11;
        r3.setTranslationY(-r7);
    L11:
        this.A09.add(new C1936iU(r9, r4, r5, r12, r13));
        return true;
    }

    static {
        A0C = new String[]{"K3xavpXOVVnTPS8V8FmisIpuez1NdmFn", "QjoCrUVtXYT15qNhmppxWCsnlOvXMRWn", "HVYav4KnfeU3lAWSFDiSVAYelCZD7hW1", "SKhwmHHGUoQzTLK2kw5WKB1efbL3jYLm", "aZpNXGptJoOcjVlsPlgA0RFw1bcc4fI1", "y8DDj9eTKGlZyxtiH83YwnquX80t2qUq", "Eqht3urb", "PkOCx2w9GPXTa0iGANdHxOJetOGxrMw0"};
    }

    public C7R() {
        this.A0A = new ArrayList();
        this.A07 = new ArrayList();
        this.A09 = new ArrayList();
        this.A08 = new ArrayList();
        this.A01 = new ArrayList();
        this.A05 = new ArrayList();
        this.A03 = new ArrayList();
        this.A00 = new ArrayList();
        this.A04 = new ArrayList();
        this.A06 = new ArrayList();
        this.A02 = new ArrayList();
    }

    private void A00(C1935iT r3) {
        if (r3.A05 == null) goto L6;
        A05(r3, r3.A05);
    L6:
        if (r3.A04 == null) goto L9;
        A05(r3, r3.A04);
        return;
    }

    private void A01(AbstractC1980jE r5) {
        View r3 = r5.A0H;
        ViewPropertyAnimator r4 = r3.animate();
        this.A06.add(r5);
        ViewPropertyAnimator animation = r4.setDuration(A0D());
        animation.alpha(0.0f).setListener(new C1930iO(this, r5, r4, r3)).start();
    }

    private void A02(AbstractC1980jE r3) {
        if (A0B != null) goto L5;
        A0B = new ValueAnimator().getInterpolator();
    L5:
        r3.A0H.animate().setInterpolator(A0B);
        A0L(r3);
    }

    private final void A03(List<AbstractC1980jE> r3) {
        int r4 = r3.size() - 1;
    L3:
        if (r4 < 0) goto L5;
        r3.get(r4).A0H.animate().cancel();
        r4 = r4 - 1;
        goto L3
    }

    private void A04(List<C1935iT> r4, AbstractC1980jE r5) {
        int r3 = r4.size() - 1;
    L3:
        if (r3 < 0) goto L12;
        C1935iT changeInfo = r4.get(r3);
        if (A05(changeInfo, r5) == false) goto L11;
        if (changeInfo.A05 != null) goto L11;
        if (changeInfo.A04 != null) goto L11;
        r4.remove(changeInfo);
    L11:
        r3 = r3 - 1;
        goto L3
    }

    private boolean A05(C1935iT r4, AbstractC1980jE r5) {
        boolean r3 = false;
        if (r4.A04 != r5) goto L8;
        r4.A04 = null;
    L5:
        r5.A0H.setAlpha(1.0f);
        r5.A0H.setTranslationX(0.0f);
        r5.A0H.setTranslationY(0.0f);
        A0W(r5, r3);
        return true;
    L8:
        if (r4.A05 != r5) goto L10;
        r4.A05 = null;
        r3 = true;
        goto L5
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final void A0L(AbstractC1980jE r10) {
        View r4 = r10.A0H;
        r4.animate().cancel();
        int i3 = this.A09.size() - 1;
    L4:
        if (i3 < 0) goto L9;
        if (this.A09.get(i3).A04 != r10) goto L8;
        r4.setTranslationY(0.0f);
        r4.setTranslationX(0.0f);
        A0U(r10);
        this.A09.remove(i3);
    L8:
        i3 = i3 - 1;
        goto L4
    L9:
        A04(this.A08, r10);
        if (this.A0A.remove(r10) == false) goto L13;
        r4.setAlpha(1.0f);
        A0V(r10);
    L13:
        if (this.A07.remove(r10) == false) goto L15;
        r4.setAlpha(1.0f);
        A0T(r10);
    L15:
        int i4 = this.A03.size() - 1;
    L16:
        if (i4 < 0) goto L21;
        ArrayList<C1935iT> r3 = this.A03.get(i4);
        A04(r3, r10);
        if (r3.isEmpty() == false) goto L20;
        this.A03.remove(i4);
    L20:
        i4 = i4 - 1;
        goto L16
    L21:
        int j3 = this.A05.size() - 1;
    L22:
        if (j3 < 0) goto L36;
        ArrayList<C1936iU> r8 = this.A05.get(j3);
        int r7 = r8.size() - 1;
    L24:
        if (r7 < 0) goto L35;
        if (r8.get(r7).A04 == r10) goto L27;
        r7 = r7 - 1;
        goto L24
    L27:
        r4.setTranslationY(0.0f);
        r4.setTranslationX(0.0f);
        String[] r5 = A0C;
        String r6 = r5[4];
        String r9 = r5[3];
        int i5 = r6.charAt(9);
        if (i5 != r9.charAt(9)) goto L30;
        A0C[1] = "ZnQkkSK02m4qlFQsfXGc8k1uWyp7aRL1";
        A0U(r10);
        r8.remove(r7);
        if (r8.isEmpty() == false) goto L35;
        this.A05.remove(j3);
        goto L35
    L30:
        throw new RuntimeException();
    L35:
        j3 = j3 - 1;
        goto L22
    L36:
        int r11 = this.A01.size();
        if (A0C[0].charAt(3) == 'S') goto L49;
        A0C[7] = "NHib0yCpDtVNZGbvtAXjIsv6RzrfBwwf";
        int r12 = r11 - 1;
    L39:
        if (r12 < 0) goto L46;
        ArrayList<AbstractC1980jE> r13 = this.A01.get(r12);
        if (r13.remove(r10) == false) goto L45;
        r4.setAlpha(1.0f);
        A0T(r10);
        if (r13.isEmpty() == false) goto L45;
        this.A01.remove(r12);
    L45:
        r12 = r12 - 1;
        goto L39
    L46:
        this.A06.remove(r10);
        this.A00.remove(r10);
        this.A02.remove(r10);
        this.A04.remove(r10);
        A0b();
        return;
    L49:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0M() {
        if (this.A07.isEmpty() == true) goto L5;
    L36:
        return true;
    L5:
        if (this.A08.isEmpty() == false) goto L36;
        if (this.A09.isEmpty() == false) goto L36;
        if (this.A0A.isEmpty() == false) goto L36;
        boolean r3 = this.A04.isEmpty();
        String[] r4 = A0C;
        String r5 = r4[2];
        String r6 = r4[5];
        if (r5.charAt(18) == r6.charAt(18)) goto L33;
        String[] r7 = A0C;
        r7[4] = "HATKbuX1ioRbKjbJza4uRkbMkwnilInw";
        r7[3] = "55W5G9gSwoJRpeM2nuMk9rdzPBhIsXI5";
        if (r3 == false) goto L36;
        if (this.A06.isEmpty() == false) goto L36;
        boolean r8 = this.A00.isEmpty();
        String[] r9 = A0C;
        String r10 = r9[2];
        String r11 = r9[5];
        if (r10.charAt(18) == r11.charAt(18)) goto L30;
        A0C[7] = "PBqWGImhwZdo7IXQpaNFK9QlBHxMp4wk";
        if (r8 == false) goto L36;
    L21:
        if (this.A02.isEmpty() == false) goto L36;
        if (this.A05.isEmpty() == false) goto L36;
        if (this.A01.isEmpty() == false) goto L36;
        ArrayList<ArrayList<C1935iT>> r12 = this.A03;
        if (A0C[7].charAt(30) != 'w') goto L29;
        A0C[7] = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK";
        if (r12.isEmpty() == false) goto L36;
        return false;
    L29:
        throw new RuntimeException();
    L30:
        if (r8 == false) goto L36;
    L33:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0S(AbstractC1980jE r3, List<Object> payloads) {
        if (payloads.isEmpty() == true) goto L5;
    L6:
        return true;
    L5:
        if (super.A0S(r3, payloads) == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.IR
    public final boolean A0X(AbstractC1980jE r3) {
        A02(r3);
        r3.A0H.setAlpha(0.0f);
        this.A07.add(r3);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.IR
    public final boolean A0Y(AbstractC1980jE r3) {
        A02(r3);
        this.A0A.add(r3);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.IR
    public final boolean A0a(AbstractC1980jE r14, AbstractC1980jE r15, int r16, int r17, int r18, int r19) {
        if (r14 == r15) goto L5;
        float r6 = r14.A0H.getTranslationX();
        float r5 = r14.A0H.getTranslationY();
        float prevTranslationY = r14.A0H.getAlpha();
        A02(r14);
        float prevTranslationX = r18 - r16;
        int deltaY = (int) (prevTranslationX - r6);
        float prevTranslationX2 = r19 - r17;
        int deltaX = (int) (prevTranslationX2 - r5);
        r14.A0H.setTranslationX(r6);
        r14.A0H.setTranslationY(r5);
        r14.A0H.setAlpha(prevTranslationY);
        if (r15 == null) goto L9;
        A02(r15);
        float prevTranslationX3 = -deltaY;
        r15.A0H.setTranslationX(prevTranslationX3);
        float prevTranslationX4 = -deltaX;
        r15.A0H.setTranslationY(prevTranslationX4);
        r15.A0H.setAlpha(0.0f);
    L9:
        this.A08.add(new C1935iT(r14, r15, r16, r17, r18, r19));
        return true;
    L5:
        return A0Z(r14, r16, r17, r18, r19);
    }

    public final void A0b() {
        if (A0M() == true) goto L6;
        A0G();
        return;
    }

    public final void A0c(C1935iT r7) {
        AbstractC1980jE holder = r7.A05;
        View r4 = null;
        if (holder != null) goto L14;
        View r3 = null;
    L5:
        AbstractC1980jE holder2 = r7.A04;
        if (holder2 == null) goto L9;
        r4 = holder2.A0H;
    L9:
        if (r3 == null) goto L11;
        ViewPropertyAnimator oldViewAnim = r3.animate().setDuration(A0B());
        this.A02.add(r7.A05);
        oldViewAnim.translationX(r7.A02 - r7.A00);
        oldViewAnim.translationY(r7.A03 - r7.A01);
        oldViewAnim.alpha(0.0f).setListener(new C1933iR(this, r7, oldViewAnim, r3)).start();
    L11:
        if (r4 == null) goto L15;
        ViewPropertyAnimator r5 = r4.animate();
        this.A02.add(r7.A04);
        r5.translationX(0.0f).translationY(0.0f).setDuration(A0B()).alpha(1.0f).setListener(new C1934iS(this, r7, r5, r4)).start();
        return;
    L15:
        return;
    L14:
        r3 = holder.A0H;
        goto L5
    }

    public final void A0d(AbstractC1980jE r6) {
        View r4 = r6.A0H;
        ViewPropertyAnimator r3 = r4.animate();
        this.A00.add(r6);
        ViewPropertyAnimator animation = r3.alpha(1.0f).setDuration(A0A());
        animation.setListener(new C1931iP(this, r6, r4, r3)).start();
    }

    public final void A0e(AbstractC1980jE r9, int r10, int r11, int r12, int r13) {
        View r5 = r9.A0H;
        int r4 = r12 - r10;
        int r6 = r13 - r11;
        if (r4 == 0) goto L5;
        r5.animate().translationX(0.0f);
    L5:
        if (r6 == 0) goto L7;
        r5.animate().translationY(0.0f);
    L7:
        ViewPropertyAnimator r7 = r5.animate();
        this.A04.add(r9);
        r7.setDuration(A0C()).setListener(new C1932iQ(this, r9, r4, r5, r6, r7)).start();
    }
}
