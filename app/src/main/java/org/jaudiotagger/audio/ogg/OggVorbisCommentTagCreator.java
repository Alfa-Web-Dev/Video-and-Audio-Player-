package org.jaudiotagger.audio.ogg;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;
import org.jaudiotagger.audio.ogg.util.VorbisPacketType;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentCreator;

/* JADX INFO: loaded from: classes7.dex */
public class OggVorbisCommentTagCreator {
    public static final int FIELD_FRAMING_BIT_LENGTH = 1;
    public static final byte FRAMING_BIT_VALID_VALUE = 1;
    public static Logger logger;
    private VorbisCommentCreator creator;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
    }

    public OggVorbisCommentTagCreator() {
        this.creator = new VorbisCommentCreator();
    }

    public ByteBuffer convert(Tag r3) throws UnsupportedEncodingException {
        ByteBuffer r4 = this.creator.convert(r3);
        ByteBuffer r5 = ByteBuffer.allocate(r4.capacity() + 8);
        r5.put((byte) VorbisPacketType.COMMENT_HEADER.getType());
        r5.put(VorbisHeader.CAPTURE_PATTERN_AS_BYTES);
        r5.put(r4);
        r5.put((byte) 1);
        r5.rewind();
        return r5;
    }
}
