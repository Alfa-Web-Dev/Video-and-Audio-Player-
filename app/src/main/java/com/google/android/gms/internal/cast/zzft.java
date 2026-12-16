package com.google.android.gms.internal.cast;

import com.inmobi.media.core.config.models.AdConfig;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzft extends zzfk {
    static final zzfk zza = null;
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    static {
        zza = new zzft(null, new Object[0], 0);
    }

    private zzft(@CheckForNull Object r3, Object[] r4, int r5) {
        this.zzc = r3;
        this.zzb = r4;
        this.zzd = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object[]] */
    static zzft zzh(int r19, Object[] r20, zzfj r21) {
        int r3 = r19;
        Object[] r4 = r20;
        if (r3 == 0) goto L5;
        zzfi r5 = null;
        ?? r6 = 0;
        zzfi r7 = null;
        zzfi r8 = null;
        boolean r9 = false;
        int r10 = 1;
        if (r3 != 1) goto L10;
        Object r11 = r4[0];
        r11.getClass();
        Object r12 = r4[1];
        r12.getClass();
        zzey.zza(r11, r12);
        return new zzft(null, r4, 1);
    L10:
        zzeu.zzb(r3, r4.length >> 1, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        int r13 = zzfl.zzh(r3);
        if (r3 != 1) goto L14;
        Object r14 = r4[0];
        r14.getClass();
        Object r15 = r4[1];
        r15.getClass();
        zzey.zza(r14, r15);
        boolean r16 = false;
    L13:
        int r17 = 1;
        ?? r18 = r6;
        ?? r110 = r16;
    L72:
        boolean r22 = r18 instanceof Object[];
        ?? r23 = r18;
        if (r22 == false) goto L76;
        Object[] r24 = (Object[]) r18;
        r21.zzc = (zzfi) r24[2];
        Object r25 = r24[r110];
        int r26 = ((Integer) r24[r17]).intValue();
        r4 = Arrays.copyOf(r4, r26 + r26);
        r23 = r25;
        r3 = r26;
    L76:
        return new zzft(r23, r4, r3);
    L14:
        int r27 = r13 - 1;
        if (r13 > 128) goto L35;
        byte[] r28 = new byte[r13];
        Arrays.fill(r28, (byte) -1);
        int r29 = 0;
        int r111 = 0;
    L17:
        if (r29 >= r3) goto L30;
        int r112 = r111 + r111;
        int r113 = r29 + r29;
        Object r114 = r4[r113];
        r114.getClass();
        Object r115 = r4[r113 ^ 1];
        r115.getClass();
        zzey.zza(r114, r115);
        int r116 = zzfa.zza(r114.hashCode());
    L19:
        int r117 = r116 & r27;
        boolean r118 = r9;
        int r119 = r28[r117] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r119 == 255) goto L21;
        if (r114.equals(r4[r119 == true ? 1 : 0]) == true) goto L27;
        r116 = r117 + 1;
        r9 = r118;
        goto L19
    L27:
        int r30 = ~r119;
        Object r120 = r4[r30 == true ? 1 : 0];
        r120.getClass();
        zzfi r31 = new zzfi(r114, r115, r120);
        r4[r30 == true ? 1 : 0] = r115;
        r7 = r31;
    L28:
        r29 = r29 + 1;
        r9 = r118;
        goto L17
    L21:
        r28[r117] = (byte) r112;
        if (r111 >= r29) goto L24;
        r4[r112] = r114;
        r4[r112 ^ 1] = r115;
    L24:
        r111 = r111 + 1;
        goto L28
    L30:
        boolean r121 = r9;
        Object r32 = r28;
        boolean r122 = r121;
        if (r111 != r3) goto L33;
    L32:
        r17 = 1;
        r18 = r32;
        r110 = r122;
        goto L72
    L33:
        short[] r33 = new Object[3];
        r33[r121 ? 1 : 0] = r28;
        r33[1] = Integer.valueOf(r111);
        r33[2] = r7;
    L34:
        r6 = r33;
        r16 = r121;
        goto L13
    L35:
        r121 = false;
        if (r13 > 32768) goto L54;
        r33 = new short[r13];
        Arrays.fill(r33, -1);
        int r34 = 0;
        int r35 = 0;
    L38:
        if (r34 >= r3) goto L51;
        int r123 = r35 + r35;
        int r124 = r34 + r34;
        Object r125 = r4[r124];
        r125.getClass();
        Object r126 = r4[r124 ^ 1];
        r126.getClass();
        zzey.zza(r125, r126);
        int r127 = zzfa.zza(r125.hashCode());
    L40:
        int r128 = r127 & r27;
        char r129 = (char) r33[r128];
        if (r129 == 65535) goto L42;
        if (r125.equals(r4[r129]) == true) goto L48;
        r127 = r128 + 1;
        goto L40
    L48:
        int r36 = r129 ^ 1;
        Object r130 = r4[r36 == true ? 1 : 0];
        r130.getClass();
        zzfi r131 = new zzfi(r125, r126, r130);
        r4[r36 == true ? 1 : 0] = r126;
        r8 = r131;
    L49:
        r34 = r34 + 1;
        goto L38
    L42:
        r33[r128] = (short) r123;
        if (r35 >= r34) goto L45;
        r4[r123] = r125;
        r4[r123 ^ 1] = r126;
    L45:
        r35 = r35 + 1;
        goto L49
    L51:
        if (r35 == r3) goto L34;
        r32 = new Object[]{r33, Integer.valueOf(r35), r8};
        r122 = r121;
        goto L32
    L54:
        int[] r37 = new int[r13];
        Arrays.fill(r37, -1);
        int r38 = 0;
        int r39 = 0;
    L55:
        if (r38 >= r3) goto L68;
        int r132 = r39 + r39;
        int r133 = r38 + r38;
        Object r134 = r4[r133];
        r134.getClass();
        Object r135 = r4[r133 ^ r10];
        r135.getClass();
        zzey.zza(r134, r135);
        int r136 = zzfa.zza(r134.hashCode());
    L57:
        int r137 = r136 & r27;
        int r138 = r37[r137];
        if (r138 == (-1)) goto L59;
        int r139 = r10;
        if (r134.equals(r4[r138]) == true) goto L65;
        r136 = r137 + 1;
        r10 = r139;
        goto L57
    L65:
        int r40 = r138 ^ 1;
        Object r140 = r4[r40];
        r140.getClass();
        zzfi r41 = new zzfi(r134, r135, r140);
        r4[r40] = r135;
        r5 = r41;
    L66:
        r38 = r38 + 1;
        r10 = r139;
        goto L55
    L59:
        r37[r137] = r132;
        if (r39 >= r38) goto L62;
        r4[r132] = r134;
        r4[r132 ^ 1] = r135;
    L62:
        r39 = r39 + 1;
        r139 = r10;
        goto L66
    L68:
        r17 = r10;
        if (r39 != r3) goto L71;
        r18 = r37;
        r110 = r121;
        goto L72
    L71:
        Object[] r42 = new Object[3];
        r42[0] = r37;
        r42[r17] = Integer.valueOf(r39);
        r42[2] = r5;
        r18 = r42;
        r110 = r121;
        goto L72
    L5:
        return (zzft) zza;
    }

    @Override // com.google.android.gms.internal.cast.zzfk, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object r10) {
        Object r3 = this.zzc;
        Object[] r4 = this.zzb;
        int r5 = this.zzd;
        if (r10 != null) goto L6;
    L4:
        Object r11 = null;
    L39:
        if (r11 != null) goto L41;
        return null;
    L41:
        return r11;
    L6:
        if (r5 != 1) goto L10;
        Object r6 = r4[0];
        r6.getClass();
        if (r6.equals(r10) == false) goto L4;
        r11 = r4[1];
        r11.getClass();
        goto L39
    L10:
        if (r3 == null) goto L4;
        if ((r3 instanceof byte[]) == false) goto L23;
        byte[] r7 = (byte[]) r3;
        int r8 = r7.length - 1;
        int r9 = zzfa.zza(r10.hashCode());
    L15:
        int r12 = r9 & r8;
        int r13 = r7[r12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r13 == 255) goto L4;
        if (r10.equals(r4[r13]) == true) goto L20;
        r9 = r12 + 1;
        goto L15
    L20:
        r11 = r4[r13 ^ 1];
        goto L39
    L23:
        if ((r3 instanceof short[]) == false) goto L32;
        short[] r14 = (short[]) r3;
        int r15 = r14.length - 1;
        int r16 = zzfa.zza(r10.hashCode());
    L25:
        int r17 = r16 & r15;
        char r18 = (char) r14[r17];
        if (r18 == 65535) goto L4;
        if (r10.equals(r4[r18]) == true) goto L30;
        r16 = r17 + 1;
        goto L25
    L30:
        r11 = r4[r18 ^ 1];
        goto L39
    L32:
        int[] r19 = (int[]) r3;
        int r20 = r19.length - 1;
        int r21 = zzfa.zza(r10.hashCode());
    L33:
        int r22 = r21 & r20;
        int r23 = r19[r22];
        if (r23 == (-1)) goto L4;
        if (r10.equals(r4[r23]) == true) goto L38;
        r21 = r22 + 1;
        goto L33
    L38:
        r11 = r4[r23 ^ 1];
        goto L39
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.cast.zzfk
    final zzfd zza() {
        return new zzfs(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.cast.zzfk
    final zzfl zze() {
        return new zzfq(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.cast.zzfk
    final zzfl zzf() {
        return new zzfr(this, new zzfs(this.zzb, 0, this.zzd));
    }
}
