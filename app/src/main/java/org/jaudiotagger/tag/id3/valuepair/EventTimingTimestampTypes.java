package org.jaudiotagger.tag.id3.valuepair;

import org.jaudiotagger.tag.datatype.AbstractIntStringValuePair;

/* JADX INFO: loaded from: classes5.dex */
public class EventTimingTimestampTypes extends AbstractIntStringValuePair {
    public static final int TIMESTAMP_KEY_FIELD_SIZE = 1;
    private static EventTimingTimestampTypes eventTimingTimestampTypes;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private EventTimingTimestampTypes() {
        this.idToValue.put((I) 1, "Absolute time using MPEG [MPEG] frames as unit");
        this.idToValue.put((I) 2, "Absolute time using milliseconds as unit");
        createMaps();
    }

    public static EventTimingTimestampTypes getInstanceOf() {
        if (eventTimingTimestampTypes != null) goto L6;
        eventTimingTimestampTypes = new EventTimingTimestampTypes();
    L6:
        return eventTimingTimestampTypes;
    }
}
