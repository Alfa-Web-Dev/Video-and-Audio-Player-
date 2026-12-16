package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class LR implements InterfaceC1706ei, InterfaceC1710en {
    public static byte[] A0C;
    public static String[] A0D;
    public static final String A0E = null;
    public int A00;
    public LA A01;
    public InterfaceC1725f2 A02;
    public C1726f3 A03;
    public InterfaceC2253nh A04;
    public List<GN> A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C0952Hc A0A;
    public final String A0B;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0C, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 106);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0C = new byte[]{124, 89, 92, 77, 73, 88, 79, 29, 92, 81, 79, 88, 92, 89, 68, 29, 81, 82, 92, 89, 88, 89, 29, 89, 92, 73, 92, 93, 114, 119, 125, 117, 62, 118, 127, 110, 110, 123, 112, 123, 122, 62, 113, 112, 62, 114, 113, 125, 117, 109, 125, 108, 123, 123, 112, 62, 127, 122, 104, 71, 66, 72, 64, 11, 71, 68, 76, 76, 78, 79, 10, 26, 7, 31, 27, 13, 26, 55, 28, 17, 24, 13, 64, 66, 79, 79, 70, 81, 119, 90, 83, 70, 54, 52, 39, 49, 54, 59, 33, 92, 94, 77, 91, 86, 81, 91, 32, 32, 55, 28, 55, 58, 51, 38, 87, 64, 82, 93, 72, 85, 74, 89, 17, 12, 3, 18, 17, 10, 13, 22, 93, 70, 65, 89, 93, 77, 97, 76, 20, 11, 7, 21};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A06(Map<String, String> r5, Map<String, String> r6) {
        new Handler().postDelayed(new LT(this, r6, A03(r5)), this.A01.A09() * 1000);     // Catch: Exception -> L4
        return;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0M(Map<String, String> r11) {
        if (A0R() == true) goto L6;
        return;
    L6:
        if (C2205mv.A26(this.A0A) == true) goto L8;
    L13:
        HashMap r8 = new HashMap();
        if (r11 == null) goto L17;
        r8.putAll(r11);
    L17:
        if (this.A01.A0j() == false) goto L19;
        r8.put(A02(99, 7, 85), String.valueOf(A0E().A04()));
        r8.put(A02(92, 7, 63), String.valueOf(A0E().A03()));
    L19:
        r8.put(A02(82, 10, 73), AdPlacementType.NATIVE.name());
        r8.put(A02(130, 8, 66), this.A0B);
        if (this.A01.A0F() == null) goto L49;
        String r4 = this.A01.A0F().A1V();
    L22:
        if (r4 == null) goto L25;
        r8.put(A02(70, 12, 2), r4);
    L25:
        if (this.A01.A0F() == null) goto L48;
        String r5 = this.A01.A0F().A1W();
    L27:
        String[] r3 = A0D;
        if (r3[0].length() == r3[7].length()) goto L45;
        if (r5 == null) goto L31;
    L30:
        r8.put(A02(106, 8, 41), r5);
    L31:
        C0952Hc r6 = this.A0A;
        InterfaceC2226nG r7 = this.A0A.A0A();
        String r9 = this.A01.A7z();
        Uri r10 = this.A01.A0E();
        if (this.A01.A0F() == null) goto L44;
        C1752fT r12 = this.A01.A0F().A33();
    L34:
        AbstractC1703ef r13 = C1704eg.A00(r6, r7, r9, r10, r8, r12);
        EnumC1700ec r14 = EnumC1700ec.A08;
        if (r13 == null) goto L38;
        r14 = r13.A0G(null);
    L38:
        if (r14 == EnumC1700ec.A05) goto L54;
        AbstractC2361pW.A04(this.A0A, A02(58, 12, 65));
        if (this.A02 == null) goto L55;
        InterfaceC1725f2 r15 = this.A02;
        if (A0D[2].length() != 10) goto L12;
        A0D[5] = "IfczvUCKZEGqvj8t95lX03j8qUuki18q";
        r15.AG0(this);
        return;
    L12:
        throw new RuntimeException();
    L55:
        return;
    L54:
        return;
    L44:
        r12 = null;
        goto L34
    L45:
        A0D[2] = "05GUJTBpuf";
        if (r5 == null) goto L31;
    L48:
        r5 = null;
        goto L27
    L49:
        r4 = null;
        goto L22
    L8:
        if (C2429qd.A03(r11) == false) goto L13;
        String r16 = A0E;
        if (A0D[4].charAt(15) != 'f') goto L12;
        A0D[6] = "D3JUlaax70Z19DqZX7Vx94n8SobUQcIP";
        Log.e(r16, A02(27, 31, 116));
    }

    static {
        A0D = new String[]{"OTBhn", "woE0GsYsDC", "jJJsRhZ6eh", "RbmDZKGZyk", "MbYnCV2deeCvNEpfUSPgn7RvJuamywdV", "va4Mi1JJiq4w08mNkhVxy34L1bzftr4W", "QQZqW8pW387BdDH3gcXSwYVoWAeaIxNz", "E72k8"};
        A04();
        A0E = LR.class.getSimpleName();
    }

    public LR(C0952Hc r3) {
        this(r3, new LA());
    }

    public LR(C0952Hc r3, LA r4) {
        this.A0B = UUID.randomUUID().toString();
        this.A00 = 200;
        this.A01 = r4;
        this.A0A = r3;
    }

    public static /* synthetic */ LA A00(LR r3) {
        return r3.A01;
    }

    public static /* synthetic */ C0952Hc A01(LR r3) {
        return r3.A0A;
    }

    private Map<String, String> A03(Map<String, String> r5) {
        HashMap r3 = new HashMap();
        String r4 = A02(138, 4, 8);
        if (r5.containsKey(r4) == false) goto L5;
        r3.put(r4, r5.get(r4));
    L5:
        String r6 = A02(122, 8, 8);
        if (r5.containsKey(r6) == false) goto L8;
        r3.put(r6, r5.get(r6));
    L8:
        return r3;
    }

    private void A05(LA r10) {
        if (this.A06 == true) goto L15;
        this.A01 = r10;
        List<LA> r8 = this.A01.A0f();
        if (r8 != null) goto L7;
    L12:
        this.A06 = true;
        this.A07 = A07();
        return;
    L7:
        if (r8.size() <= 0) goto L12;
        int r7 = r8.size();
        ArrayList r6 = new ArrayList(r7);
        int r5 = 0;
    L9:
        if (r5 >= r7) goto L11;
        LR adapter = new LR(this.A0A);
        adapter.A05(r8.get(r5));
        r6.add(new GN(this.A0A, adapter, null, this.A04));
        r5 = r5 + 1;
        goto L9
    L11:
        this.A05 = r6;
        goto L12
    L15:
        throw new IllegalStateException(A02(0, 27, 87));
    }

    private boolean A07() {
        if (this.A01.A0j() == true) goto L7;
        if (TextUtils.isEmpty(this.A01.A0Y()) == true) goto L7;
    L11:
        if (this.A01.A0I() == null) goto L13;
    L14:
        C2254ni r3 = this.A01.A0H();
        if (A0D[2].length() != 10) goto L17;
        A0D[6] = "coz4LHwVNN2LSDndRSBnj9WvwXuRM5HO";
        if (r3 == null) goto L22;
    L23:
        return true;
    L22:
        if (A9N() == AdPlacementType.NATIVE_BANNER) goto L23;
    L18:
        return false;
    L17:
        throw new RuntimeException();
    L13:
        if (this.A01.A0j() == false) goto L18;
    L7:
        if (TextUtils.isEmpty(this.A01.A0V()) == true) goto L18;
        if (this.A01.A0j() == false) goto L18;
        goto L18
    }

    public final int A08() {
        return this.A01.A02();
    }

    public final int A09() {
        return this.A01.A05();
    }

    public final int A0A() {
        int r3 = this.A01.A08();
        if (r3 >= 0) goto L5;
        return 0;
    L5:
        if (r3 > 100) goto L9;
        return r3;
    L9:
        return 0;
    }

    public final int A0B() {
        return this.A00;
    }

    public final int A0C() {
        return this.A01.A0B();
    }

    public final int A0D() {
        return this.A01.A0C();
    }

    public final LA A0E() {
        return this.A01;
    }

    public final InterfaceC1725f2 A0F() {
        return this.A02;
    }

    public final String A0G() {
        return this.A01.A0b();
    }

    public final List<GN> A0H() {
        if (A0R() == true) goto L7;
        return null;
    L7:
        return this.A05;
    }

    public final void A0I() {
        if (this.A09 == true) goto L13;
        String r3 = A0E().A0c();
        if (A0D[2].length() != 10) goto L7;
        A0D[5] = "8ArINtb0xmmgo9NmELWQk3NiIhKYvaDc";
        if (r3 == null) goto L11;
        this.A0A.A0A().AID(r3);
    L11:
        this.A09 = true;
        return;
    L7:
        throw new RuntimeException();
    }

    public final void A0J() {
        if (this.A05 == null) goto L22;
        boolean r3 = this.A05.isEmpty();
        if (A0D[6].charAt(13) != 'D') goto L7;
        A0D[6] = "kj4WnsmCok25qDrlf1kxSYggARLvW33C";
        if (r3 == true) goto L28;
        List<GN> r4 = this.A05;
        if (A0D[2].length() == 10) goto L21;
        Iterator<GN> r5 = r4.iterator();
    L13:
        boolean r6 = r5.hasNext();
        if (A0D[2].length() == 10) goto L18;
        A0D[6] = "0lb5BUzW8n1EJDWyWAqaA7d0lZJNpkzV";
        if (r6 == true) goto L17;
        return;
    L17:
        r5.next().unregisterView();
        goto L13
    L18:
        A0D[5] = "QJQdkpg5cmGOeaue26HVF3aLtsB2qwfM";
        if (r6 == true) goto L17;
        return;
    L21:
        A0D[2] = "wGXHpE1nya";
        r5 = r4.iterator();
        goto L13
    L28:
        return;
    L7:
        throw new RuntimeException();
    }

    public final void A0K(InterfaceC1725f2 r3) {
        this.A02 = r3;
    }

    public final void A0L(C0952Hc r5, InterfaceC1725f2 r6, InterfaceC2226nG r7, C1783fz r8, InterfaceC2253nh r9) {
        this.A02 = r6;
        this.A04 = r9;
        JSONObject r3 = r8.A03();
        C2148lz r4 = r8.A01();
        if (r4 == null) goto L9;
        int r10 = r4.A06();
    L5:
        this.A00 = r10;
        A05(AbstractC1727f4.A00(r5, r3, AbstractC2395q4.A02(r3, A02(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 2, 94))));
        if (AbstractC1707ej.A06(r5, this, r7) == false) goto L10;
        r5.A0F().A5b();
        r6.AG4(this, C2264nt.A00(AdErrorType.NO_FILL));
        return;
    L10:
        if (r6 == null) goto L12;
        r6.AG1(this);
    L12:
        this.A03 = new C1726f3(r5, this.A0B, this, r6);
        this.A03.A02();
        return;
    L9:
        r10 = 200;
        goto L5
    }

    public final void A0N(Map<String, String> extraData) {
        this.A0A.A0A().ABr(this.A01.A7z(), extraData);
    }

    public final void A0O(Map<String, String> r6) {
        if (A0R() == true) goto L6;
        return;
    L6:
        if (this.A08 == false) goto L8;
        return;
    L8:
        if (this.A02 == null) goto L10;
        this.A02.AG2(this);
    L10:
        HashMap r3 = new HashMap();
        if (r6 == null) goto L14;
        r3.putAll(r6);
    L14:
        if (this.A01.A0j() == false) goto L17;
        String r4 = String.valueOf(A0E().A04());
        r3.put(A02(99, 7, 85), r4);
        String r5 = String.valueOf(A0E().A03());
        r3.put(A02(92, 7, 63), r5);
    L17:
        if (TextUtils.isEmpty(A7z()) == true) goto L23;
        if (this.A01.A0j() == true) goto L21;
        this.A0A.A0F().A3h();
        AbstractC1814gU.A02(this.A01.A0a(), AbstractC2403qD.A00(A02(116, 6, 86)));
    L21:
        this.A0A.A0A().AC7(A7z(), r3);
        C2330oz.A00(this.A0A).A0E(AdPlacementType.NATIVE.toString(), A7z());
    L23:
        if (A0T() == false) goto L25;
    L26:
        A06(r6, r3);
    L27:
        this.A08 = true;
        return;
    L25:
        if (A0U() == false) goto L27;
        goto L26
    }

    public final boolean A0P() {
        return true;
    }

    public final boolean A0Q() {
        if (A0R() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A01.A0E() == null) goto L8;
        return true;
    }

    public final boolean A0R() {
        if (this.A06 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A07 == false) goto L8;
        return true;
    }

    public final boolean A0S() {
        return this.A01.A0i();
    }

    public final boolean A0T() {
        if (C2205mv.A1b(this.A0A) == true) goto L5;
    L10:
        return false;
    L5:
        if (A0R() == false) goto L10;
        boolean r3 = this.A01.A0k();
        if (A0D[4].charAt(15) != 'f') goto L9;
        A0D[6] = "hsrOxssvGH6abDOIeI9T6FJFSNjQSl4a";
        if (r3 == false) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }

    public final boolean A0U() {
        if (C2205mv.A1b(this.A0A) == true) goto L5;
    L10:
        return false;
    L5:
        if (A0R() == false) goto L10;
        boolean r3 = this.A01.A0l();
        String[] r4 = A0D;
        String r5 = r4[0];
        String r6 = r4[7];
        if (r5.length() != r6.length()) goto L9;
        A0D[2] = "qputmJyOXU";
        if (r3 == false) goto L10;
        return true;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final String A7z() {
        return this.A01.A7z();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final Collection<String> A8Q() {
        return A0E().A8Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final EnumC1705eh A8w() {
        return A0E().A8w();
    }

    public AdPlacementType A9N() {
        return AdPlacementType.NATIVE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final boolean ALf() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710en
    public final void onDestroy() {
        if (this.A03 == null) goto L6;
        this.A03.A03();
        return;
    }
}
