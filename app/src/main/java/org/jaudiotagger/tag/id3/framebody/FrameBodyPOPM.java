package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.NumberVariableLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyPOPM extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    private static final int COUNTER_MINIMUM_FIELD_SIZE = 0;
    public static final String MEDIA_MONKEY_NO_EMAIL = "no@email";
    private static final int RATING_FIELD_SIZE = 1;

    public FrameBodyPOPM() {
        setObjectValue(DataTypes.OBJ_EMAIL, "");
        setObjectValue(DataTypes.OBJ_RATING, 0L);
        setObjectValue(DataTypes.OBJ_COUNTER, 0L);
    }

    public long getCounter() {
        return ((Number) getObjectValue(DataTypes.OBJ_COUNTER)).longValue();
    }

    public String getEmailToUser() {
        return (String) getObjectValue(DataTypes.OBJ_EMAIL);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "POPM";
    }

    public long getRating() {
        return ((Number) getObjectValue(DataTypes.OBJ_RATING)).longValue();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String getUserFriendlyValue() {
        return getEmailToUser() + ":" + getRating() + ":" + getCounter();
    }

    public void parseString(String r3) {
        setRating(Integer.parseInt(r3));     // Catch: NumberFormatException -> L4
        setEmailToUser(MEDIA_MONKEY_NO_EMAIL);     // Catch: NumberFormatException -> L4
        return;
    }

    public void setCounter(long r3) {
        setObjectValue(DataTypes.OBJ_COUNTER, Long.valueOf(r3));
    }

    public void setEmailToUser(String r3) {
        setObjectValue(DataTypes.OBJ_EMAIL, r3);
    }

    public void setRating(long r3) {
        setObjectValue(DataTypes.OBJ_RATING, Long.valueOf(r3));
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_EMAIL, this));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_RATING, this, 1));
        this.objectList.add(new NumberVariableLength(DataTypes.OBJ_COUNTER, this, 0));
    }

    public FrameBodyPOPM(FrameBodyPOPM r3) {
        super(r3);
    }

    public FrameBodyPOPM(String r3, long r4, long r5) {
        setObjectValue(DataTypes.OBJ_EMAIL, r3);
        setObjectValue(DataTypes.OBJ_RATING, Long.valueOf(r4));
        setObjectValue(DataTypes.OBJ_COUNTER, Long.valueOf(r5));
    }

    public FrameBodyPOPM(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
