package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = null;
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List<ComponentSplice> componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;

    public static final class ComponentSplice {
        public final long componentSplicePlaybackPositionUs;
        public final long componentSplicePts;
        public final int componentTag;

        /* synthetic */ ComponentSplice(int r3, long r4, long r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        public static ComponentSplice createFromParcel(Parcel r6) {
            return new ComponentSplice(r6.readInt(), r6.readLong(), r6.readLong());
        }

        public void writeToParcel(Parcel r3) {
            r3.writeInt(this.componentTag);
            r3.writeLong(this.componentSplicePts);
            r3.writeLong(this.componentSplicePlaybackPositionUs);
        }

        private ComponentSplice(int r3, long r4, long r5) {
            this.componentTag = r3;
            this.componentSplicePts = r4;
            this.componentSplicePlaybackPositionUs = r5;
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ SpliceInsertCommand(Parcel r3, AnonymousClass1 r4) {
        this(r3);
    }

    static SpliceInsertCommand parseFromSection(ParsableByteArray r25, long r26, TimestampAdjuster r28) {
        long r3 = r25.readUnsignedInt();
        if ((r25.readUnsignedByte() & 128) == 0) goto L5;
        boolean r4 = true;
    L6:
        List r6 = Collections.EMPTY_LIST;
        long r7 = -9223372036854775807L;
        if (r4 == true) goto L45;
        int r9 = r25.readUnsignedByte();
        if ((r9 & 128) == 0) goto L11;
        boolean r10 = true;
    L13:
        if ((r9 & 64) == 0) goto L15;
        boolean r11 = true;
    L17:
        if ((r9 & 32) == 0) goto L19;
        boolean r12 = true;
    L21:
        if ((r9 & 16) == 0) goto L23;
        boolean r13 = true;
    L24:
        if (r11 == false) goto L27;
        if (r13 == true) goto L27;
        long r14 = TimeSignalCommand.parseSpliceTime(r25, r26);
    L28:
        if (r11 == true) goto L37;
        int r8 = r25.readUnsignedByte();
        ArrayList r15 = new ArrayList(r8);
        int r5 = 0;
    L30:
        if (r5 >= r8) goto L36;
        int r18 = r25.readUnsignedByte();
        if (r13 == true) goto L34;
        long r16 = TimeSignalCommand.parseSpliceTime(r25, r26);
    L35:
        r15.add(new ComponentSplice(r18, r16, r28.adjustTsTimestamp(r16), null));
        r5 = r5 + 1;
        r8 = r8;
        goto L30
    L34:
        r16 = -9223372036854775807L;
        goto L35
    L36:
        r6 = r15;
    L37:
        if (r12 == false) goto L43;
        long r17 = r25.readUnsignedByte();
        if ((128 & r17) == 0) goto L41;
        boolean r19 = true;
    L42:
        r7 = ((((r17 & 1) << 32) | r25.readUnsignedInt()) * 1000) / 90;
        boolean r20 = r19;
    L44:
        int r21 = r25.readUnsignedShort();
        long r110 = r14;
        long r111 = r7;
        r7 = r110;
        int r112 = r25.readUnsignedByte();
        int r113 = r25.readUnsignedByte();
        int r114 = r21;
        boolean r115 = r20;
        boolean r22 = r10;
        boolean r23 = r11;
        List r116 = r6;
        boolean r24 = r13;
    L47:
        return new SpliceInsertCommand(r3, r4, r22, r23, r24, r7, r28.adjustTsTimestamp(r7), r116, r115, r111, r114, r112, r113);
    L41:
        r19 = false;
        goto L42
    L43:
        r20 = false;
    L27:
        r14 = -9223372036854775807L;
        goto L28
    L23:
        r13 = false;
        goto L24
    L19:
        r12 = false;
        goto L21
    L15:
        r11 = false;
        goto L17
    L11:
        r10 = false;
        goto L13
    L45:
        r116 = r6;
        r111 = -9223372036854775807L;
        r22 = false;
        r23 = false;
        r24 = false;
        r115 = false;
        r114 = 0;
        r112 = 0;
        r113 = 0;
        goto L47
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.spliceEventId);
        r3.writeByte(this.spliceEventCancelIndicator ? 1 : 0);
        r3.writeByte(this.outOfNetworkIndicator ? 1 : 0);
        r3.writeByte(this.programSpliceFlag ? 1 : 0);
        r3.writeByte(this.spliceImmediateFlag ? 1 : 0);
        r3.writeLong(this.programSplicePts);
        r3.writeLong(this.programSplicePlaybackPositionUs);
        int r5 = this.componentSpliceList.size();
        r3.writeInt(r5);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        this.componentSpliceList.get(r6).writeToParcel(r3);
        r6 = r6 + 1;
        goto L3
    L5:
        r3.writeByte(this.autoReturn ? 1 : 0);
        r3.writeLong(this.breakDurationUs);
        r3.writeInt(this.uniqueProgramId);
        r3.writeInt(this.availNum);
        r3.writeInt(this.availsExpected);
    }

    private SpliceInsertCommand(long r3, boolean r4, boolean r5, boolean r6, boolean r7, long r8, long r9, List<ComponentSplice> r11, boolean r12, long r13, int r15, int r16, int r17) {
        this.spliceEventId = r3;
        this.spliceEventCancelIndicator = r4;
        this.outOfNetworkIndicator = r5;
        this.programSpliceFlag = r6;
        this.spliceImmediateFlag = r7;
        this.programSplicePts = r8;
        this.programSplicePlaybackPositionUs = r9;
        this.componentSpliceList = Collections.unmodifiableList(r11);
        this.autoReturn = r12;
        this.breakDurationUs = r13;
        this.uniqueProgramId = r15;
        this.availNum = r16;
        this.availsExpected = r17;
    }

    private SpliceInsertCommand(Parcel r7) {
        this.spliceEventId = r7.readLong();
        boolean r3 = false;
        if (r7.readByte() != 1) goto L5;
        boolean r4 = true;
    L6:
        this.spliceEventCancelIndicator = r4;
        if (r7.readByte() != 1) goto L9;
        boolean r5 = true;
    L10:
        this.outOfNetworkIndicator = r5;
        if (r7.readByte() != 1) goto L13;
        boolean r6 = true;
    L14:
        this.programSpliceFlag = r6;
        if (r7.readByte() != 1) goto L17;
        boolean r8 = true;
    L18:
        this.spliceImmediateFlag = r8;
        this.programSplicePts = r7.readLong();
        this.programSplicePlaybackPositionUs = r7.readLong();
        int r9 = r7.readInt();
        ArrayList r10 = new ArrayList(r9);
        int r11 = 0;
    L19:
        if (r11 >= r9) goto L21;
        r10.add(ComponentSplice.createFromParcel(r7));
        r11 = r11 + 1;
        goto L19
    L21:
        this.componentSpliceList = Collections.unmodifiableList(r10);
        if (r7.readByte() != 1) goto L24;
        r3 = true;
    L24:
        this.autoReturn = r3;
        this.breakDurationUs = r7.readLong();
        this.uniqueProgramId = r7.readInt();
        this.availNum = r7.readInt();
        this.availsExpected = r7.readInt();
        return;
    L17:
        r8 = false;
        goto L18
    L13:
        r6 = false;
        goto L14
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }
}
