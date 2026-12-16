package org.jaudiotagger.tag;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.dash.DashMediaSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.jaudiotagger.audio.wav.WavOptions;
import org.jaudiotagger.audio.wav.WavSaveOptions;
import org.jaudiotagger.audio.wav.WavSaveOrder;
import org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIPL;
import org.jaudiotagger.tag.id3.framebody.ID3v24FrameBody;
import org.jaudiotagger.tag.lyrics3.Lyrics3v2Fields;
import org.jaudiotagger.tag.options.PadNumberOption;
import org.jaudiotagger.tag.reference.GenreTypes;
import org.jaudiotagger.tag.reference.ID3V2Version;
import org.jaudiotagger.tag.reference.Languages;
import org.jaudiotagger.tag.vorbiscomment.VorbisAlbumArtistReadOptions;
import org.jaudiotagger.tag.vorbiscomment.VorbisAlbumArtistSaveOptions;

/* JADX INFO: loaded from: classes2.dex */
public class TagOptionSingleton {
    private static String DEFAULT;
    private static String defaultOptions;
    private static HashMap<String, TagOptionSingleton> tagOptionTable;
    private boolean checkIsWritable;
    private boolean filenameTagSave;
    private boolean id3v1Save;
    private boolean id3v1SaveAlbum;
    private boolean id3v1SaveArtist;
    private boolean id3v1SaveComment;
    private boolean id3v1SaveGenre;
    private boolean id3v1SaveTitle;
    private boolean id3v1SaveTrack;
    private boolean id3v1SaveYear;
    private byte id3v23DefaultTextEncoding;
    private byte id3v24DefaultTextEncoding;
    private byte id3v24UnicodeTextEncoding;
    private boolean id3v2PaddingCopyTag;
    private boolean id3v2PaddingWillShorten;
    private boolean id3v2Save;
    private ID3V2Version id3v2Version;
    private boolean isAPICDescriptionITunesCompatible;
    private boolean isAndroid;
    private boolean isEncodeUTF16BomAsLittleEndian;
    private boolean isWriteMp3GenresAsText;
    private boolean isWriteMp4GenresAsText;
    private boolean isWriteWavForTwonky;
    private HashMap<Class<? extends ID3v24FrameBody>, LinkedList<String>> keywordMap;
    private String language;
    private boolean lyrics3KeepEmptyFieldIfRead;
    private boolean lyrics3Save;
    private boolean lyrics3SaveEmptyField;
    private HashMap<String, Boolean> lyrics3SaveFieldMap;
    private int numberMP3SyncFrame;
    private boolean originalSavedAfterAdjustingID3v2Padding;
    private PadNumberOption padNumberTotalLength;
    private boolean padNumbers;
    private HashMap<String, String> parenthesisMap;
    private int playerCompatability;
    private boolean preserveFileIdentity;
    private boolean removeTrailingTerminatorOnWrite;
    private HashMap<String, String> replaceWordMap;
    private boolean resetTextEncodingForExistingFrames;
    private byte timeStampFormat;
    private boolean truncateTextWithoutErrors;
    private boolean unsyncTags;
    private VorbisAlbumArtistReadOptions vorbisAlbumArtistReadOptions;
    private VorbisAlbumArtistSaveOptions vorbisAlbumArtistSaveOptions;
    private WavOptions wavOptions;
    private WavSaveOptions wavSaveOptions;
    private WavSaveOrder wavSaveOrder;
    private long writeChunkSize;

    static {
        tagOptionTable = new HashMap();
        DEFAULT = "default";
        defaultOptions = "default";
    }

    private TagOptionSingleton() {
        this.isWriteWavForTwonky = false;
        this.wavOptions = WavOptions.READ_ID3_ONLY;
        this.wavSaveOptions = WavSaveOptions.SAVE_BOTH;
        this.wavSaveOrder = WavSaveOrder.INFO_THEN_ID3;
        this.vorbisAlbumArtistSaveOptions = VorbisAlbumArtistSaveOptions.WRITE_ALBUMARTIST;
        this.vorbisAlbumArtistReadOptions = VorbisAlbumArtistReadOptions.READ_ALBUMARTIST_THEN_JRIVER;
        this.keywordMap = new HashMap();
        this.lyrics3SaveFieldMap = new HashMap();
        this.parenthesisMap = new HashMap();
        this.replaceWordMap = new HashMap();
        this.language = Languages.DEFAULT_ID;
        this.filenameTagSave = false;
        this.id3v1Save = true;
        this.id3v1SaveAlbum = true;
        this.id3v1SaveArtist = true;
        this.id3v1SaveComment = true;
        this.id3v1SaveGenre = true;
        this.id3v1SaveTitle = true;
        this.id3v1SaveTrack = true;
        this.id3v1SaveYear = true;
        this.id3v2PaddingCopyTag = true;
        this.id3v2PaddingWillShorten = false;
        this.id3v2Save = true;
        this.lyrics3KeepEmptyFieldIfRead = false;
        this.lyrics3Save = true;
        this.lyrics3SaveEmptyField = false;
        this.originalSavedAfterAdjustingID3v2Padding = true;
        this.timeStampFormat = 2;
        this.numberMP3SyncFrame = 3;
        this.unsyncTags = false;
        this.removeTrailingTerminatorOnWrite = true;
        this.id3v23DefaultTextEncoding = 0;
        this.id3v24DefaultTextEncoding = 0;
        this.id3v24UnicodeTextEncoding = 1;
        this.resetTextEncodingForExistingFrames = false;
        this.truncateTextWithoutErrors = false;
        this.padNumbers = false;
        this.padNumberTotalLength = PadNumberOption.PAD_ONE_ZERO;
        this.isAndroid = false;
        this.isAPICDescriptionITunesCompatible = false;
        this.isEncodeUTF16BomAsLittleEndian = true;
        this.playerCompatability = -1;
        this.writeChunkSize = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        this.isWriteMp4GenresAsText = false;
        this.isWriteMp3GenresAsText = false;
        this.id3v2Version = ID3V2Version.ID3_V23;
        this.checkIsWritable = false;
        this.preserveFileIdentity = true;
        setToDefault();
    }

    public static TagOptionSingleton getInstance() {
        return getInstance(defaultOptions);
    }

    public static String getInstanceKey() {
        return defaultOptions;
    }

    public void addKeyword(Class<? extends ID3v24FrameBody> r3, String r4) throws TagException {
        if (AbstractID3v2FrameBody.class.isAssignableFrom(r3) == false) goto L14;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.length() > 0) goto L8;
        return;
    L8:
        if (this.keywordMap.containsKey(r3) == true) goto L10;
        LinkedList<String> r5 = new LinkedList();
        this.keywordMap.put(r3, r5);
    L11:
        r5.add(r4);
        return;
    L10:
        r5 = this.keywordMap.get(r3);
        goto L11
    L14:
        throw new TagException("Invalid class type. Must be AbstractId3v2FrameBody " + r3);
    }

    public void addParenthesis(String r3, String r4) {
        this.parenthesisMap.put(r3, r4);
    }

    public void addReplaceWord(String r3, String r4) {
        this.replaceWordMap.put(r3, r4);
    }

    public ID3V2Version getID3V2Version() {
        return this.id3v2Version;
    }

    public byte getId3v23DefaultTextEncoding() {
        return this.id3v23DefaultTextEncoding;
    }

    public byte getId3v24DefaultTextEncoding() {
        return this.id3v24DefaultTextEncoding;
    }

    public byte getId3v24UnicodeTextEncoding() {
        return this.id3v24UnicodeTextEncoding;
    }

    public Iterator<Class<? extends ID3v24FrameBody>> getKeywordIterator() {
        return this.keywordMap.keySet().iterator();
    }

    public Iterator<String> getKeywordListIterator(Class<? extends ID3v24FrameBody> r3) {
        return this.keywordMap.get(r3).iterator();
    }

    public String getLanguage() {
        return this.language;
    }

    public boolean getLyrics3SaveField(String r3) {
        return this.lyrics3SaveFieldMap.get(r3).booleanValue();
    }

    public HashMap<String, Boolean> getLyrics3SaveFieldMap() {
        return this.lyrics3SaveFieldMap;
    }

    public String getNewReplaceWord(String r3) {
        return this.replaceWordMap.get(r3);
    }

    public int getNumberMP3SyncFrame() {
        return this.numberMP3SyncFrame;
    }

    public Iterator<String> getOldReplaceWordIterator() {
        return this.replaceWordMap.keySet().iterator();
    }

    public Iterator<String> getOpenParenthesisIterator() {
        return this.parenthesisMap.keySet().iterator();
    }

    public PadNumberOption getPadNumberTotalLength() {
        return this.padNumberTotalLength;
    }

    public int getPlayerCompatability() {
        return this.playerCompatability;
    }

    public byte getTimeStampFormat() {
        return this.timeStampFormat;
    }

    public VorbisAlbumArtistReadOptions getVorbisAlbumArtisReadOptions() {
        return this.vorbisAlbumArtistReadOptions;
    }

    public VorbisAlbumArtistSaveOptions getVorbisAlbumArtistSaveOptions() {
        return this.vorbisAlbumArtistSaveOptions;
    }

    public WavOptions getWavOptions() {
        return this.wavOptions;
    }

    public WavSaveOptions getWavSaveOptions() {
        return this.wavSaveOptions;
    }

    public WavSaveOrder getWavSaveOrder() {
        return this.wavSaveOrder;
    }

    public long getWriteChunkSize() {
        return this.writeChunkSize;
    }

    public boolean isAPICDescriptionITunesCompatible() {
        return this.isAPICDescriptionITunesCompatible;
    }

    public boolean isAndroid() {
        return this.isAndroid;
    }

    public boolean isCheckIsWritable() {
        return this.checkIsWritable;
    }

    public boolean isEncodeUTF16BomAsLittleEndian() {
        return this.isEncodeUTF16BomAsLittleEndian;
    }

    public boolean isFilenameTagSave() {
        return this.filenameTagSave;
    }

    public boolean isId3v1Save() {
        return this.id3v1Save;
    }

    public boolean isId3v1SaveAlbum() {
        return this.id3v1SaveAlbum;
    }

    public boolean isId3v1SaveArtist() {
        return this.id3v1SaveArtist;
    }

    public boolean isId3v1SaveComment() {
        return this.id3v1SaveComment;
    }

    public boolean isId3v1SaveGenre() {
        return this.id3v1SaveGenre;
    }

    public boolean isId3v1SaveTitle() {
        return this.id3v1SaveTitle;
    }

    public boolean isId3v1SaveTrack() {
        return this.id3v1SaveTrack;
    }

    public boolean isId3v1SaveYear() {
        return this.id3v1SaveYear;
    }

    public boolean isId3v2PaddingCopyTag() {
        return this.id3v2PaddingCopyTag;
    }

    public boolean isId3v2PaddingWillShorten() {
        return this.id3v2PaddingWillShorten;
    }

    public boolean isId3v2Save() {
        return this.id3v2Save;
    }

    public boolean isLyrics3KeepEmptyFieldIfRead() {
        return this.lyrics3KeepEmptyFieldIfRead;
    }

    public boolean isLyrics3Save() {
        return this.lyrics3Save;
    }

    public boolean isLyrics3SaveEmptyField() {
        return this.lyrics3SaveEmptyField;
    }

    public boolean isOpenParenthesis(String r3) {
        return this.parenthesisMap.containsKey(r3);
    }

    public boolean isOriginalSavedAfterAdjustingID3v2Padding() {
        return this.originalSavedAfterAdjustingID3v2Padding;
    }

    public boolean isPadNumbers() {
        return this.padNumbers;
    }

    public boolean isPreserveFileIdentity() {
        return this.preserveFileIdentity;
    }

    public boolean isRemoveTrailingTerminatorOnWrite() {
        return this.removeTrailingTerminatorOnWrite;
    }

    public boolean isResetTextEncodingForExistingFrames() {
        return this.resetTextEncodingForExistingFrames;
    }

    public boolean isTruncateTextWithoutErrors() {
        return this.truncateTextWithoutErrors;
    }

    public boolean isUnsyncTags() {
        return this.unsyncTags;
    }

    public boolean isWriteMp3GenresAsText() {
        return this.isWriteMp3GenresAsText;
    }

    public boolean isWriteMp4GenresAsText() {
        return this.isWriteMp4GenresAsText;
    }

    public boolean isWriteWavForTwonky() {
        return this.isWriteWavForTwonky;
    }

    public void setAPICDescriptionITunesCompatible(boolean r3) {
        this.isAPICDescriptionITunesCompatible = r3;
    }

    public void setAndroid(boolean r3) {
        this.isAndroid = r3;
    }

    public void setCheckIsWritable(boolean r3) {
        this.checkIsWritable = r3;
    }

    public void setEncodeUTF16BomAsLittleEndian(boolean r3) {
        this.isEncodeUTF16BomAsLittleEndian = r3;
    }

    public void setFilenameTagSave(boolean r3) {
        this.filenameTagSave = r3;
    }

    public void setID3V2Version(ID3V2Version r3) {
        this.id3v2Version = r3;
    }

    public void setId3v1Save(boolean r3) {
        this.id3v1Save = r3;
    }

    public void setId3v1SaveAlbum(boolean r3) {
        this.id3v1SaveAlbum = r3;
    }

    public void setId3v1SaveArtist(boolean r3) {
        this.id3v1SaveArtist = r3;
    }

    public void setId3v1SaveComment(boolean r3) {
        this.id3v1SaveComment = r3;
    }

    public void setId3v1SaveGenre(boolean r3) {
        this.id3v1SaveGenre = r3;
    }

    public void setId3v1SaveTitle(boolean r3) {
        this.id3v1SaveTitle = r3;
    }

    public void setId3v1SaveTrack(boolean r3) {
        this.id3v1SaveTrack = r3;
    }

    public void setId3v1SaveYear(boolean r3) {
        this.id3v1SaveYear = r3;
    }

    public void setId3v23DefaultTextEncoding(byte r3) {
        if (r3 != 0) goto L4;
    L7:
        this.id3v23DefaultTextEncoding = r3;
        return;
    L4:
        if (r3 == 1) goto L7;
    }

    public void setId3v24DefaultTextEncoding(byte r3) {
        if (r3 != 0) goto L4;
    L11:
        this.id3v24DefaultTextEncoding = r3;
        return;
    L4:
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L11;
        if (r3 == 3) goto L11;
    }

    public void setId3v24UnicodeTextEncoding(byte r3) {
        if (r3 != 1) goto L5;
    L10:
        this.id3v24UnicodeTextEncoding = r3;
        return;
    L5:
        if (r3 == 2) goto L10;
        if (r3 == 3) goto L10;
    }

    public void setId3v2PaddingCopyTag(boolean r3) {
        this.id3v2PaddingCopyTag = r3;
    }

    public void setId3v2PaddingWillShorten(boolean r3) {
        this.id3v2PaddingWillShorten = r3;
    }

    public void setId3v2Save(boolean r3) {
        this.id3v2Save = r3;
    }

    public void setInstanceKey(String r3) {
        defaultOptions = r3;
    }

    public void setLanguage(String r3) {
        if (Languages.getInstanceOf().getIdToValueMap().containsKey(r3) == false) goto L6;
        this.language = r3;
        return;
    }

    public void setLyrics3KeepEmptyFieldIfRead(boolean r3) {
        this.lyrics3KeepEmptyFieldIfRead = r3;
    }

    public void setLyrics3Save(boolean r3) {
        this.lyrics3Save = r3;
    }

    public void setLyrics3SaveEmptyField(boolean r3) {
        this.lyrics3SaveEmptyField = r3;
    }

    public void setLyrics3SaveField(String r3, boolean r4) {
        this.lyrics3SaveFieldMap.put(r3, Boolean.valueOf(r4));
    }

    public void setNumberMP3SyncFrame(int r3) {
        this.numberMP3SyncFrame = r3;
    }

    public void setOriginalSavedAfterAdjustingID3v2Padding(boolean r3) {
        this.originalSavedAfterAdjustingID3v2Padding = r3;
    }

    public void setPadNumberTotalLength(PadNumberOption r3) {
        this.padNumberTotalLength = r3;
    }

    public void setPadNumbers(boolean r3) {
        this.padNumbers = r3;
    }

    public void setPlayerCompatability(int r3) {
        this.playerCompatability = r3;
    }

    public void setPreserveFileIdentity(boolean r3) {
        this.preserveFileIdentity = r3;
    }

    public void setRemoveTrailingTerminatorOnWrite(boolean r3) {
        this.removeTrailingTerminatorOnWrite = r3;
    }

    public void setResetTextEncodingForExistingFrames(boolean r3) {
        this.resetTextEncodingForExistingFrames = r3;
    }

    public void setTimeStampFormat(byte r3) {
        if (r3 != 1) goto L5;
    L8:
        this.timeStampFormat = r3;
        return;
    L5:
        if (r3 == 2) goto L8;
    }

    public void setToDefault() {
        this.isWriteWavForTwonky = false;
        this.wavOptions = WavOptions.READ_ID3_UNLESS_ONLY_INFO;
        this.wavSaveOptions = WavSaveOptions.SAVE_BOTH;
        this.keywordMap = new HashMap();
        this.filenameTagSave = false;
        this.id3v1Save = true;
        this.id3v1SaveAlbum = true;
        this.id3v1SaveArtist = true;
        this.id3v1SaveComment = true;
        this.id3v1SaveGenre = true;
        this.id3v1SaveTitle = true;
        this.id3v1SaveTrack = true;
        this.id3v1SaveYear = true;
        this.id3v2PaddingCopyTag = true;
        this.id3v2PaddingWillShorten = false;
        this.id3v2Save = true;
        this.language = Languages.DEFAULT_ID;
        this.lyrics3KeepEmptyFieldIfRead = false;
        this.lyrics3Save = true;
        this.lyrics3SaveEmptyField = false;
        this.lyrics3SaveFieldMap = new HashMap();
        this.numberMP3SyncFrame = 3;
        this.parenthesisMap = new HashMap();
        this.replaceWordMap = new HashMap();
        this.timeStampFormat = 2;
        this.unsyncTags = false;
        this.removeTrailingTerminatorOnWrite = true;
        this.id3v23DefaultTextEncoding = 0;
        this.id3v24DefaultTextEncoding = 0;
        this.id3v24UnicodeTextEncoding = 1;
        this.resetTextEncodingForExistingFrames = false;
        this.truncateTextWithoutErrors = false;
        this.padNumbers = false;
        this.isAPICDescriptionITunesCompatible = false;
        this.isAndroid = false;
        this.isEncodeUTF16BomAsLittleEndian = true;
        this.writeChunkSize = DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US;
        this.isWriteMp4GenresAsText = false;
        this.padNumberTotalLength = PadNumberOption.PAD_ONE_ZERO;
        this.id3v2Version = ID3V2Version.ID3_V23;
        this.checkIsWritable = false;
        this.preserveFileIdentity = false;
        Iterator<String> r11 = Lyrics3v2Fields.getInstanceOf().getIdToValueMap().keySet().iterator();
    L4:
        if (r11.hasNext() == false) goto L17;
        String r12 = r11.next();
        this.lyrics3SaveFieldMap.put(r12, Boolean.TRUE);
        goto L4
    L17:
        addKeyword(FrameBodyCOMM.class, "ultimix");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "dance");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "mix");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "remix");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "rmx");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "live");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "cover");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "soundtrack");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "version");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "acoustic");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "original");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "cd");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "extended");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "vocal");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "unplugged");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "acapella");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "edit");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "radio");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "original");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "album");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "studio");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "instrumental");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "unedited");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "karoke");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "quality");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "uncensored");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "clean");     // Catch: TagException -> L11
        addKeyword(FrameBodyCOMM.class, "dirty");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "f.");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "feat");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "feat.");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "featuring");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "ftng");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "ftng.");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "ft.");     // Catch: TagException -> L11
        addKeyword(FrameBodyTIPL.class, "ft");     // Catch: TagException -> L11
        Iterator<String> r7 = GenreTypes.getInstanceOf().getValueToIdMap().keySet().iterator();     // Catch: TagException -> L11
    L8:
        if (r7.hasNext() == false) goto L13;
        addKeyword(FrameBodyCOMM.class, r7.next());     // Catch: TagException -> L11
        goto L8
    L13:
        addReplaceWord("v.", "vs.");
        addReplaceWord("vs.", "vs.");
        addReplaceWord("versus", "vs.");
        addReplaceWord("f.", "feat.");
        addReplaceWord("feat", "feat.");
        addReplaceWord("featuring", "feat.");
        addReplaceWord("ftng.", "feat.");
        addReplaceWord("ftng", "feat.");
        addReplaceWord("ft.", "feat.");
        addReplaceWord("ft", "feat.");
        getKeywordListIterator(FrameBodyTIPL.class);
        addParenthesis("(", ")");
        addParenthesis("[", "]");
        addParenthesis("{", "}");
        addParenthesis("<", ">");
        return;
    L11:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public void setTruncateTextWithoutErrors(boolean r3) {
        this.truncateTextWithoutErrors = r3;
    }

    public void setUnsyncTags(boolean r3) {
        this.unsyncTags = r3;
    }

    public void setVorbisAlbumArtistReadOptions(VorbisAlbumArtistReadOptions r3) {
        this.vorbisAlbumArtistReadOptions = r3;
    }

    public void setVorbisAlbumArtistSaveOptions(VorbisAlbumArtistSaveOptions r3) {
        this.vorbisAlbumArtistSaveOptions = r3;
    }

    public void setWavOptions(WavOptions r3) {
        this.wavOptions = r3;
    }

    public void setWavSaveOptions(WavSaveOptions r3) {
        this.wavSaveOptions = r3;
    }

    public void setWavSaveOrder(WavSaveOrder r3) {
        this.wavSaveOrder = r3;
    }

    public void setWriteChunkSize(long r3) {
        this.writeChunkSize = r3;
    }

    public void setWriteMp3GenresAsText(boolean r3) {
        this.isWriteMp3GenresAsText = r3;
    }

    public void setWriteMp4GenresAsText(boolean r3) {
        this.isWriteMp4GenresAsText = r3;
    }

    public void setWriteWavForTwonky(boolean r3) {
        this.isWriteWavForTwonky = r3;
    }

    public static TagOptionSingleton getInstance(String r3) {
        TagOptionSingleton r4 = tagOptionTable.get(r3);
        if (r4 != null) goto L6;
        TagOptionSingleton r5 = new TagOptionSingleton();
        tagOptionTable.put(r3, r5);
        return r5;
    L6:
        return r4;
    }
}
