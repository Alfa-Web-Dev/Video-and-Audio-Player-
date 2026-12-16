package org.jaudiotagger.tag.mp4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import org.jaudiotagger.audio.generic.AbstractTagCreator;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.field.Mp4TagCoverField;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagCreator extends AbstractTagCreator {
    public Mp4TagCreator() {
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTagCreator
    public ByteBuffer convert(Tag r5, int r6) throws UnsupportedEncodingException {
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: IOException -> L15
        Iterator<TagField> r3 = r5.getFields();     // Catch: IOException -> L15
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L21;
        TagField r8 = r3.next();     // Catch: IOException -> L15
        if ((r8 instanceof Mp4TagCoverField) == true) goto L7;
        r7.write(r8.getRawContent());     // Catch: IOException -> L15
        goto L4
    L7:
        if (r4 == true) goto L4;
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: IOException -> L15
        Iterator<TagField> r10 = r5.getFields(FieldKey.COVER_ART).iterator();     // Catch: IOException -> L15 KeyNotFoundException -> L18
    L12:
        if (r10.hasNext() == false) goto L17;
        r9.write(((Mp4TagField) r10.next()).getRawContentDataOnly());     // Catch: IOException -> L15 KeyNotFoundException -> L18
        goto L19
    L17:
        byte[] r11 = r9.toByteArray();     // Catch: IOException -> L15
        r7.write(Utils.getSizeBEInt32(r11.length + 8));     // Catch: IOException -> L15
        r7.write(Mp4FieldKey.ARTWORK.getFieldName().getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L15
        r7.write(r11);     // Catch: IOException -> L15
        r4 = true;
    L19:
        throw new RuntimeException("Unable to find COVERART Key");     // Catch: IOException -> L15
    L21:
        ByteArrayOutputStream r12 = new ByteArrayOutputStream();     // Catch: IOException -> L15
        r12.write(Utils.getSizeBEInt32(r7.size() + 8));     // Catch: IOException -> L15
        r12.write(Mp4AtomIdentifier.ILST.getFieldName().getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L15
        r12.write(r7.toByteArray());     // Catch: IOException -> L15
        ByteBuffer r13 = ByteBuffer.wrap(r12.toByteArray());     // Catch: IOException -> L15
        r13.rewind();     // Catch: IOException -> L15
        return r13;
    L15:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
