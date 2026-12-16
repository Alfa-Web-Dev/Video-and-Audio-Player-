package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.SynchronisedTempoCode;
import org.jaudiotagger.tag.datatype.SynchronisedTempoCodeList;
import org.jaudiotagger.tag.id3.AbstractTagItem;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTimestampTypes;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodySYTC extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public static final int MILLISECONDS = 2;
    public static final int MPEG_FRAMES = 1;

    public FrameBodySYTC() {
        setObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT, 2);
    }

    public void addTempo(long r10, int r12) {
        removeTempo(r10);
        List r3 = (List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST);
        int r4 = 0;
        if (r3.isEmpty() == false) goto L5;
    L13:
        r3.add(r4, new SynchronisedTempoCode(DataTypes.OBJ_SYNCHRONISED_TEMPO, this, r12, r10));
        return;
    L5:
        if (((SynchronisedTempoCode) r3.get(0)).getTimestamp() > r10) goto L13;
        Iterator r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        if (r10 < ((SynchronisedTempoCode) r5.next()).getTimestamp()) goto L13;
        r4 = r4 + 1;
        goto L8
    }

    public void clearTempi() {
        ((List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST)).clear();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "SYTC";
    }

    public Map<Long, Integer> getTempi() {
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator r4 = ((List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST)).iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        SynchronisedTempoCode r5 = (SynchronisedTempoCode) r4.next();
        r3.put(Long.valueOf(r5.getTimestamp()), Integer.valueOf(r5.getTempo()));
        goto L4
    L7:
        return Collections.unmodifiableMap(r3);
    }

    public int getTimestampFormat() {
        return ((Number) getObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT)).intValue();
    }

    public List<Long> getTimestamps() {
        ArrayList r3 = new ArrayList();
        Iterator r4 = ((List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST)).iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.add(Long.valueOf(((SynchronisedTempoCode) r4.next()).getTimestamp()));
        goto L4
    L7:
        return Collections.unmodifiableList(r3);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r7) throws InvalidTagException {
        super.read(r7);
        Iterator r8 = ((List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST)).iterator();
        long r3 = 0;
    L4:
        if (r8.hasNext() == false) goto L9;
        SynchronisedTempoCode r4 = (SynchronisedTempoCode) r8.next();
        if (r4.getTimestamp() >= r3) goto L8;
        AbstractTagItem.logger.warning("Synchronised tempo codes are not in chronological order. " + r3 + " is followed by " + r4.getTimestamp() + ".");
    L8:
        r3 = r4.getTimestamp();
        goto L4
    }

    public boolean removeTempo(long r6) {
        ListIterator r3 = ((List) getObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST)).listIterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L10;
        SynchronisedTempoCode r5 = (SynchronisedTempoCode) r3.next();
        if (r6 != r5.getTimestamp()) goto L9;
        r3.remove();
        r4 = true;
    L9:
        if (r6 <= r5.getTimestamp()) goto L4;
    L10:
        return r4;
    }

    public void setTimestampFormat(int r4) {
        if (EventTimingTimestampTypes.getInstanceOf().getValueForId(r4) == null) goto L7;
        setObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT, Integer.valueOf(r4));
        return;
    L7:
        throw new IllegalArgumentException("Timestamp format must be 1 or 2 (ID3v2.4, 4.7): " + r4);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberHashMap(DataTypes.OBJ_TIME_STAMP_FORMAT, this, 1));
        this.objectList.add(new SynchronisedTempoCodeList(this));
    }

    public FrameBodySYTC(int r3, byte[] r4) {
        setObjectValue(DataTypes.OBJ_TIME_STAMP_FORMAT, Integer.valueOf(r3));
        setObjectValue(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST, r4);
    }

    public FrameBodySYTC(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }

    public FrameBodySYTC(FrameBodySYTC r3) {
        super(r3);
    }
}
