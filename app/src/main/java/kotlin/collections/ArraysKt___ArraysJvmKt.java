package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001aS\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0012\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0015\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\t\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u0018\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\t\u001a\u00020\u00172\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001b\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\t\u001a\u00020\u001a2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b!\u0010\"\u001a9\u0010%\u001a\u00020$\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010#\u001a\u00028\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a-\u0010'\u001a\u00020$*\u00020\u00052\u0006\u0010#\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(\u001a-\u0010*\u001a\u00020$*\u00020\u00142\u0006\u0010#\u001a\u00020)2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+\u001a-\u0010.\u001a\u00020$*\u00020,2\u0006\u0010#\u001a\u00020-2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/\u001a\u001c\u00101\u001a\u00020\u000f*\u00020\u000f2\u0006\u00100\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b1\u00102\u001a\u001f\u00103\u001a\u00020$\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b3\u00104\u001a%\u00105\u001a\u00020$*\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b5\u00106\u001a%\u00107\u001a\u00020$*\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b7\u00108\u001a%\u00109\u001a\u00020$*\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b9\u0010:\u001a;\u0010>\u001a\u00020$\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010=\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000;j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`<¢\u0006\u0004\b>\u0010?\u001a\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u0001*\u00020\u000f¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0001*\u00020C¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0005¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020)0\u0001*\u00020\u0014¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u0001*\u00020\u0017¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u0001*\u00020N¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u0001*\u00020\u001a¢\u0006\u0004\bS\u0010T¨\u0006U"}, d2 = {"T", "", "", CmcdData.STREAMING_FORMAT_HLS, "([Ljava/lang/Object;)Ljava/util/List;", "", "", "g", "([I)Ljava/util/List;", "destination", "destinationOffset", "startIndex", "endIndex", "n", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([B[BIII)[B", CmcdData.STREAM_TYPE_LIVE, "([I[IIII)[I", "", CmcdData.OBJECT_TYPE_MANIFEST, "([J[JIII)[J", "", CampaignEx.JSON_KEY_AD_K, "([F[FIII)[F", "", "j", "([C[CIII)[C", "fromIndex", "toIndex", "u", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "t", "([BII)[B", "element", "", "x", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "v", "([IIII)V", "", "w", "([JJII)V", "", "", "y", "([ZZII)V", "elements", "D", "([B[B)[B", "H", "([Ljava/lang/Object;)V", "F", "([III)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "([JII)V", ExifInterface.LONGITUDE_EAST, "([FII)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "I", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "", "J", "([B)[Ljava/lang/Byte;", "", "", "P", "([S)[Ljava/lang/Short;", "N", "([I)[Ljava/lang/Integer;", "O", "([J)[Ljava/lang/Long;", "", "M", "([F)[Ljava/lang/Float;", "", "", "L", "([D)[Ljava/lang/Double;", "", "K", "([C)[Ljava/lang/Character;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
class ArraysKt___ArraysJvmKt extends ArraysKt__ArraysKt {
    public static /* synthetic */ void A(long[] r3, long r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L8;
        r6 = r3.length;
    L8:
        w(r3, r4, r5, r6);
    }

    public static /* synthetic */ void B(Object[] r3, Object r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L8;
        r6 = r3.length;
    L8:
        x(r3, r4, r5, r6);
    }

    public static /* synthetic */ void C(boolean[] r3, boolean r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L8;
        r6 = r3.length;
    L8:
        y(r3, r4, r5, r6);
    }

    public static byte[] D(byte[] r3, byte[] r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        int r5 = r3.length;
        int r6 = r4.length;
        byte[] r7 = Arrays.copyOf(r3, r5 + r6);
        System.arraycopy(r4, 0, r7, r5, r6);
        Intrinsics.e(r7);
        return r7;
    }

    public static void E(float[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Arrays.sort(r3, r4, r5);
    }

    public static void F(int[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Arrays.sort(r3, r4, r5);
    }

    public static void G(long[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Arrays.sort(r3, r4, r5);
    }

    public static void H(Object[] r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.length <= 1) goto L6;
        Arrays.sort(r3);
        return;
    }

    public static final void I(Object[] r3, Comparator r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "comparator");
        if (r3.length <= 1) goto L6;
        Arrays.sort(r3, r4);
        return;
    }

    public static final Byte[] J(byte[] r4) {
        Intrinsics.h(r4, "<this>");
        Byte[] r3 = new Byte[r4.length];
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = Byte.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static Character[] K(char[] r4) {
        Intrinsics.h(r4, "<this>");
        Character[] r3 = new Character[r4.length];
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = Character.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static final Double[] L(double[] r5) {
        Intrinsics.h(r5, "<this>");
        Double[] r3 = new Double[r5.length];
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6] = Double.valueOf(r5[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static final Float[] M(float[] r4) {
        Intrinsics.h(r4, "<this>");
        Float[] r3 = new Float[r4.length];
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = Float.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static Integer[] N(int[] r4) {
        Intrinsics.h(r4, "<this>");
        Integer[] r3 = new Integer[r4.length];
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = Integer.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static final Long[] O(long[] r5) {
        Intrinsics.h(r5, "<this>");
        Long[] r3 = new Long[r5.length];
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6] = Long.valueOf(r5[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static final Short[] P(short[] r4) {
        Intrinsics.h(r4, "<this>");
        Short[] r3 = new Short[r4.length];
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3[r6] = Short.valueOf(r4[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static List g(int[] r3) {
        Intrinsics.h(r3, "<this>");
        return new ArraysKt___ArraysJvmKt$asList$3(r3);
    }

    public static List h(Object[] r3) {
        Intrinsics.h(r3, "<this>");
        List r4 = ArraysUtilJVM.a(r3);
        Intrinsics.g(r4, "asList(...)");
        return r4;
    }

    public static byte[] i(byte[] r3, byte[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static char[] j(char[] r3, char[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static float[] k(float[] r3, float[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static int[] l(int[] r3, int[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static long[] m(long[] r3, long[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static Object[] n(Object[] r3, Object[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        System.arraycopy(r3, r6, r4, r5, r7 - r6);
        return r4;
    }

    public static /* synthetic */ byte[] o(byte[] r3, byte[] r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = r3.length;
    L12:
        return i(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ float[] p(float[] r3, float[] r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = r3.length;
    L12:
        return k(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ int[] q(int[] r3, int[] r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = r3.length;
    L12:
        return l(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ long[] r(long[] r3, long[] r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = r3.length;
    L12:
        return m(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Object[] s(Object[] r3, Object[] r4, int r5, int r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = r3.length;
    L12:
        return n(r3, r4, r5, r6, r7);
    }

    public static byte[] t(byte[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        ArraysKt__ArraysJVMKt.c(r5, r3.length);
        byte[] r6 = Arrays.copyOfRange(r3, r4, r5);
        Intrinsics.g(r6, "copyOfRange(...)");
        return r6;
    }

    public static Object[] u(Object[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        ArraysKt__ArraysJVMKt.c(r5, r3.length);
        Object[] r6 = Arrays.copyOfRange(r3, r4, r5);
        Intrinsics.g(r6, "copyOfRange(...)");
        return r6;
    }

    public static final void v(int[] r3, int r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Arrays.fill(r3, r5, r6, r4);
    }

    public static final void w(long[] r3, long r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Arrays.fill(r3, r5, r6, r4);
    }

    public static void x(Object[] r3, Object r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Arrays.fill(r3, r5, r6, r4);
    }

    public static final void y(boolean[] r3, boolean r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Arrays.fill(r3, r5, r6, r4);
    }

    public static /* synthetic */ void z(int[] r3, int r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L8;
        r6 = r3.length;
    L8:
        v(r3, r4, r5, r6);
    }
}
