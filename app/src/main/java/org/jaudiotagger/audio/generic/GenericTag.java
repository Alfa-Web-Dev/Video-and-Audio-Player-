package org.jaudiotagger.audio.generic;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;

/* JADX INFO: loaded from: classes7.dex */
public abstract class GenericTag extends AbstractTag {
    private static final byte[] EMPTY_BYTE_ARRAY = null;
    protected static EnumSet<FieldKey> supportedKeys;

    protected class GenericTagTextField implements TagTextField {
        private String content;
        private final String id;
        final /* synthetic */ GenericTag this$0;

        public GenericTagTextField(GenericTag r3, String r4, String r5) {
            this.this$0 = r3;
            this.id = r4;
            this.content = r5;
        }

        @Override // org.jaudiotagger.tag.TagField
        public void copyContent(TagField r3) {
            if ((r3 instanceof TagTextField) == false) goto L6;
            this.content = ((TagTextField) r3).getContent();
            return;
        }

        @Override // org.jaudiotagger.tag.TagTextField
        public String getContent() {
            return this.content;
        }

        @Override // org.jaudiotagger.tag.TagTextField
        public Charset getEncoding() {
            return StandardCharsets.ISO_8859_1;
        }

        @Override // org.jaudiotagger.tag.TagField
        public String getId() {
            return this.id;
        }

        @Override // org.jaudiotagger.tag.TagField
        public byte[] getRawContent() {
            String r3 = this.content;
            if (r3 != null) goto L7;
            return GenericTag.access$000();
        L7:
            return r3.getBytes(getEncoding());
        }

        @Override // org.jaudiotagger.tag.TagField
        public void isBinary(boolean r3) {
        }

        @Override // org.jaudiotagger.tag.TagField
        public boolean isCommon() {
            return true;
        }

        @Override // org.jaudiotagger.tag.TagField
        public boolean isEmpty() {
            return "".equals(this.content);
        }

        @Override // org.jaudiotagger.tag.TagTextField
        public void setContent(String r3) {
            this.content = r3;
        }

        @Override // org.jaudiotagger.tag.TagTextField
        public void setEncoding(Charset r3) {
        }

        @Override // org.jaudiotagger.tag.TagField
        public String toString() {
            return getContent();
        }

        @Override // org.jaudiotagger.tag.TagField
        public boolean isBinary() {
            return false;
        }
    }

    static {
        EMPTY_BYTE_ARRAY = new byte[0];
        supportedKeys = EnumSet.of(FieldKey.ALBUM, new FieldKey[]{FieldKey.ARTIST, FieldKey.TITLE, FieldKey.TRACK, FieldKey.GENRE, FieldKey.COMMENT, FieldKey.YEAR});
    }

    public GenericTag() {
    }

    static /* synthetic */ byte[] access$000() {
        return EMPTY_BYTE_ARRAY;
    }

    public static EnumSet<FieldKey> getSupportedKeys() {
        return supportedKeys;
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public TagField createField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        if (supportedKeys.contains(r3) == false) goto L12;
        if (r4 == null) goto L10;
        if (r4[0] == null) goto L10;
        return new GenericTagTextField(this, r3.name(), r4[0]);
    L10:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    L12:
        throw new UnsupportedOperationException(ErrorMessage.OPERATION_NOT_SUPPORTED_FOR_FIELD.getMsg(new Object[]{r3}));
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public void deleteField(FieldKey r3) throws KeyNotFoundException {
        if (supportedKeys.contains(r3) == false) goto L7;
        deleteField(r3.name());
        return;
    L7:
        throw new UnsupportedOperationException(ErrorMessage.OPERATION_NOT_SUPPORTED_FOR_FIELD.getMsg(new Object[]{r3}));
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<String> getAll(FieldKey r3) throws KeyNotFoundException {
        return super.getAll(r3.name());
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<Artwork> getArtworkList() {
        return Collections.EMPTY_LIST;
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<TagField> getFields(FieldKey r3) throws KeyNotFoundException {
        List<TagField> r4 = this.fields.get(r3.name());
        if (r4 == null) goto L5;
        return r4;
    L5:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public String getFirst(FieldKey r3) throws KeyNotFoundException {
        return getValue(r3, 0);
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag, org.jaudiotagger.tag.Tag
    public TagField getFirstField(FieldKey r3) throws KeyNotFoundException {
        if (supportedKeys.contains(r3) == false) goto L7;
        return getFirstField(r3.name());
    L7:
        throw new UnsupportedOperationException(ErrorMessage.OPERATION_NOT_SUPPORTED_FOR_FIELD.getMsg(new Object[]{r3}));
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getValue(FieldKey r3, int r4) throws KeyNotFoundException {
        if (supportedKeys.contains(r3) == false) goto L7;
        return getItem(r3.name(), r4);
    L7:
        throw new UnsupportedOperationException(ErrorMessage.OPERATION_NOT_SUPPORTED_FOR_FIELD.getMsg(new Object[]{r3}));
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTag
    protected boolean isAllowedEncoding(Charset r3) {
        return true;
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createField(Artwork r3) throws FieldDataInvalidException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }
}
