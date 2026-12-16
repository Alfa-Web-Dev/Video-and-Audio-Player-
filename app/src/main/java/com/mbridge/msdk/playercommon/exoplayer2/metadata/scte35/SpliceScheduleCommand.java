package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = null;
    public final List<Event> events;

    public static final class ComponentSplice {
        public final int componentTag;
        public final long utcSpliceTime;

        /* synthetic */ ComponentSplice(int r3, long r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ ComponentSplice access$000(Parcel r3) {
            return createFromParcel(r3);
        }

        static /* synthetic */ void access$200(ComponentSplice r3, Parcel r4) {
            r3.writeToParcel(r4);
        }

        private static ComponentSplice createFromParcel(Parcel r4) {
            return new ComponentSplice(r4.readInt(), r4.readLong());
        }

        private void writeToParcel(Parcel r3) {
            r3.writeInt(this.componentTag);
            r3.writeLong(this.utcSpliceTime);
        }

        private ComponentSplice(int r3, long r4) {
            this.componentTag = r3;
            this.utcSpliceTime = r4;
        }
    }

    public static final class Event {
        public final boolean autoReturn;
        public final int availNum;
        public final int availsExpected;
        public final long breakDurationUs;
        public final List<ComponentSplice> componentSpliceList;
        public final boolean outOfNetworkIndicator;
        public final boolean programSpliceFlag;
        public final boolean spliceEventCancelIndicator;
        public final long spliceEventId;
        public final int uniqueProgramId;
        public final long utcSpliceTime;

        private Event(long r3, boolean r4, boolean r5, boolean r6, List<ComponentSplice> r7, long r8, boolean r9, long r10, int r12, int r13, int r14) {
            this.spliceEventId = r3;
            this.spliceEventCancelIndicator = r4;
            this.outOfNetworkIndicator = r5;
            this.programSpliceFlag = r6;
            this.componentSpliceList = Collections.unmodifiableList(r7);
            this.utcSpliceTime = r8;
            this.autoReturn = r9;
            this.breakDurationUs = r10;
            this.uniqueProgramId = r12;
            this.availNum = r13;
            this.availsExpected = r14;
        }

        static /* synthetic */ Event access$300(Parcel r3) {
            return createFromParcel(r3);
        }

        static /* synthetic */ Event access$400(ParsableByteArray r3) {
            return parseFromSection(r3);
        }

        static /* synthetic */ void access$500(Event r3, Parcel r4) {
            r3.writeToParcel(r4);
        }

        private static Event createFromParcel(Parcel r3) {
            return new Event(r3);
        }

        private static Event parseFromSection(ParsableByteArray r23) {
            long r3 = r23.readUnsignedInt();
            boolean r4 = true;
            if ((r23.readUnsignedByte() & 128) != 0) goto L6;
            r4 = false;
        L6:
            ArrayList r5 = new ArrayList();
            if (r4 == true) goto L36;
            int r8 = r23.readUnsignedByte();
            if ((r8 & 128) == 0) goto L11;
            boolean r9 = true;
        L13:
            if ((r8 & 64) == 0) goto L15;
            boolean r10 = r4;
        L17:
            if ((r8 & 32) == 0) goto L19;
            boolean r11 = r4;
        L20:
            if (r10 == false) goto L22;
            long r12 = r23.readUnsignedInt();
        L23:
            if (r10 == true) goto L28;
            int r6 = r23.readUnsignedByte();
            ArrayList r14 = new ArrayList(r6);
            int r15 = 0;
        L25:
            if (r15 >= r6) goto L27;
            r14.add(new ComponentSplice(r23.readUnsignedByte(), r23.readUnsignedInt(), null));
            r15 = r15 + 1;
            r6 = r6;
            goto L25
        L27:
            r5 = r14;
        L28:
            if (r11 == false) goto L34;
            long r7 = r23.readUnsignedByte();
            if ((128 & r7) == 0) goto L32;
            boolean r16 = true;
        L33:
            long r13 = ((((r7 & 1) << 32) | r23.readUnsignedInt()) * 1000) / 90;
            boolean r17 = r16;
        L35:
            int r18 = r23.readUnsignedShort();
            int r19 = r23.readUnsignedByte();
            boolean r110 = r9;
            boolean r20 = r17;
            boolean r21 = r110;
            int r111 = r23.readUnsignedByte();
            long r112 = r12;
            int r113 = r18;
            int r114 = r19;
            long r22 = r13;
            ArrayList r24 = r5;
            boolean r25 = r10;
            long r26 = r112;
            long r115 = r22;
        L38:
            return new Event(r3, r4, r21, r25, r24, r26, r20, r115, r113, r114, r111);
        L32:
            r16 = false;
            goto L33
        L34:
            r17 = false;
            r13 = -9223372036854775807L;
            goto L35
        L22:
            r12 = -9223372036854775807L;
            goto L23
        L19:
            r11 = false;
            goto L20
        L15:
            r10 = false;
            goto L17
        L11:
            r9 = false;
            goto L13
        L36:
            r24 = r5;
            r21 = false;
            r25 = false;
            r26 = -9223372036854775807L;
            r20 = false;
            r115 = -9223372036854775807L;
            r113 = 0;
            r114 = 0;
            r111 = 0;
            goto L38
        }

        private void writeToParcel(Parcel r4) {
            r4.writeLong(this.spliceEventId);
            r4.writeByte(this.spliceEventCancelIndicator ? 1 : 0);
            r4.writeByte(this.outOfNetworkIndicator ? 1 : 0);
            r4.writeByte(this.programSpliceFlag ? 1 : 0);
            int r3 = this.componentSpliceList.size();
            r4.writeInt(r3);
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            ComponentSplice.access$200(this.componentSpliceList.get(r5), r4);
            r5 = r5 + 1;
            goto L3
        L5:
            r4.writeLong(this.utcSpliceTime);
            r4.writeByte(this.autoReturn ? 1 : 0);
            r4.writeLong(this.breakDurationUs);
            r4.writeInt(this.uniqueProgramId);
            r4.writeInt(this.availNum);
            r4.writeInt(this.availsExpected);
        }

        private Event(Parcel r7) {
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
            int r8 = r7.readInt();
            ArrayList r9 = new ArrayList(r8);
            int r10 = 0;
        L15:
            if (r10 >= r8) goto L17;
            r9.add(ComponentSplice.access$000(r7));
            r10 = r10 + 1;
            goto L15
        L17:
            this.componentSpliceList = Collections.unmodifiableList(r9);
            this.utcSpliceTime = r7.readLong();
            if (r7.readByte() != 1) goto L20;
            r3 = true;
        L20:
            this.autoReturn = r3;
            this.breakDurationUs = r7.readLong();
            this.uniqueProgramId = r7.readInt();
            this.availNum = r7.readInt();
            this.availsExpected = r7.readInt();
            return;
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

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ SpliceScheduleCommand(Parcel r3, AnonymousClass1 r4) {
        this(r3);
    }

    static SpliceScheduleCommand parseFromSection(ParsableByteArray r4) {
        int r3 = r4.readUnsignedByte();
        ArrayList r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L6;
        r5.add(Event.access$400(r4));
        r6 = r6 + 1;
        goto L3
    L6:
        return new SpliceScheduleCommand(r5);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        int r5 = this.events.size();
        r3.writeInt(r5);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        Event.access$500(this.events.get(r6), r3);
        r6 = r6 + 1;
        goto L3
    }

    private SpliceScheduleCommand(List<Event> r3) {
        this.events = Collections.unmodifiableList(r3);
    }

    private SpliceScheduleCommand(Parcel r5) {
        int r3 = r5.readInt();
        ArrayList r4 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.add(Event.access$300(r5));
        r6 = r6 + 1;
        goto L3
    L5:
        this.events = Collections.unmodifiableList(r4);
    }
}
