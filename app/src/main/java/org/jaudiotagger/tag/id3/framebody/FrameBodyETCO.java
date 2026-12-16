package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.EventTimingCode;
import org.jaudiotagger.tag.datatype.EventTimingCodeList;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.id3.AbstractTagItem;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTimestampTypes;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyETCO extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public static final int MILLISECONDS = 2;
    public static final int MPEG_FRAMES = 1;

    public FrameBodyETCO() {
        setObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT, 2);
    }

    private void resolveRelativeTimestamps() {
        Iterator r3 = ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).iterator();
        long r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L10;
        EventTimingCode r5 = (EventTimingCode) r3.next();
        if (r5.getTimestamp() == 0) goto L9;
        r4 = r5.getTimestamp();
    L9:
        r5.setTimestamp(r4);
        goto L4
    }

    private static Set<Integer> toSet(int... r4) {
        HashSet r3 = new HashSet();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.add(Integer.valueOf(r4[r6]));
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public void addTimingCode(long r14, int... r16) {
        List r3 = (List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST);
        if (r3.isEmpty() == false) goto L5;
    L17:
        int r9 = 0;
    L18:
        int r8 = r16.length;
        int r10 = r9;
        int r11 = 0;
    L19:
        if (r11 >= r8) goto L21;
        r3.add(r10, new EventTimingCode(DataTypes.OBJ_TIMED_EVENT, this, r16[r11], r14));
        r10 = r10 + 1;
        r11 = r11 + 1;
        goto L19
    L21:
        return;
    L5:
        if (((EventTimingCode) r3.get(0)).getTimestamp() > r14) goto L17;
        Iterator r4 = r3.iterator();
        r9 = 0;
        long r7 = 0;
    L8:
        if (r4.hasNext() == false) goto L18;
        EventTimingCode r12 = (EventTimingCode) r4.next();
        if (r12.getTimestamp() == 0) goto L14;
        r7 = r12.getTimestamp();
    L14:
        if (r14 < r7) goto L18;
        r9 = r9 + 1;
        goto L8
    }

    public void clearTimingCodes() {
        ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).clear();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "ETCO";
    }

    public int getTimestampFormat() {
        return ((Number) getObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT)).intValue();
    }

    public List<Long> getTimestamps(int... r10) {
        Set<Integer> r11 = toSet(r10);
        ArrayList r3 = new ArrayList();
        Iterator r4 = ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).iterator();
        long r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L13;
        EventTimingCode r6 = (EventTimingCode) r4.next();
        if (r6.getTimestamp() == 0) goto L10;
        r5 = r6.getTimestamp();
    L10:
        if (r11.contains(Integer.valueOf(r6.getType())) == false) goto L4;
        r3.add(Long.valueOf(r5));
        goto L4
    L13:
        return Collections.unmodifiableList(r3);
    }

    public Map<Long, int[]> getTimingCodes() {
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator r4 = ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).iterator();
        long r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L14;
        EventTimingCode r6 = (EventTimingCode) r4.next();
        if (r6.getTimestamp() == 0) goto L9;
        r5 = r6.getTimestamp();
    L9:
        int[] r7 = (int[]) r3.get(Long.valueOf(r5));
        if (r7 == null) goto L11;
        int r8 = r7.length;
        int[] r9 = new int[r8 + 1];
        System.arraycopy(r7, 0, r9, 0, r7.length);
        r9[r8] = r6.getType();
        r3.put(Long.valueOf(r5), r9);
        goto L4
    L11:
        r3.put(Long.valueOf(r5), new int[]{r6.getType()});
        goto L4
    L14:
        return Collections.unmodifiableMap(r3);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r11) throws InvalidTagException {
        super.read(r11);
        Iterator r12 = ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).iterator();
        long r3 = 0;
    L4:
        if (r12.hasNext() == false) goto L13;
        EventTimingCode r4 = (EventTimingCode) r12.next();
        if (r4.getTimestamp() != 0) goto L8;
        long r5 = r3;
    L10:
        if (r4.getTimestamp() >= r3) goto L12;
        AbstractTagItem.logger.warning("Event codes are not in chronological order. " + r3 + " is followed by " + r4.getTimestamp() + ".");
    L12:
        r3 = r5;
        goto L4
    L8:
        r5 = r4.getTimestamp();
        goto L10
    }

    public boolean removeTimingCode(long r6, int... r8) {
        resolveRelativeTimestamps();
        Set<Integer> r9 = toSet(r8);
        ListIterator r3 = ((List) getObjectValue(DataTypes.OBJ_TIMED_EVENT_LIST)).listIterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L12;
        EventTimingCode r5 = (EventTimingCode) r3.next();
        if (r6 != r5.getTimestamp()) goto L11;
        if (r9.contains(Integer.valueOf(r5.getType())) == false) goto L11;
        r3.remove();
        r4 = true;
    L11:
        if (r6 <= r5.getTimestamp()) goto L4;
    L12:
        return r4;
    }

    public void setTimestampFormat(int r4) {
        if (EventTimingTimestampTypes.getInstanceOf().getValueForId(r4) == null) goto L7;
        setObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT, Integer.valueOf(r4));
        return;
    L7:
        throw new IllegalArgumentException("Timestamp format must be 1 or 2 (ID3v2.4, 4.5): " + r4);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberHashMap(DataTypes.OBJ_TIME_STAMP_FORMAT, this, 1));
        this.objectList.add(new EventTimingCodeList(this));
    }

    public FrameBodyETCO(FrameBodyETCO r3) {
        super(r3);
    }

    public FrameBodyETCO(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
