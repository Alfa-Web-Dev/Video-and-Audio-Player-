package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.framebody.FrameBodyETCO;

/* JADX INFO: loaded from: classes4.dex */
public class EventTimingCodeList extends AbstractDataTypeList<EventTimingCode> {
    public EventTimingCodeList(EventTimingCodeList r3) {
        super(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataTypeList
    protected /* bridge */ /* synthetic */ AbstractDataType createListElement() {
        return createListElement();
    }

    public EventTimingCodeList(FrameBodyETCO r3) {
        super(DataTypes.OBJ_TIMED_EVENT_LIST, r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataTypeList
    protected EventTimingCode createListElement() {
        return new EventTimingCode(DataTypes.OBJ_TIMED_EVENT, this.frameBody);
    }
}
