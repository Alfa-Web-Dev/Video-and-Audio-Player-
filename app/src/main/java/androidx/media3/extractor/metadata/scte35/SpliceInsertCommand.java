package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SpliceInsertCommand extends SpliceCommand {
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

    /* JADX INFO: renamed from: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class ComponentSplice {
        public final long componentSplicePlaybackPositionUs;
        public final long componentSplicePts;
        public final int componentTag;

        /* synthetic */ ComponentSplice(int r3, long r4, long r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        private ComponentSplice(int r3, long r4, long r5) {
            this.componentTag = r3;
            this.componentSplicePts = r4;
            this.componentSplicePlaybackPositionUs = r5;
        }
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

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.programSplicePts + ", programSplicePlaybackPositionUs= " + this.programSplicePlaybackPositionUs + " }";
    }
}
