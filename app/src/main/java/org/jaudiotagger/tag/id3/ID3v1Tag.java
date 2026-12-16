package org.jaudiotagger.tag.id3;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.reference.GenreTypes;

/* JADX INFO: loaded from: classes5.dex */
public class ID3v1Tag extends AbstractID3v1Tag implements Tag {
    protected static final int BYTE_TO_UNSIGNED = 255;
    protected static final int FIELD_COMMENT_LENGTH = 30;
    protected static final int FIELD_COMMENT_POS = 97;
    protected static final int GENRE_UNDEFINED = 255;
    private static final byte MAJOR_VERSION = 0;
    private static final byte RELEASE = 1;
    private static final byte REVISION = 0;
    protected static final String TYPE_COMMENT = "comment";
    static EnumMap<FieldKey, ID3v1FieldKey> tagFieldToID3v1Field;
    protected String album;
    protected String artist;
    protected String comment;
    protected byte genre;
    protected String title;
    protected String year;

    /* JADX INFO: renamed from: org.jaudiotagger.tag.id3.ID3v1Tag$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jaudiotagger$tag$FieldKey = null;

        static {
            int[] r3 = new int[FieldKey.values().length];
            $SwitchMap$org$jaudiotagger$tag$FieldKey = r3;
            r3[FieldKey.ARTIST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$org$jaudiotagger$tag$FieldKey[FieldKey.ALBUM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$org$jaudiotagger$tag$FieldKey[FieldKey.TITLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$org$jaudiotagger$tag$FieldKey[FieldKey.GENRE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$org$jaudiotagger$tag$FieldKey[FieldKey.YEAR.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$org$jaudiotagger$tag$FieldKey[FieldKey.COMMENT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
        EnumMap<FieldKey, ID3v1FieldKey> r3 = new EnumMap(FieldKey.class);
        tagFieldToID3v1Field = r3;
        r3.put(FieldKey.ARTIST, ID3v1FieldKey.ARTIST);
        tagFieldToID3v1Field.put(FieldKey.ALBUM, ID3v1FieldKey.ALBUM);
        tagFieldToID3v1Field.put(FieldKey.TITLE, ID3v1FieldKey.TITLE);
        tagFieldToID3v1Field.put(FieldKey.TRACK, ID3v1FieldKey.TRACK);
        tagFieldToID3v1Field.put(FieldKey.YEAR, ID3v1FieldKey.YEAR);
        tagFieldToID3v1Field.put(FieldKey.GENRE, ID3v1FieldKey.GENRE);
        tagFieldToID3v1Field.put(FieldKey.COMMENT, ID3v1FieldKey.COMMENT);
    }

    public ID3v1Tag() {
        this.album = "";
        this.artist = "";
        this.comment = "";
        this.title = "";
        this.year = "";
        this.genre = -1;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(TagField r3) {
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createCompilationField(boolean r3) throws KeyNotFoundException, FieldDataInvalidException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createField(FieldKey r3, String... r4) {
        String r5 = r4[0];
        if (r3 == null) goto L11;
        ID3v1FieldKey r6 = tagFieldToID3v1Field.get(r3);
        if (r6 == null) goto L9;
        return new ID3v1TagField(r6.name(), r5);
    L9:
        throw new KeyNotFoundException(ErrorMessage.INVALID_FIELD_FOR_ID3V1TAG.getMsg(new Object[]{r3.name()}));
    L11:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    public void createStructure() {
        MP3File.getStructureFormatter().openHeadingElement(ViewHierarchyConstants.TAG_KEY, getIdentifier());
        MP3File.getStructureFormatter().addElement("title", this.title);
        MP3File.getStructureFormatter().addElement("artist", this.artist);
        MP3File.getStructureFormatter().addElement("album", this.album);
        MP3File.getStructureFormatter().addElement("year", this.year);
        MP3File.getStructureFormatter().addElement("comment", this.comment);
        MP3File.getStructureFormatter().addElement("genre", this.genre);
        MP3File.getStructureFormatter().closeHeadingElement(ViewHierarchyConstants.TAG_KEY);
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteArtworkField() throws KeyNotFoundException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }

    public void deleteField(FieldKey r3) {
        switch(AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$FieldKey[r3.ordinal()]) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        setComment("");
        return;
    L7:
        setYear("");
        return;
    L9:
        setGenre("");
        return;
    L11:
        setTitle("");
        return;
    L13:
        setAlbum("");
        return;
    L15:
        setArtist("");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r5) {
        if ((r5 instanceof ID3v1Tag) == true) goto L5;
        return false;
    L5:
        ID3v1Tag r3 = (ID3v1Tag) r5;
        if (this.album.equals(r3.album) == true) goto L9;
        return false;
    L9:
        if (this.artist.equals(r3.artist) == true) goto L12;
        return false;
    L12:
        if (this.comment.equals(r3.comment) == true) goto L15;
        return false;
    L15:
        if (this.genre == r3.genre) goto L18;
        return false;
    L18:
        if (this.title.equals(r3.title) == true) goto L21;
        return false;
    L21:
        if (this.year.equals(r3.year) == true) goto L23;
    L26:
        return false;
    L23:
        if (super.equals(r5) == false) goto L26;
        return true;
    }

    public List<TagField> getAlbum() {
        if (getFirstAlbum().length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.ALBUM.name(), getFirstAlbum()));
    L7:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<String> getAll(FieldKey r3) throws KeyNotFoundException {
        ArrayList r4 = new ArrayList();
        r4.add(getFirst(r3.name()));
        return r4;
    }

    public List<TagField> getArtist() {
        if (getFirstArtist().length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.ARTIST.name(), getFirstArtist()));
    L7:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<Artwork> getArtworkList() {
        return Collections.EMPTY_LIST;
    }

    public List<TagField> getComment() {
        if (getFirstComment().length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.COMMENT.name(), getFirstComment()));
    L7:
        return new ArrayList();
    }

    public Charset getEncoding() {
        return StandardCharsets.ISO_8859_1;
    }

    public int getFieldCount() {
        return 6;
    }

    @Override // org.jaudiotagger.tag.Tag
    public int getFieldCountIncludingSubValues() {
        return getFieldCount();
    }

    @Override // org.jaudiotagger.tag.Tag
    public List<TagField> getFields(String r3) {
        if (FieldKey.ARTIST.name().equals(r3) == false) goto L7;
        return getArtist();
    L7:
        if (FieldKey.ALBUM.name().equals(r3) == false) goto L11;
        return getAlbum();
    L11:
        if (FieldKey.TITLE.name().equals(r3) == false) goto L15;
        return getTitle();
    L15:
        if (FieldKey.GENRE.name().equals(r3) == false) goto L19;
        return getGenre();
    L19:
        if (FieldKey.YEAR.name().equals(r3) == false) goto L23;
        return getYear();
    L23:
        if (FieldKey.COMMENT.name().equals(r3) == false) goto L27;
        return getComment();
    L27:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getFirst(String r3) {
        FieldKey r4 = FieldKey.valueOf(r3);
        if (r4 != null) goto L5;
        return "";
    L5:
        return getFirst(r4);
    }

    public String getFirstAlbum() {
        return this.album;
    }

    public String getFirstArtist() {
        return this.artist;
    }

    @Override // org.jaudiotagger.tag.Tag
    public Artwork getFirstArtwork() {
        return null;
    }

    public String getFirstComment() {
        return this.comment;
    }

    public TagField getFirstField(String r3) {
        if (FieldKey.ARTIST.name().equals(r3) == false) goto L6;
        List<TagField> r4 = getArtist();
    L21:
        if (r4 != null) goto L23;
    L26:
        return null;
    L23:
        if (r4.size() <= 0) goto L26;
        return r4.get(0);
    L6:
        if (FieldKey.ALBUM.name().equals(r3) == false) goto L9;
        r4 = getAlbum();
        goto L21
    L9:
        if (FieldKey.TITLE.name().equals(r3) == false) goto L12;
        r4 = getTitle();
        goto L21
    L12:
        if (FieldKey.GENRE.name().equals(r3) == false) goto L15;
        r4 = getGenre();
        goto L21
    L15:
        if (FieldKey.YEAR.name().equals(r3) == false) goto L18;
        r4 = getYear();
        goto L21
    L18:
        if (FieldKey.COMMENT.name().equals(r3) == false) goto L20;
        r4 = getComment();
        goto L21
    L20:
        r4 = null;
        goto L21
    }

    public String getFirstGenre() {
        int r3 = this.genre & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        String r4 = GenreTypes.getInstanceOf().getValueForId(r3);
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4;
    }

    public String getFirstTitle() {
        return this.title;
    }

    public String getFirstTrack() {
        throw new UnsupportedOperationException("ID3v10 cannot store track numbers");
    }

    public String getFirstYear() {
        return this.year;
    }

    public List<TagField> getGenre() {
        FieldKey r3 = FieldKey.GENRE;
        if (getFirst(r3).length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.GENRE.name(), getFirst(r3)));
    L7:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractID3Tag
    public byte getMajorVersion() {
        return 0;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractID3Tag
    public byte getRelease() {
        return 1;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractID3Tag
    public byte getRevision() {
        return 0;
    }

    public String getSubValue(FieldKey r3, int r4, int r5) {
        return getValue(r3, r4);
    }

    public List<TagField> getTitle() {
        FieldKey r3 = FieldKey.TITLE;
        if (getFirst(r3).length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.TITLE.name(), getFirst(r3)));
    L7:
        return new ArrayList();
    }

    public List<TagField> getTrack() {
        throw new UnsupportedOperationException("ID3v10 cannot store track numbers");
    }

    @Override // org.jaudiotagger.tag.Tag
    public String getValue(FieldKey r3, int r4) {
        return getFirst(r3);
    }

    public List<TagField> getYear() {
        FieldKey r3 = FieldKey.YEAR;
        if (getFirst(r3).length() <= 0) goto L7;
        return returnFieldToList(new ID3v1TagField(ID3v1FieldKey.YEAR.name(), getFirst(r3)));
    L7:
        return new ArrayList();
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasCommonFields() {
        return true;
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(FieldKey r3) {
        if (getFirst(r3).length() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isEmpty() {
        if (getFirst(FieldKey.TITLE).length() <= 0) goto L5;
        return false;
    L5:
        if (getFirstArtist().length() <= 0) goto L7;
        return false;
    L7:
        if (getFirstAlbum().length() <= 0) goto L9;
        return false;
    L9:
        if (getFirst(FieldKey.GENRE).length() <= 0) goto L11;
        return false;
    L11:
        if (getFirst(FieldKey.YEAR).length() <= 0) goto L13;
        return false;
    L13:
        if (getFirstComment().length() > 0) goto L22;
        return true;
    L22:
        return false;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public Iterator iterator() {
        return new ID3v1Iterator(this);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r9) throws TagNotFoundException {
        if (seek(r9) == false) goto L22;
        AbstractID3v1Tag.logger.finer(getLoggingFilename() + ":Reading v1 tag");
        byte[] r3 = new byte[128];
        r9.position(0);
        r9.get(r3, 0, 128);
        Charset r4 = StandardCharsets.ISO_8859_1;
        String r10 = new String(r3, 3, 30, r4).trim();
        this.title = r10;
        Matcher r11 = AbstractID3v1Tag.endofStringPattern.matcher(r10);
        if (r11.find() == false) goto L7;
        this.title = this.title.substring(0, r11.start());
    L7:
        String r12 = new String(r3, 33, 30, r4).trim();
        this.artist = r12;
        Matcher r13 = AbstractID3v1Tag.endofStringPattern.matcher(r12);
        if (r13.find() == false) goto L10;
        this.artist = this.artist.substring(0, r13.start());
    L10:
        String r14 = new String(r3, 63, 30, r4).trim();
        this.album = r14;
        Matcher r15 = AbstractID3v1Tag.endofStringPattern.matcher(r14);
        AbstractID3v1Tag.logger.finest(getLoggingFilename() + ":Orig Album is:" + this.comment + ":");
        if (r15.find() == false) goto L13;
        this.album = this.album.substring(0, r15.start());
        AbstractID3v1Tag.logger.finest(getLoggingFilename() + ":Album is:" + this.album + ":");
    L13:
        String r16 = new String(r3, 93, 4, r4).trim();
        this.year = r16;
        Matcher r17 = AbstractID3v1Tag.endofStringPattern.matcher(r16);
        if (r17.find() == false) goto L16;
        this.year = this.year.substring(0, r17.start());
    L16:
        String r18 = new String(r3, 97, 30, r4).trim();
        this.comment = r18;
        Matcher r19 = AbstractID3v1Tag.endofStringPattern.matcher(r18);
        AbstractID3v1Tag.logger.finest(getLoggingFilename() + ":Orig Comment is:" + this.comment + ":");
        if (r19.find() == false) goto L19;
        this.comment = this.comment.substring(0, r19.start());
        AbstractID3v1Tag.logger.finest(getLoggingFilename() + ":Comment is:" + this.comment + ":");
    L19:
        this.genre = r3[127(0x7f, float:1.78E-43)];
        return;
    L22:
        throw new TagNotFoundException(getLoggingFilename() + ":ID3v1 tag not found");
    }

    protected List<TagField> returnFieldToList(ID3v1TagField r3) {
        ArrayList r4 = new ArrayList();
        r4.add(r3);
        return r4;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public boolean seek(ByteBuffer r4) {
        byte[] r3 = new byte[3];
        r4.get(r3, 0, 3);
        return Arrays.equals(r3, AbstractID3v1Tag.TAG_ID);
    }

    public void setAlbum(String r3) {
        if (r3 == null) goto L6;
        this.album = ID3Tags.truncate(r3, 30);
        return;
    L6:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    public void setArtist(String r3) {
        if (r3 == null) goto L6;
        this.artist = ID3Tags.truncate(r3, 30);
        return;
    L6:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    public void setComment(String r3) {
        if (r3 == null) goto L6;
        this.comment = ID3Tags.truncate(r3, 30);
        return;
    L6:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean setEncoding(Charset r3) {
        return true;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        setField(createField(r3, r4));
    }

    public void setGenre(String r3) {
        if (r3 == null) goto L10;
        Integer r4 = GenreTypes.getInstanceOf().getIdForValue(r3);
        if (r4 == null) goto L7;
        this.genre = r4.byteValue();
        return;
    L7:
        this.genre = -1;
        return;
    L10:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    public void setTitle(String r3) {
        if (r3 == null) goto L6;
        this.title = ID3Tags.truncate(r3, 30);
        return;
    L6:
        throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
    }

    public void setYear(String r3) {
        this.year = ID3Tags.truncate(r3, 4);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public void write(RandomAccessFile r8) throws IOException {
        AbstractID3v1Tag.logger.config("Saving ID3v1 tag to file");
        byte[] r3 = new byte[128];
        delete(r8);
        r8.seek(r8.length());
        byte[] r4 = AbstractID3v1Tag.TAG_ID;
        int r5 = 0;
        System.arraycopy(r4, 0, r3, 0, r4.length);
        if (TagOptionSingleton.getInstance().isId3v1SaveTitle() == false) goto L9;
        String r6 = ID3Tags.truncate(this.title, 30);
        int r7 = 0;
    L6:
        if (r7 >= r6.length()) goto L9;
        r3[r7 + 3] = (byte) r6.charAt(r7);
        r7 = r7 + 1;
    L9:
        if (TagOptionSingleton.getInstance().isId3v1SaveArtist() == false) goto L15;
        String r9 = ID3Tags.truncate(this.artist, 30);
        int r10 = 0;
    L12:
        if (r10 >= r9.length()) goto L15;
        r3[r10 + 33] = (byte) r9.charAt(r10);
        r10 = r10 + 1;
    L15:
        if (TagOptionSingleton.getInstance().isId3v1SaveAlbum() == false) goto L21;
        String r11 = ID3Tags.truncate(this.album, 30);
        int r12 = 0;
    L18:
        if (r12 >= r11.length()) goto L21;
        r3[r12 + 63] = (byte) r11.charAt(r12);
        r12 = r12 + 1;
    L21:
        if (TagOptionSingleton.getInstance().isId3v1SaveYear() == false) goto L27;
        String r13 = ID3Tags.truncate(this.year, 4);
        int r14 = 0;
    L24:
        if (r14 >= r13.length()) goto L27;
        r3[r14 + 93] = (byte) r13.charAt(r14);
        r14 = r14 + 1;
    L27:
        if (TagOptionSingleton.getInstance().isId3v1SaveComment() == false) goto L33;
        String r15 = ID3Tags.truncate(this.comment, 30);
    L30:
        if (r5 >= r15.length()) goto L33;
        r3[r5 + 97] = (byte) r15.charAt(r5);
        r5 = r5 + 1;
    L33:
        if (TagOptionSingleton.getInstance().isId3v1SaveGenre() == false) goto L35;
        r3[127(0x7f, float:1.78E-43)] = this.genre;
    L35:
        r8.write(r3);
        AbstractID3v1Tag.logger.config("Saved ID3v1 tag to file");
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(FieldKey r3, String... r4) throws KeyNotFoundException, FieldDataInvalidException {
        setField(r3, r4);
    }

    @Override // org.jaudiotagger.tag.Tag
    public boolean hasField(String r3) {
        return hasField(FieldKey.valueOf(r3.toUpperCase()));
    L4:
        return false;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void addField(Artwork r3) throws FieldDataInvalidException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }

    public void setField(TagField r3) {
        FieldKey r4 = FieldKey.valueOf(r3.getId());
        switch(AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$FieldKey[r4.ordinal()]) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        setComment(r3.toString());
        return;
    L7:
        setYear(r3.toString());
        return;
    L9:
        setGenre(r3.toString());
        return;
    L11:
        setTitle(r3.toString());
        return;
    L13:
        setAlbum(r3.toString());
        return;
    L15:
        setArtist(r3.toString());
    }

    public String getFirst(FieldKey r3) {
        switch(AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$FieldKey[r3.ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L4;
        };
    L4:
        return "";
    L7:
        return getFirstComment();
    L9:
        return getFirstYear();
    L11:
        return getFirstGenre();
    L13:
        return getFirstTitle();
    L15:
        return getFirstAlbum();
    L17:
        return getFirstArtist();
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField createField(Artwork r3) throws FieldDataInvalidException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }

    public ID3v1Tag(ID3v1Tag r3) {
        super(r3);
        this.album = "";
        this.artist = "";
        this.comment = "";
        this.title = "";
        this.year = "";
        this.genre = -1;
        this.album = r3.album;
        this.artist = r3.artist;
        this.comment = r3.comment;
        this.title = r3.title;
        this.year = r3.year;
        this.genre = r3.genre;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void deleteField(String r3) {
        FieldKey r4 = FieldKey.valueOf(r3);
        if (r4 == null) goto L6;
        deleteField(r4);
        return;
    }

    @Override // org.jaudiotagger.tag.Tag
    public void setField(Artwork r3) throws FieldDataInvalidException {
        throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
    }

    @Override // org.jaudiotagger.tag.Tag
    public Iterator<TagField> getFields() {
        throw new UnsupportedOperationException("TODO:Not done yet");
    }

    public List<TagField> getFields(FieldKey r3) {
        switch(AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$FieldKey[r3.ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return new ArrayList();
    L7:
        return getComment();
    L9:
        return getYear();
    L11:
        return getGenre();
    L13:
        return getTitle();
    L15:
        return getAlbum();
    L17:
        return getArtist();
    }

    @Override // org.jaudiotagger.tag.Tag
    public TagField getFirstField(FieldKey r3) {
        List<TagField> r4 = getFields(r3);
        if (r4.size() != 0) goto L5;
        return null;
    L5:
        return r4.get(0);
    }

    public ID3v1Tag(AbstractTag r3) {
        this.album = "";
        this.artist = "";
        this.comment = "";
        this.title = "";
        this.year = "";
        this.genre = -1;
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof ID3v1Tag) == true) goto L13;
        if ((r3 instanceof ID3v11Tag) == false) goto L9;
        ID3v11Tag r4 = (ID3v11Tag) r3;
    L10:
        this.album = r4.album;
        this.artist = r4.artist;
        this.comment = r4.comment;
        this.title = r4.title;
        this.year = r4.year;
        this.genre = r4.genre;
        return;
    L9:
        r4 = new ID3v11Tag(r3);
        goto L10
    L13:
        throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
    }

    public ID3v1Tag(RandomAccessFile r5, String r6) throws TagNotFoundException, IOException {
        this.album = "";
        this.artist = "";
        this.comment = "";
        this.title = "";
        this.year = "";
        this.genre = -1;
        setLoggingFilename(r6);
        FileChannel r7 = r5.getChannel();
        r7.position(r5.length() - 128);
        ByteBuffer r8 = ByteBuffer.allocate(128);
        r7.read(r8);
        r8.flip();
        read(r8);
    }

    public ID3v1Tag(RandomAccessFile r3) throws TagNotFoundException, IOException {
        this(r3, "");
    }
}
