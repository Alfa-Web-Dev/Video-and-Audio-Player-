package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;
import org.jaudiotagger.tag.id3.AbstractTagItem;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractFrameBodyUrlLink extends AbstractID3v2FrameBody {
    protected AbstractFrameBodyUrlLink() {
    }

    private String encodeURL(String r6) {
        String[] r3 = r6.split("(?<!/)/(?!/)", -1);     // Catch: UnsupportedEncodingException -> L6
        StringBuffer r4 = new StringBuffer(r3[0]);     // Catch: UnsupportedEncodingException -> L6
        int r5 = 1;
    L4:
        if (r5 >= r3.length) goto L8;
        r4.append("/");     // Catch: UnsupportedEncodingException -> L6
        r4.append(URLEncoder.encode(r3[r5], "utf-8"));     // Catch: UnsupportedEncodingException -> L6
        r5 = r5 + 1;     // Catch: UnsupportedEncodingException -> L6
        goto L4
    L8:
        return r4.toString();
    L6:
        e = move-exception;
        AbstractTagItem.logger.warning("Uable to url encode because utf-8 charset not available:" + e.getMessage());
        return r6;
    }

    public String getUrlLink() {
        return (String) getObjectValue(DataTypes.OBJ_URLLINK);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String getUserFriendlyValue() {
        return getUrlLink();
    }

    public void setUrlLink(String r3) {
        if (r3 == null) goto L6;
        setObjectValue(DataTypes.OBJ_URLLINK, r3);
        return;
    L6:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated(DataTypes.OBJ_URLLINK, this));
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody
    public void write(ByteArrayOutputStream r5) {
        CharsetEncoder r3 = StandardCharsets.ISO_8859_1.newEncoder();
        String r4 = getUrlLink();
        if (r3.canEncode(r4) == true) goto L8;
        setUrlLink(encodeURL(r4));
        if (r3.canEncode(getUrlLink()) == true) goto L7;
        AbstractTagItem.logger.warning(ErrorMessage.MP3_UNABLE_TO_ENCODE_URL.getMsg(new Object[]{r4}));
        setUrlLink("");
        goto L8
    L7:
        AbstractTagItem.logger.warning(ErrorMessage.MP3_URL_SAVED_ENCODED.getMsg(new Object[]{r4, getUrlLink()}));
    L8:
        super.write(r5);
    }

    protected AbstractFrameBodyUrlLink(AbstractFrameBodyUrlLink r3) {
        super(r3);
    }

    public AbstractFrameBodyUrlLink(String r3) {
        setObjectValue(DataTypes.OBJ_URLLINK, r3);
    }

    protected AbstractFrameBodyUrlLink(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
