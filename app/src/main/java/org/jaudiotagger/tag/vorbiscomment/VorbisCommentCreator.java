package org.jaudiotagger.tag.vorbiscomment;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import org.jaudiotagger.audio.generic.AbstractTagCreator;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;

/* JADX INFO: loaded from: classes6.dex */
public class VorbisCommentCreator extends AbstractTagCreator {
    public VorbisCommentCreator() {
    }

    @Override // org.jaudiotagger.audio.generic.AbstractTagCreator
    public ByteBuffer convert(Tag r4, int r5) throws UnsupportedEncodingException {
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: IOException -> L9
        String r3 = ((VorbisCommentTag) r4).getVendor();     // Catch: IOException -> L9
        Charset r7 = StandardCharsets.UTF_8;     // Catch: IOException -> L9
        r6.write(Utils.getSizeLEInt32(r3.getBytes(r7).length));     // Catch: IOException -> L9
        r6.write(r3.getBytes(r7));     // Catch: IOException -> L9
        r6.write(Utils.getSizeLEInt32(r4.getFieldCount() - 1));     // Catch: IOException -> L9
        Iterator<TagField> r8 = r4.getFields();     // Catch: IOException -> L9
    L4:
        if (r8.hasNext() == false) goto L11;
        TagField r9 = r8.next();     // Catch: IOException -> L9
        if (r9.getId().equals(VorbisCommentFieldKey.VENDOR.getFieldName()) == true) goto L4;
        r6.write(r9.getRawContent());     // Catch: IOException -> L9
        goto L4
    L11:
        ByteBuffer r10 = ByteBuffer.wrap(r6.toByteArray());     // Catch: IOException -> L9
        r10.rewind();     // Catch: IOException -> L9
        return r10;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
