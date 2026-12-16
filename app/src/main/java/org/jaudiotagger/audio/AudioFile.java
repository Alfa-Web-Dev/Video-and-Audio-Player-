package org.jaudiotagger.audio;

import com.google.firebase.sessions.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.logging.Logger;
import org.jaudiotagger.audio.dsf.Dsf;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.exceptions.NoReadPermissionsException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.generic.Permissions;
import org.jaudiotagger.audio.real.RealTag;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.aiff.AiffTag;
import org.jaudiotagger.tag.asf.AsfTag;
import org.jaudiotagger.tag.flac.FlacTag;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.ID3v22Tag;
import org.jaudiotagger.tag.id3.ID3v23Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;
import org.jaudiotagger.tag.mp4.Mp4Tag;
import org.jaudiotagger.tag.reference.ID3V2Version;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;
import org.jaudiotagger.tag.wav.WavTag;

/* JADX INFO: loaded from: classes7.dex */
public class AudioFile {
    public static Logger logger;
    protected AudioHeader audioHeader;
    protected String extension;
    protected File file;
    protected Tag tag;

    /* JADX INFO: renamed from: org.jaudiotagger.audio.AudioFile$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version = null;

        static {
            int[] r3 = new int[ID3V2Version.values().length];
            $SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version = r3;
            r3[ID3V2Version.ID3_V22.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[ID3V2Version.ID3_V23.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[ID3V2Version.ID3_V24.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio");
    }

    public AudioFile() {
    }

    public static String getBaseFilename(File r3) {
        int r4 = r3.getName().toLowerCase().lastIndexOf(".");
        if (r4 <= 0) goto L7;
        return r3.getName().substring(0, r4);
    L7:
        return r3.getName();
    }

    public void checkFileExists(File r4) throws FileNotFoundException {
        logger.config("Reading file:path" + r4.getPath() + ":abs:" + r4.getAbsolutePath());
        if (r4.exists() == false) goto L5;
        return;
    L5:
        logger.severe("Unable to find:" + r4.getPath());
        throw new FileNotFoundException(ErrorMessage.UNABLE_TO_FIND_FILE.getMsg(new Object[]{r4.getPath()}));
    }

    protected RandomAccessFile checkFilePermissions(File r3, boolean r4) throws ReadOnlyFileException, FileNotFoundException, CannotReadException {
        Path r5 = c.a(r3);
        checkFileExists(r3);
        if (r4 == false) goto L11;
        if (a.a(r5) == true) goto L7;
        logger.severe("Unable to read file:" + r5);
        logger.severe(Permissions.displayPermissions(r5));
        throw new NoReadPermissionsException(ErrorMessage.GENERAL_READ_FAILED_DO_NOT_HAVE_PERMISSION_TO_READ_FILE.getMsg(new Object[]{r5}));
    L7:
        return new RandomAccessFile(r3, "r");
    L11:
        if (TagOptionSingleton.getInstance().isCheckIsWritable() == false) goto L18;
        if (b.a(r5) == true) goto L18;
        logger.severe(Permissions.displayPermissions(c.a(r3)));
        logger.severe(Permissions.displayPermissions(r5));
        throw new ReadOnlyFileException(ErrorMessage.NO_PERMISSIONS_TO_WRITE_TO_FILE.getMsg(new Object[]{r5}));
    L18:
        return new RandomAccessFile(r3, "rw");
    }

    public void commit() throws CannotWriteException {
        AudioFileIO.write(this);
    }

    public AbstractID3v2Tag convertID3Tag(AbstractID3v2Tag r5, ID3V2Version r6) {
        if ((r5 instanceof ID3v24Tag) == false) goto L13;
        int r7 = AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[r6.ordinal()];
        if (r7 == 1) goto L11;
        if (r7 == 2) goto L9;
        return null;
    L9:
        return new ID3v23Tag((ID3v24Tag) r5);
    L11:
        return new ID3v22Tag((ID3v24Tag) r5);
    L13:
        if ((r5 instanceof ID3v23Tag) == false) goto L23;
        int r8 = AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[r6.ordinal()];
        if (r8 == 1) goto L21;
        if (r8 == 3) goto L19;
        return null;
    L19:
        return new ID3v24Tag((ID3v23Tag) r5);
    L21:
        return new ID3v22Tag((ID3v23Tag) r5);
    L23:
        if ((r5 instanceof ID3v22Tag) == false) goto L32;
        int r9 = AnonymousClass1.$SwitchMap$org$jaudiotagger$tag$reference$ID3V2Version[r6.ordinal()];
        if (r9 == 2) goto L31;
        if (r9 == 3) goto L29;
        return null;
    L29:
        return new ID3v24Tag((ID3v22Tag) r5);
    L31:
        return new ID3v23Tag((ID3v22Tag) r5);
    L32:
        return null;
    }

    public Tag createDefaultTag() {
        if (SupportedFileFormat.FLAC.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L7;
        return new FlacTag(VorbisCommentTag.createNewTag(), new ArrayList());
    L7:
        if (SupportedFileFormat.OGG.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L11;
        return VorbisCommentTag.createNewTag();
    L11:
        if (SupportedFileFormat.MP4.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L15;
        return new Mp4Tag();
    L15:
        if (SupportedFileFormat.M4A.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L19;
        return new Mp4Tag();
    L19:
        if (SupportedFileFormat.M4P.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L23;
        return new Mp4Tag();
    L23:
        if (SupportedFileFormat.WMA.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L27;
        return new AsfTag();
    L27:
        if (SupportedFileFormat.WAV.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L31;
        return new WavTag(TagOptionSingleton.getInstance().getWavOptions());
    L31:
        if (SupportedFileFormat.RA.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L35;
        return new RealTag();
    L35:
        if (SupportedFileFormat.RM.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L39;
        return new RealTag();
    L39:
        if (SupportedFileFormat.AIF.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L43;
        return new AiffTag();
    L43:
        if (SupportedFileFormat.AIFC.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L47;
        return new AiffTag();
    L47:
        if (SupportedFileFormat.AIFF.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L51;
        return new AiffTag();
    L51:
        if (SupportedFileFormat.DSF.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46) + 1)) == false) goto L55;
        return Dsf.createDefaultTag();
    L55:
        throw new RuntimeException("Unable to create default tag for this file format");
    }

    public void delete() throws CannotReadException, CannotWriteException {
        AudioFileIO.delete(this);
    }

    public String displayStructureAsPlainText() {
        return "";
    }

    public String displayStructureAsXML() {
        return "";
    }

    public AudioHeader getAudioHeader() {
        return this.audioHeader;
    }

    public String getExt() {
        return this.extension;
    }

    public File getFile() {
        return this.file;
    }

    public Tag getTag() {
        return this.tag;
    }

    public Tag getTagAndConvertOrCreateAndSetDefault() {
        Tag r3 = getTagOrCreateDefault();
        if ((r3 instanceof AbstractID3v2Tag) == false) goto L8;
        AbstractID3v2Tag r4 = convertID3Tag((AbstractID3v2Tag) r3, TagOptionSingleton.getInstance().getID3V2Version());
        if (r4 == null) goto L7;
        setTag(r4);
    L10:
        return getTag();
    L7:
        setTag(r3);
        goto L10
    L8:
        setTag(r3);
        goto L10
    }

    public Tag getTagOrCreateAndSetDefault() {
        Tag r3 = getTagOrCreateDefault();
        setTag(r3);
        return r3;
    }

    public Tag getTagOrCreateDefault() {
        Tag r3 = getTag();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return createDefaultTag();
    }

    public void setExt(String r3) {
        this.extension = r3;
    }

    public void setFile(File r3) {
        this.file = r3;
    }

    public void setTag(Tag r3) {
        this.tag = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("AudioFile ");
        r3.append(getFile().getAbsolutePath());
        r3.append("  --------\n");
        r3.append(this.audioHeader.toString());
        r3.append("\n");
        Tag r4 = this.tag;
        if (r4 != null) goto L5;
        String r5 = "";
    L6:
        r3.append(r5);
        r3.append("\n-------------------");
        return r3.toString();
    L5:
        r5 = r4.toString();
        goto L6
    }

    public AudioFile(File r3, AudioHeader r4, Tag r5) {
        this.file = r3;
        this.audioHeader = r4;
        this.tag = r5;
    }

    public AudioFile(String r3, AudioHeader r4, Tag r5) {
        this.file = new File(r3);
        this.audioHeader = r4;
        this.tag = r5;
    }
}
