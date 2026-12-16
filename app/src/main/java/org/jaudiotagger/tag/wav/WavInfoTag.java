package org.jaudiotagger.tag.wav;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.generic.GenericTag;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

/* JADX INFO: loaded from: classes6.dex */
public class WavInfoTag extends GenericTag {
    private Long endLocationInFile;
    private Long startLocationInFile;
    private List<TagTextField> unrecognisedFields;

    static {
        GenericTag.supportedKeys = EnumSet.of(FieldKey.ALBUM, new FieldKey[]{FieldKey.ARTIST, FieldKey.ALBUM_ARTIST, FieldKey.TITLE, FieldKey.TRACK, FieldKey.GENRE, FieldKey.COMMENT, FieldKey.YEAR, FieldKey.RECORD_LABEL, FieldKey.ISRC, FieldKey.COMPOSER, FieldKey.LYRICIST, FieldKey.ENCODER, FieldKey.CONDUCTOR, FieldKey.RATING});
    }

    public WavInfoTag() {
        this.unrecognisedFields = new ArrayList();
        this.startLocationInFile = null;
        this.endLocationInFile = null;
    }

    public void addUnRecognizedField(String r3, String r4) {
        this.unrecognisedFields.add(new GenericTag.GenericTagTextField(this, r3, r4));
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createCompilationField(boolean r3) throws KeyNotFoundException, FieldDataInvalidException {
        return createField(FieldKey.IS_COMPILATION, new String[]{String.valueOf(r3)});
    }

    public Long getEndLocationInFile() {
        return this.endLocationInFile;
    }

    public long getSizeOfTag() {
        Long r3 = this.endLocationInFile;
        if (r3 != null) goto L5;
        return 0;
    L5:
        if (this.startLocationInFile != null) goto L8;
        return 0;
    L8:
        return (r3.longValue() - this.startLocationInFile.longValue()) - 8;
    }

    public Long getStartLocationInFile() {
        return this.startLocationInFile;
    }

    public List<TagTextField> getUnrecognisedFields() {
        return this.unrecognisedFields;
    }

    public void setEndLocationInFile(long r3) {
        this.endLocationInFile = Long.valueOf(r3);
    }

    public void setStartLocationInFile(long r3) {
        this.startLocationInFile = Long.valueOf(r3);
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public String toString() {
        StringBuilder r3 = new StringBuilder("Wav Info Tag:\n");
        if (getStartLocationInFile() == null) goto L6;
        r3.append("\tstartLocation:" + Hex.asDecAndHex(getStartLocationInFile().longValue()) + "\n");
    L6:
        if (getEndLocationInFile() == null) goto L8;
        r3.append("\tendLocation:" + Hex.asDecAndHex(getEndLocationInFile().longValue()) + "\n");
    L8:
        r3.append(super.toString());
        if (this.unrecognisedFields.size() <= 0) goto L15;
        r3.append("\nUnrecognized Tags:\n");
        Iterator<TagTextField> r4 = this.unrecognisedFields.iterator();
    L12:
        if (r4.hasNext() == false) goto L15;
        TagTextField r5 = r4.next();
        r3.append("\t" + r5.getId() + ":" + r5.getContent() + "\n");
    L15:
        return r3.toString();
    }
}
