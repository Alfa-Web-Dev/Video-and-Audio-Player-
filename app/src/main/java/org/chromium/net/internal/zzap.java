package org.chromium.net.internal;

import android.util.StatsEvent;
import android.util.StatsLog;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public final class zzap {
    public static void a(int r3, int r4, int r5, int r6, int r7, int r8) {
        StatsEvent.Builder r9 = StatsEvent.newBuilder();
        r9.setAtomId(215001);
        r9.writeInt(r4);
        r9.addBooleanAnnotation((byte) 1, true);
        r9.writeInt(r5);
        r9.writeInt(r6);
        r9.writeInt(r7);
        r9.writeInt(r8);
        r9.usePooledBuffer();
        StatsLog.write(r9.build());
    }

    public static void b(int r3, int r4, int r5, long r6, boolean r7, boolean r8) {
        StatsEvent.Builder r9 = StatsEvent.newBuilder();
        r9.setAtomId(215000);
        r9.writeInt(r4);
        r9.addBooleanAnnotation((byte) 1, true);
        r9.writeInt(r5);
        r9.writeLong(r6);
        r9.writeBoolean(r7);
        r9.writeBoolean(r8);
        r9.usePooledBuffer();
        StatsLog.write(r9.build());
    }

    public static void c(int r3, long r4, int r5, int r6, int r7, int r8, long[] r9, long[] r10, String r11, int r12, int r13) {
        StatsEvent.Builder r14 = StatsEvent.newBuilder();
        r14.setAtomId(764);
        r14.writeLong(r4);
        r14.writeInt(r5);
        r14.writeInt(r6);
        r14.writeInt(-1);
        r14.writeInt(0);
        r14.writeLongArray(r9);
        r14.writeLongArray(r10);
        r14.writeString(r11);
        r14.writeInt(r12);
        r14.writeInt(r13);
        r14.addBooleanAnnotation((byte) 1, true);
        r14.usePooledBuffer();
        StatsLog.write(r14.build());
    }

    public static void d(int r3, long r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17) {
        StatsEvent.Builder r18 = StatsEvent.newBuilder();
        r18.setAtomId(762);
        r18.writeLong(r4);
        r18.writeInt(r5);
        r18.writeInt(r6);
        r18.writeInt(r7);
        r18.writeInt(r8);
        r18.writeInt(r9);
        r18.writeInt(r10);
        r18.writeInt(r11);
        r18.writeInt(r12);
        r18.writeInt(r13);
        r18.writeInt(r14);
        r18.writeInt(r15);
        r18.writeInt(r16);
        r18.writeInt(r17);
        r18.addBooleanAnnotation((byte) 1, true);
        r18.usePooledBuffer();
        StatsLog.write(r18.build());
    }

    public static void e(int r3, long r4, int r5, int r6, int r7, int r8, int r9, boolean r10, boolean r11, int r12, boolean r13, boolean r14, boolean r15, int r16, String r17, int r18, int r19, int r110, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, int r34, int r35, int r36, int r37, long r38, int r40) {
        StatsEvent.Builder r39 = StatsEvent.newBuilder();
        r39.setAtomId(IMediaPlayer.MEDIA_INFO_NETWORK_BANDWIDTH);
        r39.writeLong(r4);
        r39.writeInt(r5);
        r39.writeInt(r6);
        r39.writeInt(r7);
        r39.writeInt(r8);
        r39.writeInt(r9);
        r39.writeBoolean(r10);
        r39.writeBoolean(r11);
        r39.writeInt(r12);
        r39.writeBoolean(r13);
        r39.writeBoolean(r14);
        r39.writeBoolean(r15);
        r39.writeInt(r16);
        r39.writeString(r17);
        r39.writeInt(r18);
        r39.writeInt(r19);
        r39.writeInt(r110);
        r39.writeInt(r20);
        r39.writeInt(r21);
        r39.writeInt(r22);
        r39.writeInt(r23);
        r39.writeInt(r24);
        r39.writeInt(r25);
        r39.writeInt(r26);
        r39.writeInt(r27);
        r39.writeInt(r28);
        r39.writeInt(r29);
        r39.writeInt(r30);
        r39.writeInt(r31);
        r39.writeInt(r32);
        r39.writeInt(r33);
        r39.writeInt(r34);
        r39.writeInt(r35);
        r39.writeInt(r36);
        r39.writeInt(r37);
        r39.writeLong(r38);
        r39.writeInt(r40);
        r39.addBooleanAnnotation((byte) 1, true);
        r39.usePooledBuffer();
        StatsLog.write(r39.build());
    }

    public static void f(int r3, long r4, int r5, int r6, int r7, int r8, int r9, long r10, int r11, int r12, boolean r13, boolean r14, int r15, int r16, int r17, long r18, long r20, int r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, String r32, int r33, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, int r52, int r53) {
        StatsEvent.Builder r19 = StatsEvent.newBuilder();
        r19.setAtomId(TypedValues.TransitionType.TYPE_AUTO_TRANSITION);
        r19.writeLong(r4);
        r19.writeInt(r5);
        r19.writeInt(r6);
        r19.writeInt(r7);
        r19.writeInt(r8);
        r19.writeInt(r9);
        r19.writeLong(r10);
        r19.writeInt(r11);
        r19.writeInt(r12);
        r19.writeBoolean(r13);
        r19.writeBoolean(r14);
        r19.writeInt(r15);
        r19.writeInt(r16);
        r19.writeInt(r17);
        r19.writeLong(-1);
        r19.writeLong(-1);
        r19.writeInt(r22);
        r19.writeInt(r23);
        r19.writeInt(r24);
        r19.writeInt(r25);
        r19.writeInt(r26);
        r19.addBooleanAnnotation((byte) 1, true);
        r19.writeInt(r27);
        r19.writeInt(r28);
        r19.writeInt(r29);
        r19.writeInt(r30);
        r19.writeInt(r31);
        r19.writeString(r32);
        r19.writeInt(r33);
        r19.writeLong(r34);
        r19.writeLong(r36);
        r19.writeLong(r38);
        r19.writeLong(r40);
        r19.writeLong(r42);
        r19.writeLong(r44);
        r19.writeLong(r46);
        r19.writeLong(r48);
        r19.writeLong(r50);
        r19.writeInt(r52);
        r19.writeInt(r53);
        r19.usePooledBuffer();
        StatsLog.write(r19.build());
    }
}
