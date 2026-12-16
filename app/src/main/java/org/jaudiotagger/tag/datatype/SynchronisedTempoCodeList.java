package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.framebody.FrameBodySYTC;

/* JADX INFO: loaded from: classes4.dex */
public class SynchronisedTempoCodeList extends AbstractDataTypeList<SynchronisedTempoCode> {
    public SynchronisedTempoCodeList(SynchronisedTempoCodeList r3) {
        super(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataTypeList
    protected /* bridge */ /* synthetic */ AbstractDataType createListElement() {
        return createListElement();
    }

    public SynchronisedTempoCodeList(FrameBodySYTC r3) {
        super(DataTypes.OBJ_SYNCHRONISED_TEMPO_LIST, r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataTypeList
    protected SynchronisedTempoCode createListElement() {
        return new SynchronisedTempoCode(DataTypes.OBJ_SYNCHRONISED_TEMPO, this.frameBody);
    }
}
