package org.jaudiotagger.tag.id3.valuepair;

import org.jaudiotagger.tag.datatype.AbstractIntStringValuePair;

/* JADX INFO: loaded from: classes5.dex */
public class InterpolationTypes extends AbstractIntStringValuePair {
    private static InterpolationTypes interpolationTypes;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private InterpolationTypes() {
        this.idToValue.put((I) 0, "Band");
        this.idToValue.put((I) 1, "Linear");
        createMaps();
    }

    public static InterpolationTypes getInstanceOf() {
        if (interpolationTypes != null) goto L6;
        interpolationTypes = new InterpolationTypes();
    L6:
        return interpolationTypes;
    }
}
