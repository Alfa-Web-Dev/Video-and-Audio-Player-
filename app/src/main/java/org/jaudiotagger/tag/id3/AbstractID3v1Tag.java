package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractID3v1Tag extends AbstractID3Tag {
    protected static final byte END_OF_FIELD = 0;
    protected static final int FIELD_ALBUM_LENGTH = 30;
    protected static final int FIELD_ALBUM_POS = 63;
    protected static final int FIELD_ARTIST_LENGTH = 30;
    protected static final int FIELD_ARTIST_POS = 33;
    protected static final int FIELD_GENRE_LENGTH = 1;
    protected static final int FIELD_GENRE_POS = 127;
    protected static final int FIELD_TAGID_LENGTH = 3;
    protected static final int FIELD_TAGID_POS = 0;
    protected static final int FIELD_TITLE_LENGTH = 30;
    protected static final int FIELD_TITLE_POS = 3;
    protected static final int FIELD_YEAR_LENGTH = 4;
    protected static final int FIELD_YEAR_POS = 93;
    public static final String TAG = "TAG";
    protected static final int TAG_DATA_LENGTH = 125;
    protected static final byte[] TAG_ID = null;
    protected static final int TAG_LENGTH = 128;
    protected static final String TYPE_ALBUM = "album";
    protected static final String TYPE_ARTIST = "artist";
    protected static final String TYPE_GENRE = "genre";
    protected static final String TYPE_TITLE = "title";
    protected static final String TYPE_YEAR = "year";
    protected static Pattern endofStringPattern;
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
        endofStringPattern = Pattern.compile("\\x00");
        TAG_ID = new byte[]{84, 65, 71};
    }

    public AbstractID3v1Tag() {
    }

    public static boolean seekForV1OrV11Tag(ByteBuffer r3) {
        byte[] r4 = new byte[3];
        r3.get(r4, 0, 3);
        return Arrays.equals(r4, TAG_ID);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public void delete(RandomAccessFile r6) throws IOException {
        logger.config("Deleting ID3v1 from file if exists");
        FileChannel r3 = r6.getChannel();
        if (r6.length() < 128) goto L14;
        r3.position(r6.length() - 128);
        ByteBuffer r4 = ByteBuffer.allocate(128);
        r3.read(r4);
        r4.rewind();
        if (seekForV1OrV11Tag(r4) == true) goto L15;
        logger.config("Unable to find ID3v1 tag to deleteField");
        return;
    L15:
        logger.config("Deleted ID3v1 tag");     // Catch: IOException -> L8
        r6.setLength(r6.length() - 128);     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        logger.severe("Unable to delete existing ID3v1 Tag:" + e.getMessage());
        return;
    L14:
        throw new IOException("File not not appear large enough to contain a tag");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        return 128;
    }

    public AbstractID3v1Tag(AbstractID3v1Tag r3) {
        super(r3);
    }
}
