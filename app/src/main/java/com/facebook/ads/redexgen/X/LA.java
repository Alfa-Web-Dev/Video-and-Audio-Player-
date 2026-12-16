package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LA implements InterfaceC1706ei {
    public static byte[] A0o;
    public static String[] A0p;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final long A0B;
    public final Uri A0C;
    public final EnumC1705eh A0D;
    public final AbstractC1043Ks A0E;
    public final C2254ni A0F;
    public final C2254ni A0G;
    public final C2254ni A0H;
    public final C2255nj A0I;
    public final EnumC2258nm A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final String A0a;
    public final String A0b;
    public final String A0c;
    public final String A0d;
    public final String A0e;
    public final String A0f;
    public final Collection<String> A0g;
    public final List<LA> A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final boolean A0n;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 59 out of bounds for length 55
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public LA(String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, String r19, C2254ni r20, AbstractC1043Ks r21, C2254ni r22, C2254ni r23, C2255nj r24, String r25, String r26, long r27, EnumC2258nm r29, boolean r30, int r31, int r32, List<LA> r33, String r34, String r35, int r36, String r37, Uri r38, String r39, boolean r40, boolean r41, int r42, int r43, int r44, int r45, EnumC1705eh r46, Collection<String> r47, int r48, boolean r49, int r50, boolean r51, int r52, boolean r53, int r54) {
        this.A0M = r5;
        this.A0K = r6;
        this.A0Y = r7;
        this.A0Z = r8;
        this.A0W = r9;
        this.A0V = r10;
        this.A0O = r11;
        this.A0T = r12;
        this.A0P = r13;
        this.A0U = r14;
        this.A0X = r15;
        this.A0S = r16;
        this.A0R = r17;
        this.A0Q = r18;
        this.A0L = r19;
        this.A0F = r20;
        this.A0E = r21;
        this.A0G = r22;
        this.A0H = r23;
        this.A0I = r24;
        this.A0f = r25;
        this.A0e = r26;
        this.A0B = r27;
        this.A0J = r29;
        this.A0j = r30;
        this.A0h = r33;
        this.A0a = r34;
        this.A0c = r35;
        this.A0N = A00(0, 9, 103);
        this.A02 = r31;
        this.A01 = r32;
        this.A00 = r36;
        this.A0b = r37;
        this.A0C = r38;
        this.A0d = r39;
        this.A0m = r40;
        this.A0n = r41;
        this.A06 = r42;
        this.A07 = r43;
        this.A09 = r44;
        this.A0A = r45;
        this.A0D = r46;
        this.A0g = r47;
        this.A03 = r48;
        this.A0i = r49;
        this.A08 = r50;
        this.A0k = r51;
        this.A04 = r52;
        this.A0l = r53;
        this.A05 = r54;
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0o, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0p;
        String r10 = r9[3];
        String r11 = r9[5];
        if (r10.charAt(24) != r11.charAt(24)) goto L6;
        A0p[1] = "BzWfTynEe4h";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_BAD_SSL_CLIENT_AUTH_CERT);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A0o = new byte[]{29, 64, 31, 68, 75, 69, 63, 65, 79};
    }

    static {
        A0p = new String[]{"pffUOHFsbkYgBuiJu7ARpuvPQkGrNkhZ", "BvccWwTCpG", "0meA5FJVxX5DgE5", "YePtA2RMVHx7NgHbnrYgVwrzWSYEbQ1I", "Qf6n1YvjZeW9gtXSw37rMADjtsvw8iaw", "w1EV2p9YRD2VJ3m0eDY9mCLTW1AndQPj", "0h3FbVKspnC9Z104DCdxRPxcboLPUKem", "Fty6e8XTkdUF2BLp98LdpCa12aPx9Eax"};
        A01();
    }

    public LA() {
        this.A0M = null;
        this.A0K = null;
        this.A0Y = null;
        this.A0Z = null;
        this.A0W = null;
        this.A0V = null;
        this.A0O = null;
        this.A0T = null;
        this.A0P = null;
        this.A0U = null;
        this.A0X = null;
        this.A0S = null;
        this.A0R = null;
        this.A0Q = null;
        this.A0L = null;
        this.A0N = null;
        this.A0E = null;
        this.A0G = null;
        this.A0H = null;
        this.A0I = null;
        this.A0e = null;
        this.A0f = null;
        this.A0F = null;
        this.A0B = -1;
        this.A0J = EnumC2258nm.A03;
        this.A0j = false;
        this.A02 = -1;
        this.A01 = 0;
        this.A0i = false;
        String r3 = A00(0, 0, 102);
        this.A0a = r3;
        this.A0c = r3;
        this.A00 = 0;
        this.A0b = null;
        this.A0C = null;
        this.A0d = null;
        this.A0m = false;
        this.A0n = false;
        this.A06 = 0;
        this.A07 = 0;
        this.A09 = 0;
        this.A0A = 0;
        this.A0D = null;
        this.A0g = null;
        this.A03 = 0;
        this.A0h = null;
        this.A08 = 0;
        this.A0k = false;
        this.A04 = 10;
        this.A0l = false;
        this.A05 = 1;
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04() {
        return this.A02;
    }

    public final int A05() {
        return this.A03;
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        return this.A05;
    }

    public final int A08() {
        return this.A06;
    }

    public final int A09() {
        return this.A07;
    }

    public final int A0A() {
        return this.A08;
    }

    public final int A0B() {
        return this.A09;
    }

    public final int A0C() {
        return this.A0A;
    }

    public final long A0D() {
        return this.A0B;
    }

    public final Uri A0E() {
        return this.A0C;
    }

    public final AbstractC1043Ks A0F() {
        return this.A0E;
    }

    public final C2254ni A0G() {
        return this.A0F;
    }

    public final C2254ni A0H() {
        return this.A0H;
    }

    public final C2254ni A0I() {
        return this.A0G;
    }

    public final C2255nj A0J() {
        return this.A0I;
    }

    public final EnumC2258nm A0K() {
        return this.A0J;
    }

    public final String A0L() {
        return this.A0K;
    }

    public final String A0M() {
        return this.A0M;
    }

    public final String A0N() {
        return this.A0N;
    }

    public final String A0O() {
        return this.A0O;
    }

    public final String A0P() {
        return this.A0P;
    }

    public final String A0Q() {
        return this.A0Q;
    }

    public final String A0R() {
        return this.A0R;
    }

    public final String A0S() {
        return this.A0S;
    }

    public final String A0T() {
        return this.A0T;
    }

    public final String A0U() {
        return this.A0U;
    }

    public final String A0V() {
        return this.A0W;
    }

    public final String A0W() {
        return this.A0X;
    }

    public final String A0X() {
        return this.A0Y;
    }

    public final String A0Y() {
        return this.A0Z;
    }

    public final String A0Z() {
        return this.A0L;
    }

    public final String A0a() {
        return this.A0b;
    }

    public final String A0b() {
        return this.A0c;
    }

    public final String A0c() {
        return this.A0d;
    }

    public final String A0d() {
        return this.A0e;
    }

    public final String A0e() {
        return this.A0f;
    }

    public final List<LA> A0f() {
        return this.A0h;
    }

    public final boolean A0g() {
        return this.A0l;
    }

    public final boolean A0h() {
        return this.A0k;
    }

    public final boolean A0i() {
        return this.A0i;
    }

    public final boolean A0j() {
        return this.A0j;
    }

    public final boolean A0k() {
        return this.A0m;
    }

    public final boolean A0l() {
        return this.A0n;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final String A7z() {
        return this.A0a;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final Collection<String> A8Q() {
        return this.A0g;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final EnumC1705eh A8w() {
        return this.A0D;
    }
}
