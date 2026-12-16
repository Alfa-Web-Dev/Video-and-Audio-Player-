package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1309Vr {
    public static byte[] A00;
    public static String[] A01;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 65);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A00 = new byte[]{45, 53, 51, 52, -32, 34, 37, -32, 48, 47, 55, 37, 50, -32, 47, 38, -32, -14, -32, 34, 37, 52, 55, 37, 37, 46, -32, -14, 30, -15, -32, 33, 46, 36, -32, -14, 30, -13, -16, -6, -32};
    }

    static {
        A01 = new String[]{"zBmpvFh5L8hFLKhmuaIFuJbG4blHASwK", "36OcPr1vue", "PyZWi5qqlEvHNZundVaO8tNzy4Zvs7vW", "oQy2wC5BESVA1KPeLLFlD7lrEfkT5mlJ", "c76oENASBGNcoZuqdldaO", "5Ec5aPb6ZN4lztoIgv8H6tVzA6lwMksY", "7ORF3ukj5Iy", "pobdu"};
        A09();
    }

    public static int A00(int mask) {
        if (mask >= 32) goto L7;
        int r3 = 4;
    L6:
        return r3 * (mask + 1);
    L7:
        r3 = 2;
        goto L6
    }

    public static int A01(int expectedSize) {
        return Math.max(4, AbstractC1306Vn.A01(expectedSize + 1, 1.0d));
    }

    public static int A02(int value, int mask) {
        return (~mask) & value;
    }

    public static int A03(int entry, int mask) {
        return entry & mask;
    }

    public static int A04(int prefix, int suffix, int mask) {
        return ((~mask) & prefix) | (suffix & mask);
    }

    public static int A05(Object table, int index) {
        if ((table instanceof byte[]) == false) goto L7;
        return ((byte[]) table)[index] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        if ((table instanceof short[]) == false) goto L11;
        return ((short[]) table)[index] & 65535;
    L11:
        return ((int[]) table)[index];
    }

    public static int A06(@CheckForNull Object key, @CheckForNull Object value, @CheckForNull int mask, Object table, int[] entries, Object[] keys, Object[] values) {
        int hash = AbstractC1306Vn.A02(key);
        int hashPrefix = hash & mask;
        int entryIndex = A05(table, hashPrefix);
        if (entryIndex != 0) goto L5;
        return -1;
    L5:
        int lastEntryIndex = A02(hash, mask);
        int tableIndex = A01[4].length();
        if (tableIndex != 21) goto L8;
        A01[4] = "5R5dORbzDzi4uIBMBVlti";
        int hash2 = -1;
    L10:
        int entryIndex2 = entryIndex - 1;
        int next = entries[entryIndex2];
        int tableIndex2 = A02(next, mask);
        if (tableIndex2 == lastEntryIndex) goto L13;
    L22:
        hash2 = entryIndex2;
        entryIndex = A03(next, mask);
        if (entryIndex != 0) goto L10;
        return -1;
    L13:
        if (A5.A01(key, keys[entryIndex2]) == false) goto L22;
        if (values == null) goto L17;
        if (A5.A01(value, values[entryIndex2]) == false) goto L22;
    L17:
        int next2 = A03(next, mask);
        if (hash2 != (-1)) goto L21;
        A0B(table, hashPrefix, next2);
    L20:
        return entryIndex2;
    L21:
        int tableIndex3 = entries[hash2];
        entries[hash2] = A04(tableIndex3, next2, mask);
        goto L20
    L8:
        throw new RuntimeException();
    }

    public static Object A07(int buckets) {
        if (buckets < 2) goto L23;
        if (buckets > 1073741824) goto L23;
        if (Integer.highestOneBit(buckets) != buckets) goto L23;
        if (buckets > 256) goto L17;
        byte[] r3 = new byte[buckets];
        if (A01[7].length() == 8) goto L15;
        A01[7] = "qgtA4";
        return r3;
    L15:
        throw new RuntimeException();
    L17:
        if (buckets > 65536) goto L21;
        return new short[buckets];
    L21:
        return new int[buckets];
    L23:
        throw new IllegalArgumentException(A08(0, 41, 127) + buckets);
    }

    public static void A0A(Object table) {
        if ((table instanceof byte[]) == false) goto L7;
        Arrays.fill((byte[]) table, (byte) 0);
        return;
    L7:
        if ((table instanceof short[]) == false) goto L9;
        Arrays.fill((short[]) table, 0);
        return;
    L9:
        Arrays.fill((int[]) table, 0);
    }

    public static void A0B(Object table, int index, int entry) {
        if ((table instanceof byte[]) == false) goto L9;
        byte[] r3 = (byte[]) table;
        if (A01[2].charAt(0) == 'm') goto L13;
        A01[4] = "yRBzgKgf39J0pWEvhQ3tH";
        r3[index] = (byte) entry;
        return;
    L13:
        throw new RuntimeException();
    L9:
        if ((table instanceof short[]) == false) goto L11;
        ((short[]) table)[index] = (short) entry;
        return;
    L11:
        ((int[]) table)[index] = entry;
    }
}
