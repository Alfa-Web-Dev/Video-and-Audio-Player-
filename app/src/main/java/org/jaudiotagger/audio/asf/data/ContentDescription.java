package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentDescription extends MetadataContainer {
    public static final Set<String> ALLOWED = null;
    public static final String KEY_AUTHOR = "AUTHOR";
    public static final String KEY_COPYRIGHT = "COPYRIGHT";
    public static final String KEY_DESCRIPTION = "DESCRIPTION";
    public static final String KEY_RATING = "RATING";
    public static final String KEY_TITLE = "TITLE";

    static {
        ALLOWED = new HashSet(Arrays.asList(new String[]{KEY_AUTHOR, KEY_COPYRIGHT, KEY_DESCRIPTION, KEY_RATING, KEY_TITLE}));
    }

    public ContentDescription() {
        this(0, BigInteger.ZERO);
    }

    public String getAuthor() {
        return getValueFor(KEY_AUTHOR);
    }

    public String getComment() {
        return getValueFor(KEY_DESCRIPTION);
    }

    public String getCopyRight() {
        return getValueFor(KEY_COPYRIGHT);
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer, org.jaudiotagger.audio.asf.io.WriteableChunk
    public long getCurrentAsfChunkSize() {
        return ((((((long) (getAuthor().length() * 2)) + 44) + ((long) (getComment().length() * 2))) + ((long) (getRating().length() * 2))) + ((long) (getTitle().length() * 2))) + ((long) (getCopyRight().length() * 2));
    }

    public String getRating() {
        return getValueFor(KEY_RATING);
    }

    public String getTitle() {
        return getValueFor(KEY_TITLE);
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer
    public boolean isAddSupported(MetadataDescriptor r3) {
        if (ALLOWED.contains(r3.getName()) == true) goto L5;
        return false;
    L5:
        if (super.isAddSupported(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer, org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r4) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r4));
        r3.append(r4);
        r3.append("  |->Title      : ");
        r3.append(getTitle());
        String r5 = Utils.LINE_SEPARATOR;
        r3.append(r5);
        r3.append(r4);
        r3.append("  |->Author     : ");
        r3.append(getAuthor());
        r3.append(r5);
        r3.append(r4);
        r3.append("  |->Copyright  : ");
        r3.append(getCopyRight());
        r3.append(r5);
        r3.append(r4);
        r3.append("  |->Description: ");
        r3.append(getComment());
        r3.append(r5);
        r3.append(r4);
        r3.append("  |->Rating     :");
        r3.append(getRating());
        r3.append(r5);
        return r3.toString();
    }

    public void setAuthor(String r3) throws IllegalArgumentException {
        setStringValue(KEY_AUTHOR, r3);
    }

    public void setComment(String r3) throws IllegalArgumentException {
        setStringValue(KEY_DESCRIPTION, r3);
    }

    public void setCopyright(String r3) throws IllegalArgumentException {
        setStringValue(KEY_COPYRIGHT, r3);
    }

    public void setRating(String r3) throws IllegalArgumentException {
        setStringValue(KEY_RATING, r3);
    }

    public void setTitle(String r3) throws IllegalArgumentException {
        setStringValue(KEY_TITLE, r3);
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer, org.jaudiotagger.audio.asf.io.WriteableChunk
    public long writeInto(OutputStream r6) throws IOException {
        long r3 = getCurrentAsfChunkSize();
        r6.write(getGuid().getBytes());
        Utils.writeUINT64(getCurrentAsfChunkSize(), r6);
        Utils.writeUINT16((getTitle().length() * 2) + 2, r6);
        Utils.writeUINT16((getAuthor().length() * 2) + 2, r6);
        Utils.writeUINT16((getCopyRight().length() * 2) + 2, r6);
        Utils.writeUINT16((getComment().length() * 2) + 2, r6);
        Utils.writeUINT16((getRating().length() * 2) + 2, r6);
        String r4 = getTitle();
        Charset r5 = AsfHeader.ASF_CHARSET;
        r6.write(Utils.getBytes(r4, r5));
        byte[] r7 = AsfHeader.ZERO_TERM;
        r6.write(r7);
        r6.write(Utils.getBytes(getAuthor(), r5));
        r6.write(r7);
        r6.write(Utils.getBytes(getCopyRight(), r5));
        r6.write(r7);
        r6.write(Utils.getBytes(getComment(), r5));
        r6.write(r7);
        r6.write(Utils.getBytes(getRating(), r5));
        r6.write(r7);
        return r3;
    }

    public ContentDescription(long r3, BigInteger r4) {
        super(ContainerType.CONTENT_DESCRIPTION, r3, r4);
    }
}
