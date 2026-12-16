package org.jaudiotagger.audio.real;

import org.jaudiotagger.audio.generic.GenericTag;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;

/* JADX INFO: loaded from: classes7.dex */
public class RealTag extends GenericTag {
    public RealTag() {
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createCompilationField(boolean r3) throws KeyNotFoundException, FieldDataInvalidException {
        return createField(FieldKey.IS_COMPILATION, new String[]{String.valueOf(r3)});
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public String toString() {
        return "REAL " + super.toString();
    }
}
