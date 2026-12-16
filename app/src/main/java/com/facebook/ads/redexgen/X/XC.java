package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
@MetaExoPlayerCustomization
public final class XC {
    public static byte[] A00;
    public static final XC A01 = null;

    static {
        A06();
        A01 = new XC();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 69);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A00 = new byte[]{101, 108, 101, 109, 101, 110, 116, 115};
    }

    public XC() {
    }

    @JvmStatic
    public static final <T> List<T> A01() {
        return AbstractC05700v.A09();
    }

    @JvmStatic
    public static final <T> List<T> A02(T... r3) {
        C1g.A09(r3, A00(0, 8, 69));
        Object[] r4 = Arrays.copyOf(r3, r3.length);
        return new ArrayList(AbstractC05700v.A0A(Arrays.copyOf(r4, r4.length)));
    }

    @JvmStatic
    public static final <T> List<T> A03(T... r3) {
        C1g.A09(r3, A00(0, 8, 69));
        return new ArrayList(AbstractC05700v.A0A(Arrays.copyOf(r3, r3.length)));
    }

    @JvmStatic
    public static final <K, V> Map<K, V> A04(Map<K, ? extends V> r3) {
        if (r3 == null) goto L6;
        Map it = new HashMap(r3);
        return it;
    L6:
        return new HashMap();
    }

    @JvmStatic
    public static final <T> Set<T> A05(T... r3) {
        C1g.A09(r3, A00(0, 8, 69));
        return new HashSet(AbstractC05700v.A0A(Arrays.copyOf(r3, r3.length)));
    }
}
