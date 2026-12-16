package org.jaudiotagger.tag.id3.valuepair;

import java.util.EnumSet;
import org.jaudiotagger.tag.FieldKey;

/* JADX INFO: loaded from: classes5.dex */
public class ID3NumberTotalFields {
    private static EnumSet<FieldKey> numberField;
    private static EnumSet<FieldKey> totalField;

    static {
        numberField = EnumSet.noneOf(FieldKey.class);
        totalField = EnumSet.noneOf(FieldKey.class);
        numberField.add(FieldKey.TRACK);
        numberField.add(FieldKey.DISC_NO);
        numberField.add(FieldKey.MOVEMENT_NO);
        totalField.add(FieldKey.TRACK_TOTAL);
        totalField.add(FieldKey.DISC_TOTAL);
        totalField.add(FieldKey.MOVEMENT_TOTAL);
    }

    public ID3NumberTotalFields() {
    }

    public static boolean isNumber(FieldKey r3) {
        return numberField.contains(r3);
    }

    public static boolean isTotal(FieldKey r3) {
        return totalField.contains(r3);
    }
}
