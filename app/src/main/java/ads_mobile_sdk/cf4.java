package ads_mobile_sdk;

import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class cf4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f1975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public se4 f1976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ze4 f1978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1979g;

    public cf4() {
        this.f1979g = 1;
    }

    public static cf4 a(Object r11) {
        cf4 r3 = new cf4();
        int[] r4 = {1910210050, 1342515458, 1453014483, 168034312, 1540440524, -994065406, 318322042, 817572761, 14933990};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1973a = r11;
        return r3;
    }

    public static cf4 b(Object r4) {
        if ((r4 instanceof Long) == false) goto L7;
        return a(((Long) r4).longValue());
    L7:
        if ((r4 instanceof Boolean) == false) goto L15;
        if (true == ((Boolean) r4).booleanValue()) goto L11;
        long r3 = 0;
    L13:
        return a(r3);
    L11:
        r3 = 1;
        goto L13
    L15:
        if ((r4 instanceof Integer) == false) goto L19;
        return a(((Integer) r4).intValue());
    L19:
        if ((r4 instanceof Double) == false) goto L23;
        return a(((Double) r4).doubleValue());
    L23:
        if ((r4 instanceof Float) == false) goto L27;
        return a(((Float) r4).floatValue());
    L27:
        if ((r4 instanceof Short) == false) goto L31;
        return a(((Short) r4).shortValue());
    L31:
        if ((r4 instanceof Byte) == false) goto L35;
        return a(((Byte) r4).byteValue());
    L35:
        if ((r4 instanceof se4) == false) goto L39;
        return a((se4) r4);
    L39:
        if ((r4 instanceof String) == false) goto L43;
        return a(se4.a((String) r4));
    L43:
        if ((r4 instanceof ArrayList) == false) goto L50;
        ArrayList r5 = new ArrayList();
        ArrayList r6 = (ArrayList) r4;
        int r7 = r6.size();
        int r8 = 0;
    L45:
        if (r8 >= r7) goto L48;
        r5.add(b(r6.get(r8)));
        r8 = r8 + 1;
        goto L45
    L48:
        return a(r5);
    L50:
        return a(r4);
    }

    public final long c() {
        int[] r3 = {592456289, 122915509, 1765820355, -1911322572, -1735916853, -161871140, 242474976, 1987235624, 1451042659};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1974b;
    }

    public final se4 d() {
        int[] r3 = {1666231349, 289538433, 621649448, 406985109, 264059446, 1150383420, 56528119, 1698487330, 272312086};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1976d;
    }

    public final List e() {
        int[] r3 = {338346092, 646267936, 2030210865, 109431168, 1768591348, -955070125, 1725019, 1912163036, 671068506};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1977e;
    }

    public final ze4 f() {
        int[] r3 = {1650994571, 1371186200, 1050017602, 1227505788, 205643493, -1022752738, 943190495, 1992865128, 986478257};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1978f;
    }

    public final double g() {
        int[] r3 = {1173002606, 1578625689, 461390155, 1150790288, 63439981, -2064677153, 928682751, 1316505735, 950881304};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1975c;
    }

    public final void h() {
        this.f1979g = 1;
        this.f1974b = 0;
        this.f1973a = null;
        this.f1976d = null;
        this.f1977e = null;
        this.f1978f = null;
    }

    public static cf4 a(long r11) {
        cf4 r3 = new cf4();
        int[] r4 = {1111088131, 1881672140, 1222111319, 807995800, 38123126, 1582432217, 74248348, 1348361729, 788380902};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1974b = r11;
        return r3;
    }

    public final Object b() {
        int[] r3 = {222028828, 1142841812, 166034459, 1142555084, 723801112, -2147253020, 342146590, 829570037, 301373537};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        a(g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12));
        return this.f1973a;
    }

    public static cf4 a(double r11) {
        cf4 r3 = new cf4();
        int[] r4 = {2107654819, 15073922, 1957914701, -2142502266, -1902504939, -100121607, 100669, 1835342733, 837626799};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1975c = r11;
        return r3;
    }

    public static cf4 a(se4 r11) {
        cf4 r3 = new cf4();
        int[] r4 = {1199680559, 1141516257, 463752220, 1150952417, 43369482, 1324640265, 63808202, 1435001171, 1047196295};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1976d = r11;
        return r3;
    }

    public static cf4 a(ArrayList r11) {
        cf4 r3 = new cf4();
        int[] r4 = {1701475883, 1167691917, 1798790684, 617250961, 846663958, -1574307891, 44470216, 118993446, 73673339};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1977e = r11;
        return r3;
    }

    public static cf4 a(ze4 r11) {
        cf4 r3 = new cf4();
        int[] r4 = {2084546560, 73475479, 438076066, 611428117, 2023412224, -1433220034, 397101755, 1073781763, 1003463633};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r12 = r4[6];
        int r13 = r4[7];
        int r14 = r4[8];
        int r15 = g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r12) ^ (r13 % r14);
        r3.h();
        r3.f1979g = r15;
        r3.f1978f = r11;
        return r3;
    }

    public final Object a() {
        int[] r3 = {822890675, 2132286600, 547816447, -551838720, -2136759552, 174243756, 60938982, 2114738097, 2007905771};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        int r13 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12);
        int r14 = this.f1979g;
        int r15 = r13 + r14;
        if (r14 == 0) goto L23;
        switch(r15) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L9;
            case 5: goto L21;
            case 6: goto L8;
            default: goto L6;
        };
    L9:
        ArrayList r16 = new ArrayList();
        Iterator r17 = e().iterator();
    L11:
        if (r17.hasNext() == false) goto L13;
        r16.add(((cf4) r17.next()).a());
        goto L11
    L13:
        return r16;
    L6:
        throw new AssertionError(pe4.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
    L8:
        return Double.valueOf(g());
    L15:
        return d().a();
    L17:
        return Long.valueOf(c());
    L19:
        return b();
    L21:
        throw new zd4();
    L23:
        throw null;
    }

    public final Object a(Class r19) {
        int r3 = g50.a(((~1662981776) & 615201857) | 1248378949, (1662981776 & 1690516488) | 1481163502, -858321634, 105575579) ^ (882160379 % 11614769);
        int r4 = this.f1979g;
        int r5 = r4 - 1;
        if (r4 == 0) goto L178;
        Class r6 = Double.TYPE;
        Class r7 = Short.TYPE;
        Class r8 = Byte.TYPE;
        Class r10 = Long.TYPE;
        Class r12 = Integer.TYPE;
        Class r14 = Float.TYPE;
        switch(r5) {
            case 0: goto L176;
            case 1: goto L174;
            case 2: goto L107;
            case 3: goto L90;
            case 4: goto L59;
            case 5: goto L57;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        double r9 = g();
        if (r19.equals(Float.class) == true) goto L55;
        if (r19.equals(r14) == true) goto L55;
        if (r19.equals(Integer.class) == true) goto L53;
        if (r19.equals(r12) == true) goto L53;
        if (r19.equals(Long.class) == true) goto L51;
        if (r19.equals(r10) == true) goto L51;
        if (r19.equals(Byte.class) == true) goto L49;
        if (r19.equals(r8) == true) goto L49;
        if (r19.equals(Short.class) == true) goto L47;
        if (r19.equals(r7) == true) goto L47;
        if (r19.equals(Double.class) == true) goto L45;
        if (r19.equals(r6) == true) goto L45;
        if (r19.equals(Object.class) == false) goto L43;
        return Double.valueOf(r9);
    L43:
        throw new zd4();
    L45:
        return Double.valueOf(r9);
    L47:
        return Short.valueOf((short) ((((int) r9) << r3) >> r3));
    L49:
        return Byte.valueOf((byte) ((((int) r9) << 24) >> 24));
    L51:
        return Long.valueOf((long) r9);
    L53:
        return Integer.valueOf((int) r9);
    L55:
        return Float.valueOf((float) r9);
    L90:
        se4 r11 = d();
        if (r19.equals(se4.class) == false) goto L94;
        return r11;
    L94:
        if (r19.equals(Object.class) == false) goto L98;
        r11.getClass();
        Charset r13 = StandardCharsets.UTF_8;
        byte[] r15 = r11.f14438a;
        return new String(r15, 0, r15.length, r13);
    L98:
        if (r19.equals(String.class) == false) goto L102;
        r11.getClass();
        Charset r16 = StandardCharsets.UTF_8;
        byte[] r17 = r11.f14438a;
        return new String(r17, 0, r17.length, r16);
    L102:
        if (r19.equals(byte[].class) == false) goto L106;
        return r11.a();
    L106:
        throw new zd4();
    L107:
        long r18 = c();
        if (r19.equals(Byte.class) == true) goto L172;
        if (r19.equals(r8) == true) goto L172;
        if (r19.equals(Short.class) == true) goto L170;
        if (r19.equals(r7) == true) goto L170;
        if (r19.equals(Integer.class) == true) goto L168;
        if (r19.equals(r12) == true) goto L168;
        if (r19.equals(Long.class) == true) goto L166;
        if (r19.equals(r10) == true) goto L166;
        if (r19.equals(Float.class) == true) goto L164;
        if (r19.equals(r14) == true) goto L164;
        if (r19.equals(Double.class) == true) goto L162;
        if (r19.equals(r6) == true) goto L162;
        if (r19.equals(Boolean.class) == true) goto L156;
        if (r19.equals(Boolean.TYPE) == true) goto L156;
        if (r19.equals(Character.class) == true) goto L154;
        if (r19.equals(Character.TYPE) == true) goto L154;
        if (r19.equals(Object.class) == false) goto L152;
        return Long.valueOf(r18);
    L152:
        throw new zd4();
    L154:
        return Byte.valueOf((byte) ((((int) r18) << 24) >> 24));
    L156:
        if (r18 == 0) goto L158;
        boolean r20 = true;
    L160:
        return Boolean.valueOf(r20);
    L158:
        r20 = false;
    L162:
        return Double.valueOf(r18);
    L164:
        return Float.valueOf(r18);
    L166:
        return Long.valueOf(r18);
    L168:
        return Integer.valueOf(Math.toIntExact(r18));
    L170:
        return Short.valueOf((short) ((((int) r18) << r3) >> r3));
    L172:
        return Byte.valueOf((byte) ((((int) r18) << 24) >> 24));
    L7:
        throw new AssertionError(pe4.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
    L57:
        return f();
    L59:
        if (r19.equals(ArrayList.class) == true) goto L89;
        if (r19.equals(Object.class) == true) goto L89;
        if (r19.equals(AbstractList.class) == true) goto L89;
        if (r19.equals(AbstractCollection.class) == true) goto L89;
        if (r19.equals(Serializable.class) == true) goto L89;
        if (r19.equals(Cloneable.class) == true) goto L89;
        if (r19.equals(Iterable.class) == true) goto L89;
        if (r19.equals(Collection.class) == true) goto L89;
        if (r19.equals(List.class) == true) goto L89;
        if (r19.equals(RandomAccess.class) == true) goto L89;
        if (r19.isArray() == false) goto L87;
        List r21 = e();
        Class<?> r22 = r19.getComponentType();
        Object r23 = Array.newInstance(r22, r21.size());
        int r24 = 0;
    L83:
        if (r24 >= r21.size()) goto L85;
        Array.set(r23, r24, ((cf4) r21.get(r24)).a(r22));
        r24 = r24 + 1;
        goto L83
    L85:
        return r23;
    L87:
        throw new zd4();
    L89:
        return a();
    L174:
        return b();
    L176:
        throw new zd4();
    L178:
        throw null;
    }

    public static cf4 a(cf4 r10) {
        int[] r3 = {2059344234, 2085109986, 571659930, -599261088, -2120809466, 222929667, 51245830, 1312994984, 1140384172};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r11 = r3[6];
        int r12 = r3[7];
        int r13 = r3[8];
        int r14 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r11) ^ (r12 % r13);
        int r15 = r10.f1979g;     // Catch: zd4 -> L29
        int r16 = r14 + r15;
        if (r15 == 0) goto L28;
        switch(r16) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L10;
            default: goto L8;
        };
    L13:
        ArrayList r17 = new ArrayList();     // Catch: zd4 -> L29
        Iterator r18 = r10.e().iterator();     // Catch: zd4 -> L29
    L15:
        if (r18.hasNext() == false) goto L18;
        r17.add(a((cf4) r18.next()));     // Catch: zd4 -> L29
        goto L15
    L18:
        return a(r17);
    L8:
        throw new AssertionError(pe4.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
    L10:
        return a(r10.g());
    L12:
        return a(r10.f());
    L20:
        return a(r10.d());
    L22:
        return a(r10.c());
    L24:
        return a(r10.b());
    L26:
        return new cf4();
    L28:
        throw null;     // Catch: zd4 -> L29
    L29:
        e = move-exception;
        throw new AssertionError(pe4.a("CEiv6BFfPnitUE+D"), e);
    }

    public final void a(ByteArrayOutputStream r7) {
        int r3 = g50.a(((~2106914653) & 1706357009) | 428217494, (2106914653 & (-197596895)) | (-1706094984), 885209951, 102375994) ^ (2013725218 % 1633938701);
        int r4 = this.f1979g;
        int r5 = r3 + r4;
        if (r4 == 0) goto L25;
        int r6 = 0;
        switch(r5) {
            case 0: goto L23;
            case 1: goto L23;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L12;
            case 5: goto L23;
            case 6: goto L7;
            default: goto L6;
        };
    L6:
        return;
    L7:
        long r8 = Double.doubleToRawLongBits(g());
        ByteBuffer r9 = ByteBuffer.allocate(8);
        r9.order(ByteOrder.LITTLE_ENDIAN);
        r9.putLong(r8);
        byte[] r10 = r9.array();
        int r11 = r10.length;
    L8:
        if (r6 >= r11) goto L10;
        r7.write(r10[r6]);
        r6 = r6 + 1;
        goto L8
    L10:
        int r12 = r9.array().length;
        return;
    L12:
        List r13 = e();
        ByteArrayOutputStream r14 = new ByteArrayOutputStream();
        Iterator r15 = r13.iterator();
    L14:
        if (r15.hasNext() == false) goto L16;
        ((cf4) r15.next()).a(r14);
        goto L14
    L16:
        ne4.b(r14.size(), new bf4(r7, 3), false);
        r14.writeTo(r7);
        return;
    L18:
        se4 r16 = d();
        ne4.b(r16.f14438a.length, new bf4(r7, 0), false);
        r7.write(r16.f14438a);
        return;
    L20:
        ne4.b(c(), new bf4(r7, 1), true);
        return;
    L23:
        throw new zd4();
    L25:
        throw null;
    }

    public final void a(int r3) {
        if (r3 != this.f1979g) goto L6;
        return;
    L6:
        throw new zd4();
    }
}
