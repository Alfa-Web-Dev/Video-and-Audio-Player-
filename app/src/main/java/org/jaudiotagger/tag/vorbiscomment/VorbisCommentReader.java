package org.jaudiotagger.tag.vorbiscomment;

import java.io.IOException;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes6.dex */
public class VorbisCommentReader {
    public static final int FIELD_COMMENT_LENGTH_LENGTH = 4;
    public static final int FIELD_USER_COMMENT_LIST_LENGTH = 4;
    public static final int FIELD_VENDOR_LENGTH_LENGTH = 4;
    public static final int FIELD_VENDOR_LENGTH_POS = 0;
    public static final int FIELD_VENDOR_STRING_POS = 4;
    private static final int JAUDIOTAGGER_MAX_COMMENT_LENGTH = 10000000;
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.vorbiscomment.VorbisCommentReader");
    }

    public VorbisCommentReader() {
    }

    public VorbisCommentTag read(byte[] r11, boolean r12) throws IOException, CannotReadException {
        VorbisCommentTag r3 = new VorbisCommentTag();
        byte[] r4 = new byte[4];
        System.arraycopy(r11, 0, r4, 0, 4);
        int r5 = Utils.getIntLE(r4);
        byte[] r6 = new byte[r5];
        System.arraycopy(r11, 4, r6, 0, r5);
        r3.setVendor(new String(r6, "UTF-8"));
        logger.config("Vendor is:" + r3.getVendor());
        byte[] r7 = new byte[4];
        System.arraycopy(r11, r5 + 4, r7, 0, 4);
        int r8 = r5 + 8;
        int r9 = Utils.getIntLE(r7);
        logger.config("Number of user comments:" + r9);
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L11;
        byte[] r13 = new byte[4];
        System.arraycopy(r11, r8, r13, 0, 4);
        r8 = r8 + 4;
        int r14 = Utils.getIntLE(r13);
        logger.config("Next Comment Length:" + r14);
        if (r14 > JAUDIOTAGGER_MAX_COMMENT_LENGTH) goto L6;
        if (r14 > r11.length) goto L9;
        byte[] r15 = new byte[r14];
        System.arraycopy(r11, r8, r15, 0, r14);
        r8 = r8 + r14;
        VorbisCommentTagField r16 = new VorbisCommentTagField(r15);
        logger.config("Adding:" + r16.getId());
        r3.addField(r16);
        r10 = r10 + 1;
        goto L3
    L9:
        logger.warning(ErrorMessage.VORBIS_COMMENT_LENGTH_LARGE_THAN_HEADER.getMsg(new Object[]{Integer.valueOf(r14), Integer.valueOf(r11.length)}));
        goto L11
    L6:
        logger.warning(ErrorMessage.VORBIS_COMMENT_LENGTH_TOO_LARGE.getMsg(new Object[]{Integer.valueOf(r14)}));
    L11:
        if (r12 == true) goto L13;
    L17:
        return r3;
    L13:
        if ((r11[r8] & 1) == 1) goto L17;
        throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_FRAMING_BIT.getMsg(new Object[]{Integer.valueOf(r11[r8] & 1)}));
    }
}
