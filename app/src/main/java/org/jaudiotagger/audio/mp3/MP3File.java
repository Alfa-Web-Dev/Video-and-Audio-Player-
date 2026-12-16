package org.jaudiotagger.audio.mp3;

import com.google.common.io.a;
import com.google.firebase.sessions.c;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.io.path.p;
import okio.f;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.b;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.NoWritePermissionsException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.exceptions.UnableToModifyFileException;
import org.jaudiotagger.audio.generic.Permissions;
import org.jaudiotagger.logging.AbstractTagDisplayFormatter;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.logging.Hex;
import org.jaudiotagger.logging.PlainTextTagDisplayFormatter;
import org.jaudiotagger.logging.XMLTagDisplayFormatter;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3v11Tag;
import org.jaudiotagger.tag.id3.ID3v1Tag;
import org.jaudiotagger.tag.id3.ID3v22Tag;
import org.jaudiotagger.tag.id3.ID3v23Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;
import org.jaudiotagger.tag.lyrics3.AbstractLyrics3;
import org.jaudiotagger.tag.reference.ID3V2Version;

/* JADX INFO: loaded from: classes7.dex */
public class MP3File extends AudioFile {
    public static final int LOAD_ALL = 14;
    public static final int LOAD_IDV1TAG = 2;
    public static final int LOAD_IDV2TAG = 4;
    public static final int LOAD_LYRICS3 = 8;
    private static final int MINIMUM_FILESIZE = 150;
    protected static AbstractTagDisplayFormatter tagFormatter;
    private ID3v1Tag id3v1tag;
    private ID3v24Tag id3v2Asv24tag;
    private AbstractID3v2Tag id3v2tag;
    private AbstractLyrics3 lyrics3tag;

    public MP3File() {
        this.id3v2tag = null;
        this.id3v2Asv24tag = null;
        this.lyrics3tag = null;
        this.id3v1tag = null;
    }

    private MP3AudioHeader checkAudioStart(long r7, MP3AudioHeader r9) throws IOException, InvalidAudioFrameException {
        AudioFile.logger.warning(ErrorMessage.MP3_ID3TAG_LENGTH_INCORRECT.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r7), Hex.asHex(r9.getMp3StartByte())}));
        MP3AudioHeader r3 = new MP3AudioHeader(this.file, 0);
        AudioFile.logger.config("Checking from start:" + r3);
        if (r9.getMp3StartByte() != r3.getMp3StartByte()) goto L6;
        AudioFile.logger.config(ErrorMessage.MP3_START_OF_AUDIO_CONFIRMED.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r3.getMp3StartByte())}));
        return r9;
    L6:
        AudioFile.logger.config(ErrorMessage.MP3_RECALCULATED_POSSIBLE_START_OF_MP3_AUDIO.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r3.getMp3StartByte())}));
        if (r9.getNumberOfFrames() != r3.getNumberOfFrames()) goto L11;
        AudioFile.logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r3.getMp3StartByte())}));
        return r3;
    L11:
        if (isFilePortionNull((int) r7, (int) r9.getMp3StartByte()) == false) goto L13;
        return r9;
    L13:
        MP3AudioHeader r8 = new MP3AudioHeader(this.file, r3.getMp3StartByte() + ((long) r3.mp3FrameHeader.getFrameLength()));
        if (r8.getMp3StartByte() != r9.getMp3StartByte()) goto L18;
        AudioFile.logger.warning(ErrorMessage.MP3_START_OF_AUDIO_CONFIRMED.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r9.getMp3StartByte())}));
        return r9;
    L18:
        if (r8.getNumberOfFrames() != r3.getNumberOfFrames()) goto L21;
        AudioFile.logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r3.getMp3StartByte())}));
        return r3;
    L21:
        AudioFile.logger.warning(ErrorMessage.MP3_RECALCULATED_START_OF_MP3_AUDIO.getMsg(new Object[]{this.file.getPath(), Hex.asHex(r9.getMp3StartByte())}));
        return r9;
    }

    private static void createPlainTextStructureFormatter() {
        tagFormatter = new PlainTextTagDisplayFormatter();
    }

    private static void createXMLStructureFormatter() {
        tagFormatter = new XMLTagDisplayFormatter();
    }

    public static AbstractTagDisplayFormatter getStructureFormatter() {
        return tagFormatter;
    }

    private boolean isFilePortionNull(int r5, int r6) throws IOException {
        AudioFile.logger.config("Checking file portion:" + Hex.asHex(r5) + ":" + Hex.asHex(r6));
        FileChannel r3 = null;
        FileInputStream r4 = new FileInputStream(this.file);     // Catch: Throwable -> L15
        r3 = r4.getChannel();     // Catch: Throwable -> L11
        r3.position(r5);     // Catch: Throwable -> L11
        ByteBuffer r7 = ByteBuffer.allocateDirect(r6 - r5);     // Catch: Throwable -> L11
        r3.read(r7);     // Catch: Throwable -> L11
    L6:
        if (r7.hasRemaining() == false) goto L13;
        if (r7.get() == 0) goto L6;
        r3.close();
        r4.close();
        return false;
    L13:
        r3.close();
        r4.close();
        return true;
    L11:
        th = th;
    L17:
        if (r3 == null) goto L19;
        r3.close();
    L19:
        if (r4 == null) goto L21;
        r4.close();
    L21:
        throw th;
    L15:
        th = th;
        r4 = null;
        goto L17
    }

    private void readLyrics3Tag(File r3, RandomAccessFile r4, int r5) throws IOException {
    }

    private void readV1Tag(File r3, RandomAccessFile r4, int r5) throws IOException {
        if ((r5 & 2) == 0) goto L18;
        AudioFile.logger.finer("Attempting to read id3v1tags");
        this.id3v1tag = new ID3v11Tag(r4, r3.getName());     // Catch: TagNotFoundException -> L7
    L16:
    L12:
        AudioFile.logger.config("No id3v1 tag found");
        return;
    L9:
        if (this.id3v1tag != null) goto L19;
        this.id3v1tag = new ID3v1Tag(r4, r3.getName());     // Catch: TagNotFoundException -> L12
        return;
    L19:
        return;
    L7:
        AudioFile.logger.config("No ids3v11 tag found");
        goto L16
    }

    private void readV2Tag(File r21, int r22, int r23) throws IOException, TagException {
        if (r23 < 10) goto L83;
        String r10 = "Attempting to read id3v2tags";
        AudioFile.logger.finer("Attempting to read id3v2tags");
        File r12 = r21;
        FileInputStream r11 = new FileInputStream(r12);     // Catch: Throwable -> L22 IOException -> L86
        goto L24
    L103:
        FileChannel r13 = r11.getChannel();     // Catch: Throwable -> L18 IOException -> L20
        r10 = "Attempting to read id3v2tags";
        ByteBuffer r3 = r13.map(FileChannel.MapMode.READ_ONLY, 0, r23);     // Catch: Throwable -> L15 IOException -> L85
        r13.close();
    L13:
        r11.close();
    L14:
        ByteBuffer r9 = r3;
        r9.rewind();     // Catch: Throwable -> L35
        if ((r22 & 4) == 0) goto L48;
        AudioFile.logger.config(r10);     // Catch: Throwable -> L35
        setID3v2Tag(new ID3v24Tag(r9, r12.getName()));     // Catch: Throwable -> L35 TagNotFoundException -> L37
    L100:
    L42:
        AudioFile.logger.config("No id3v23 tag found");     // Catch: Throwable -> L35
    L96:
    L47:
        AudioFile.logger.config("No id3v22 tag found");     // Catch: Throwable -> L35
        goto L48
    L44:
        if (this.id3v2tag != null) goto L48;
        setID3v2Tag(new ID3v22Tag(r9, r12.getName()));     // Catch: Throwable -> L35 TagNotFoundException -> L47
    L39:
        if (this.id3v2tag != null) goto L96;
        setID3v2Tag(new ID3v23Tag(r9, r12.getName()));     // Catch: Throwable -> L35 TagNotFoundException -> L42
    L37:
        AudioFile.logger.config("No id3v24 tag found");     // Catch: Throwable -> L35
    L48:
        r9.clear();
        if (r9.isDirect() == true) goto L51;
        return;
    L51:
        if (TagOptionSingleton.getInstance().isAndroid() == true) goto L110;
        Object r4 = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", null).invoke(r9, null);     // Catch: NoSuchMethodException -> L56 IllegalAccessException -> L58 InvocationTargetException -> L59 ClassNotFoundException -> L61
        if (r4 == null) goto L111;
        r4.getClass().getMethod("clean", null).invoke(r4, null);     // Catch: NoSuchMethodException -> L56 IllegalAccessException -> L58 InvocationTargetException -> L59 ClassNotFoundException -> L61
    L115:
        return;
    L111:
        return;
    L61:
        AudioFile.logger.severe("Could not load sun.nio.ch.DirectBuffer.");
        return;
    L58:
        AudioFile.logger.severe("Could not invoke DirectBuffer method - illegal access");
        return;
    L56:
        e = move-exception;
        AudioFile.logger.severe("Could not invoke DirectBuffer method - " + e.getMessage());
        return;
    L59:
        AudioFile.logger.severe("Could not invoke DirectBuffer method - target exception");
        return;
    L110:
        return;
    L35:
        th = move-exception;
        r9.clear();
        if (r9.isDirect() == true) goto L66;
        throw th;
    L66:
        if (TagOptionSingleton.getInstance().isAndroid() == true) goto L117;
        Object r5 = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", null).invoke(r9, null);     // Catch: NoSuchMethodException -> L71 IllegalAccessException -> L73 InvocationTargetException -> L74 ClassNotFoundException -> L76
        if (r5 == null) goto L118;
        r5.getClass().getMethod("clean", null).invoke(r5, null);     // Catch: NoSuchMethodException -> L71 IllegalAccessException -> L73 InvocationTargetException -> L74 ClassNotFoundException -> L76
    L122:
        throw th;
    L118:
        throw th;
    L76:
        AudioFile.logger.severe("Could not load sun.nio.ch.DirectBuffer.");
        throw th;
    L73:
        AudioFile.logger.severe("Could not invoke DirectBuffer method - illegal access");
        throw th;
    L71:
        e = move-exception;
        AudioFile.logger.severe("Could not invoke DirectBuffer method - " + e.getMessage());
        throw th;
    L74:
        AudioFile.logger.severe("Could not invoke DirectBuffer method - target exception");
        throw th;
    L117:
        throw th;
    L26:
        r3 = ByteBuffer.allocate(r23);     // Catch: Throwable -> L15
        r13.read(r3, 0);     // Catch: Throwable -> L15
        r13.close();
        if (r11 == null) goto L14;
    L17:
        r10 = "Attempting to read id3v2tags";
    L15:
        th = th;
        FileChannel r14 = r13;
    L78:
        if (r14 == null) goto L80;
        r14.close();
    L80:
        if (r11 == null) goto L82;
        r11.close();
    L82:
        throw th;
    L18:
        th = th;
        r14 = null;
    L21:
        r13 = null;
    L24:
        r11 = null;
    L25:
        r12 = r21;
    L22:
        th = th;
        r14 = null;
        r11 = null;
        goto L78
    L83:
        AudioFile.logger.config("Not enough room for valid id3v2 tag:" + r23);
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public void commit() throws CannotWriteException {
        save();     // Catch: TagException -> L4 IOException -> L7 UnableToModifyFileException -> L10
        return;
    L10:
        e = move-exception;
        throw new NoWritePermissionsException(e);
    L7:
        e = move-exception;
        throw new CannotWriteException(e);
    L4:
        e = move-exception;
        throw new CannotWriteException(e);
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public Tag createDefaultTag() {
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V24) goto L7;
        return new ID3v24Tag();
    L7:
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V23) goto L11;
        return new ID3v23Tag();
    L11:
        if (TagOptionSingleton.getInstance().getID3V2Version() != ID3V2Version.ID3_V22) goto L15;
        return new ID3v22Tag();
    L15:
        return new ID3v24Tag();
    }

    public void delete(AbstractTag r4) throws FileNotFoundException, IOException {
        RandomAccessFile r3 = new RandomAccessFile(this.file, "rw");
        r4.delete(r3);
        r3.close();
        if ((r4 instanceof ID3v1Tag) == false) goto L6;
        this.id3v1tag = null;
    L6:
        if ((r4 instanceof AbstractID3v2Tag) == false) goto L9;
        this.id3v2tag = null;
        return;
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public String displayStructureAsPlainText() {
        createPlainTextStructureFormatter();
        tagFormatter.openHeadingElement("file", getFile().getAbsolutePath());
        if (getID3v1Tag() == null) goto L6;
        getID3v1Tag().createStructure();
    L6:
        if (getID3v2Tag() == null) goto L8;
        getID3v2Tag().createStructure();
    L8:
        tagFormatter.closeHeadingElement("file");
        return tagFormatter.toString();
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public String displayStructureAsXML() {
        createXMLStructureFormatter();
        tagFormatter.openHeadingElement("file", getFile().getAbsolutePath());
        if (getID3v1Tag() == null) goto L6;
        getID3v1Tag().createStructure();
    L6:
        if (getID3v2Tag() == null) goto L8;
        getID3v2Tag().createStructure();
    L8:
        tagFormatter.closeHeadingElement("file");
        return tagFormatter.toString();
    }

    public File extractID3v2TagDataIntoFile(File r5) throws TagNotFoundException, IOException {
        int r3 = (int) ((MP3AudioHeader) this.audioHeader).getMp3StartByte();
        if (r3 < 0) goto L7;
        FileInputStream r4 = new FileInputStream(this.file);
        FileChannel r6 = r4.getChannel();
        ByteBuffer r7 = ByteBuffer.allocate(r3);
        r6.read(r7);
        FileOutputStream r8 = new FileOutputStream(r5);
        r8.write(r7.array());
        r8.close();
        r6.close();
        r4.close();
        return r5;
    L7:
        throw new TagNotFoundException("There is no ID3v2Tag data in this file");
    }

    public byte[] getHash(String r3) throws NoSuchAlgorithmException, InvalidAudioFrameException, IOException {
        return getHash(r3, 32768);
    }

    public ID3v1Tag getID3v1Tag() {
        return this.id3v1tag;
    }

    public AbstractID3v2Tag getID3v2Tag() {
        return this.id3v2tag;
    }

    public ID3v24Tag getID3v2TagAsv24() {
        return this.id3v2Asv24tag;
    }

    public MP3AudioHeader getMP3AudioHeader() {
        return (MP3AudioHeader) getAudioHeader();
    }

    public long getMP3StartByte(File r6) throws InvalidAudioFrameException, IOException {
        long r3 = AbstractID3v2Tag.getV2TagSizeIfExists(r6);
        MP3AudioHeader r4 = new MP3AudioHeader(r6, r3);
        if (r3 == r4.getMp3StartByte()) goto L6;
        AudioFile.logger.config("First header found after tag:" + r4);
        r4 = checkAudioStart(r3, r4);
    L6:
        return r4.getMp3StartByte();
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public Tag getTagAndConvertOrCreateAndSetDefault() {
        Tag r3 = getTagOrCreateDefault();
        AbstractID3v2Tag r4 = convertID3Tag((AbstractID3v2Tag) r3, TagOptionSingleton.getInstance().getID3V2Version());
        if (r4 == null) goto L5;
        setTag(r4);
    L7:
        return getTag();
    L5:
        setTag(r3);
        goto L7
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public Tag getTagOrCreateDefault() {
        AbstractID3v2Tag r3 = getID3v2Tag();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return createDefaultTag();
    }

    public boolean hasID3v1Tag() {
        if (this.id3v1tag == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasID3v2Tag() {
        if (this.id3v2tag == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void precheck(File r5) throws IOException {
        Path r3 = c.a(r5);
        if (p.a(r3, new LinkOption[0]) == true) goto L5;
        Logger r4 = AudioFile.logger;
        ErrorMessage r6 = ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND;
        r4.severe(r6.getMsg(new Object[]{r5.getName()}));
        throw new IOException(r6.getMsg(new Object[]{r5.getName()}));
    L5:
        if (TagOptionSingleton.getInstance().isCheckIsWritable() == false) goto L12;
        if (b.a(r3) == true) goto L12;
        AudioFile.logger.severe(Permissions.displayPermissions(r3));
        Logger r7 = AudioFile.logger;
        ErrorMessage r8 = ErrorMessage.GENERAL_WRITE_FAILED;
        r7.severe(r8.getMsg(new Object[]{r5.getName()}));
        throw new IOException(r8.getMsg(new Object[]{r5.getName()}));
    L12:
        if (r5.length() <= 150) goto L14;
        return;
    L14:
        Logger r9 = AudioFile.logger;
        ErrorMessage r10 = ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_IS_TOO_SMALL;
        r9.severe(r10.getMsg(new Object[]{r5.getName()}));
        throw new IOException(r10.getMsg(new Object[]{r5.getName()}));
    }

    public void save() throws IOException, TagException {
        save(this.file);
    }

    public void setID3v1Tag(ID3v1Tag r3) {
        AudioFile.logger.config("setting tagv1:v1 tag");
        this.id3v1tag = r3;
    }

    public void setID3v2Tag(AbstractTag r3) {
        this.id3v2tag = new ID3v24Tag(r3);
    }

    public void setID3v2TagOnly(AbstractID3v2Tag r3) {
        this.id3v2tag = r3;
        this.id3v2Asv24tag = null;
    }

    @Override // org.jaudiotagger.audio.AudioFile
    public void setTag(Tag r3) {
        this.tag = r3;
        if ((r3 instanceof ID3v1Tag) == false) goto L6;
        setID3v1Tag((ID3v1Tag) r3);
        return;
    L6:
        setID3v2Tag((AbstractID3v2Tag) r3);
    }

    public byte[] getHash(int r3) throws NoSuchAlgorithmException, InvalidAudioFrameException, IOException {
        return getHash(SameMD5.TAG, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public void save(File r10) throws IOException {
        File r11 = r10.getAbsoluteFile();
        Logger r3 = AudioFile.logger;
        String r4 = "Saving  : " + r11.getPath();
        r3.config(r4);
        precheck(r11);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
    L11:
        th = th;
        r5 = r4;
    L50:
        if (r5 == 0) goto L52;
        r5.close();
    L52:
        throw th;
    L25:
        e = move-exception;
        FileNotFoundException e3 = e;
    L48:
        AudioFile.logger.log(Level.SEVERE, ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE_FILE_NOT_FOUND.getMsg(new Object[]{r11.getName()}), e3);     // Catch: Throwable -> L11
        throw e3;     // Catch: Throwable -> L11
    L23:
        e = move-exception;
        IOException e4 = e;
    L46:
        AudioFile.logger.log(Level.SEVERE, ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE.getMsg(new Object[]{r11.getName(), e4.getMessage()}), e4);     // Catch: Throwable -> L11
        throw e4;     // Catch: Throwable -> L11
    L21:
        e = move-exception;
        RuntimeException e5 = e;
    L44:
        AudioFile.logger.log(Level.SEVERE, ErrorMessage.GENERAL_WRITE_FAILED_BECAUSE.getMsg(new Object[]{r11.getName(), e5.getMessage()}), e5);     // Catch: Throwable -> L11
        throw e5;     // Catch: Throwable -> L11
    L19:
        th = th;
        goto L50
    L5:
        if (TagOptionSingleton.getInstance().isId3v2Save() == true) goto L7;
    L30:
        RandomAccessFile r6 = new RandomAccessFile(r11, "rw");     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
    L32:
        if (TagOptionSingleton.getInstance().isLyrics3Save() == false) goto L37;
        AbstractLyrics3 r7 = this.lyrics3tag;     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        if (r7 == null) goto L37;
        r7.write(r6);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
    L37:
        if (TagOptionSingleton.getInstance().isId3v1Save() == false) goto L42;
        AudioFile.logger.config("Processing ID3v1");     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        if (this.id3v1tag != null) goto L41;
        AudioFile.logger.config("Deleting ID3v1");     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        new ID3v1Tag().delete(r6);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        goto L42
    L41:
        AudioFile.logger.config("Saving ID3v1");     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        this.id3v1tag.write(r6);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
    L42:
        r6.close();
        return;
    L7:
        if (this.id3v2tag != null) goto L27;
        RandomAccessFile r8 = new RandomAccessFile(r11, "rw");     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        new ID3v24Tag().delete(r8);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        new ID3v23Tag().delete(r8);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        new ID3v22Tag().delete(r8);     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        AudioFile.logger.config("Deleting ID3v2 tag:" + r11.getName());     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        r8.close();     // Catch: Throwable -> L11 RuntimeException -> L13 IOException -> L15 FileNotFoundException -> L17
        r5 = r8;
    L17:
        e3 = e;
    L15:
        e4 = e;
    L13:
        e5 = e;
        goto L44
    L27:
        AudioFile.logger.config("Writing ID3v2 tag:" + r11.getName());     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        MP3AudioHeader r9 = (MP3AudioHeader) getAudioHeader();     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        long r12 = r9.getMp3StartByte();     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        long r13 = this.id3v2tag.write(r11, r12);     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        if (r12 == r13) goto L30;
        AudioFile.logger.config("New mp3 start byte: " + r13);     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        r9.setMp3StartByte(r13);     // Catch: Throwable -> L19 RuntimeException -> L21 IOException -> L23 FileNotFoundException -> L25
        goto L30
    }

    public void setID3v2Tag(AbstractID3v2Tag r3) {
        this.id3v2tag = r3;
        if ((r3 instanceof ID3v24Tag) == false) goto L6;
        this.id3v2Asv24tag = (ID3v24Tag) r3;
        return;
    L6:
        this.id3v2Asv24tag = new ID3v24Tag(r3);
    }

    public byte[] getHash() throws NoSuchAlgorithmException, InvalidAudioFrameException, IOException {
        return getHash(SameMD5.TAG, 32768);
    }

    public void setID3v1Tag(Tag r3) {
        AudioFile.logger.config("setting tagv1:v1 tag");
        this.id3v1tag = (ID3v1Tag) r3;
    }

    public byte[] getHash(String r10, int r11) throws InvalidAudioFrameException, IOException, NoSuchAlgorithmException {
        File r3 = getFile();
        long r4 = getMP3StartByte(r3);
        if (hasID3v1Tag() == false) goto L5;
        int r5 = getID3v1Tag().getSize();
    L6:
        InputStream r6 = f.a(a.a(r3.getAbsolutePath(), new String[0]), new OpenOption[0]);
        byte[] r7 = new byte[r11];
        MessageDigest r12 = MessageDigest.getInstance(r10);
        r6.skip(r4);
        long r8 = (r3.length() - r4) - ((long) r5);
        int r9 = r11;
    L8:
        if (r9 > r8) goto L10;
        r12.update(r7, 0, r6.read(r7));
        r9 = r9 + r11;
        goto L8
    L10:
        r12.update(r7, 0, r6.read(r7, 0, (((int) r8) - r9) + r11));
        return r12.digest();
    L5:
        r5 = 0;
        goto L6
    }

    public void setID3v1Tag(AbstractTag r3) {
        AudioFile.logger.config("setting tagv1:abstract");
        this.id3v1tag = new ID3v11Tag(r3);
    }

    public MP3File(String r3) throws IOException, TagException, ReadOnlyFileException, CannotReadException, InvalidAudioFrameException {
        this(new File(r3));
    }

    public MP3File(File r3, int r4) throws IOException, TagException, ReadOnlyFileException, CannotReadException, InvalidAudioFrameException {
        this(r3, r4, false);
    }

    public MP3File(File r6, int r7, boolean r8) throws IOException, TagException, ReadOnlyFileException, CannotReadException, InvalidAudioFrameException {
        RandomAccessFile r3 = null;
        this.id3v2tag = null;
        this.id3v2Asv24tag = null;
        this.lyrics3tag = null;
        this.id3v1tag = null;
        this.file = r6;     // Catch: Throwable -> L6
        RandomAccessFile r4 = checkFilePermissions(r6, r8);     // Catch: Throwable -> L6
        long r5 = AbstractID3v2Tag.getV2TagSizeIfExists(r6);     // Catch: Throwable -> L6
        AudioFile.logger.config("TagHeaderSize:" + Hex.asHex(r5));     // Catch: Throwable -> L6
        MP3AudioHeader r9 = new MP3AudioHeader(r6, r5);     // Catch: Throwable -> L6
        this.audioHeader = r9;     // Catch: Throwable -> L6
        if (r5 == r9.getMp3StartByte()) goto L8;
        AudioFile.logger.config("First header found after tag:" + this.audioHeader);     // Catch: Throwable -> L6
        this.audioHeader = checkAudioStart(r5, (MP3AudioHeader) this.audioHeader);     // Catch: Throwable -> L6
    L8:
        readV1Tag(r6, r4, r7);     // Catch: Throwable -> L6
        readV2Tag(r6, r7, (int) ((MP3AudioHeader) this.audioHeader).getMp3StartByte());     // Catch: Throwable -> L6
        if (getID3v2Tag() == null) goto L11;
        this.tag = getID3v2Tag();     // Catch: Throwable -> L6
    L14:
        if (r4 == null) goto L21;
        r4.close();
        return;
    L21:
        return;
    L11:
        ID3v1Tag r10 = this.id3v1tag;     // Catch: Throwable -> L6
        if (r10 == null) goto L14;
        this.tag = r10;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        if (0 == 0) goto L19;
        r3.close();
    L19:
        throw th;
    }

    public MP3File(File r3) throws IOException, TagException, ReadOnlyFileException, CannotReadException, InvalidAudioFrameException {
        this(r3, 14);
    }
}
