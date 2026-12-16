package org.jaudiotagger.tag.id3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;
import org.jaudiotagger.tag.datatype.AbstractStringStringValuePair;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ID3Frames extends AbstractStringStringValuePair {
    public static final Map<String, String> convertv22Tov23 = null;
    public static final Map<String, String> convertv23Tov22 = null;
    public static final Map<String, String> convertv23Tov24 = null;
    public static final Map<String, String> convertv24Tov23 = null;
    public static final Map<String, String> forcev22Tov23 = null;
    public static final Map<String, String> forcev23Tov22 = null;
    public static final Map<String, String> forcev23Tov24 = null;
    public static final Map<String, String> forcev24Tov23 = null;
    protected TreeSet<String> binaryFrames;
    protected TreeSet<String> commonFrames;
    protected TreeSet<String> discardIfFileAlteredFrames;
    protected TreeSet<String> extensionFrames;
    protected TreeSet<String> multipleFrames;
    protected TreeSet<String> supportedFrames;

    static {
        convertv22Tov23 = new LinkedHashMap();
        convertv23Tov22 = new LinkedHashMap();
        forcev22Tov23 = new LinkedHashMap();
        forcev23Tov22 = new LinkedHashMap();
        convertv23Tov24 = new LinkedHashMap();
        convertv24Tov23 = new LinkedHashMap();
        forcev23Tov24 = new LinkedHashMap();
        forcev24Tov23 = new LinkedHashMap();
        loadID3v22ID3v23Mapping();
        loadID3v23ID3v24Mapping();
    }

    public ID3Frames() {
        this.multipleFrames = new TreeSet();
        this.discardIfFileAlteredFrames = new TreeSet();
        this.supportedFrames = new TreeSet();
        this.extensionFrames = new TreeSet();
        this.commonFrames = new TreeSet();
        this.binaryFrames = new TreeSet();
    }

    private static void loadID3v22ID3v23Mapping() {
        Map<String, String> r3 = convertv22Tov23;
        r3.put(ID3v22Frames.FRAME_ID_V2_ACCOMPANIMENT, "TPE2");
        r3.put(ID3v22Frames.FRAME_ID_V2_ALBUM, "TALB");
        r3.put(ID3v22Frames.FRAME_ID_V2_ARTIST, "TPE1");
        r3.put(ID3v22Frames.FRAME_ID_V2_AUDIO_ENCRYPTION, "AENC");
        r3.put(ID3v22Frames.FRAME_ID_V2_BPM, "TBPM");
        r3.put(ID3v22Frames.FRAME_ID_V2_COMMENT, "COMM");
        r3.put(ID3v22Frames.FRAME_ID_V2_COMMENT, "COMM");
        r3.put(ID3v22Frames.FRAME_ID_V2_COMPOSER, "TCOM");
        r3.put(ID3v22Frames.FRAME_ID_V2_CONDUCTOR, "TPE3");
        r3.put(ID3v22Frames.FRAME_ID_V2_CONTENT_GROUP_DESC, "TIT1");
        r3.put(ID3v22Frames.FRAME_ID_V2_COPYRIGHTINFO, "TCOP");
        r3.put(ID3v22Frames.FRAME_ID_V2_ENCODEDBY, "TENC");
        r3.put(ID3v22Frames.FRAME_ID_V2_EQUALISATION, ID3v23Frames.FRAME_ID_V3_EQUALISATION);
        r3.put(ID3v22Frames.FRAME_ID_V2_EVENT_TIMING_CODES, "ETCO");
        r3.put(ID3v22Frames.FRAME_ID_V2_FILE_TYPE, "TFLT");
        r3.put(ID3v22Frames.FRAME_ID_V2_GENERAL_ENCAPS_OBJECT, "GEOB");
        r3.put(ID3v22Frames.FRAME_ID_V2_GENRE, "TCON");
        r3.put(ID3v22Frames.FRAME_ID_V2_HW_SW_SETTINGS, "TSSE");
        r3.put(ID3v22Frames.FRAME_ID_V2_INITIAL_KEY, "TKEY");
        r3.put(ID3v22Frames.FRAME_ID_V2_IPLS, ID3v23Frames.FRAME_ID_V3_INVOLVED_PEOPLE);
        r3.put(ID3v22Frames.FRAME_ID_V2_ISRC, "TSRC");
        r3.put(ID3v22Frames.FRAME_ID_V2_LANGUAGE, "TLAN");
        r3.put(ID3v22Frames.FRAME_ID_V2_LENGTH, "TLEN");
        r3.put(ID3v22Frames.FRAME_ID_V2_LINKED_INFO, "LINK");
        r3.put(ID3v22Frames.FRAME_ID_V2_LYRICIST, "TEXT");
        r3.put(ID3v22Frames.FRAME_ID_V2_MEDIA_TYPE, "TMED");
        r3.put(ID3v22Frames.FRAME_ID_V2_MOVEMENT, "MVNM");
        r3.put(ID3v22Frames.FRAME_ID_V2_MOVEMENT_NO, "MVIN");
        r3.put(ID3v22Frames.FRAME_ID_V2_MPEG_LOCATION_LOOKUP_TABLE, "MLLT");
        r3.put(ID3v22Frames.FRAME_ID_V2_MUSIC_CD_ID, "MCDI");
        r3.put(ID3v22Frames.FRAME_ID_V2_ORIGARTIST, "TOPE");
        r3.put(ID3v22Frames.FRAME_ID_V2_ORIG_FILENAME, "TOFN");
        r3.put(ID3v22Frames.FRAME_ID_V2_ORIG_LYRICIST, "TOLY");
        r3.put(ID3v22Frames.FRAME_ID_V2_ORIG_TITLE, "TOAL");
        r3.put(ID3v22Frames.FRAME_ID_V2_PLAYLIST_DELAY, "TDLY");
        r3.put(ID3v22Frames.FRAME_ID_V2_PLAY_COUNTER, "PCNT");
        r3.put(ID3v22Frames.FRAME_ID_V2_PLAY_COUNTER, "PCNT");
        r3.put(ID3v22Frames.FRAME_ID_V2_POPULARIMETER, "POPM");
        r3.put(ID3v22Frames.FRAME_ID_V2_PUBLISHER, "TPUB");
        r3.put(ID3v22Frames.FRAME_ID_V2_RECOMMENDED_BUFFER_SIZE, "RBUF");
        r3.put(ID3v22Frames.FRAME_ID_V2_RECOMMENDED_BUFFER_SIZE, "RBUF");
        r3.put(ID3v22Frames.FRAME_ID_V2_RELATIVE_VOLUME_ADJUSTMENT, ID3v23Frames.FRAME_ID_V3_RELATIVE_VOLUME_ADJUSTMENT);
        r3.put(ID3v22Frames.FRAME_ID_V2_REMIXED, "TPE4");
        r3.put(ID3v22Frames.FRAME_ID_V2_REVERB, "RVRB");
        r3.put(ID3v22Frames.FRAME_ID_V2_SET, "TPOS");
        r3.put(ID3v22Frames.FRAME_ID_V2_SET_SUBTITLE, "TSST");
        r3.put(ID3v22Frames.FRAME_ID_V2_SYNC_LYRIC, "SYLT");
        r3.put(ID3v22Frames.FRAME_ID_V2_SYNC_TEMPO, "SYTC");
        r3.put(ID3v22Frames.FRAME_ID_V2_TDAT, ID3v23Frames.FRAME_ID_V3_TDAT);
        r3.put(ID3v22Frames.FRAME_ID_V2_TIME, ID3v23Frames.FRAME_ID_V3_TIME);
        r3.put(ID3v22Frames.FRAME_ID_V2_TITLE_REFINEMENT, "TIT3");
        r3.put(ID3v22Frames.FRAME_ID_V2_TORY, ID3v23Frames.FRAME_ID_V3_TORY);
        r3.put(ID3v22Frames.FRAME_ID_V2_TRACK, "TRCK");
        r3.put(ID3v22Frames.FRAME_ID_V2_TRDA, ID3v23Frames.FRAME_ID_V3_TRDA);
        r3.put(ID3v22Frames.FRAME_ID_V2_TSIZ, ID3v23Frames.FRAME_ID_V3_TSIZ);
        r3.put(ID3v22Frames.FRAME_ID_V2_TYER, ID3v23Frames.FRAME_ID_V3_TYER);
        r3.put(ID3v22Frames.FRAME_ID_V2_UNIQUE_FILE_ID, "UFID");
        r3.put(ID3v22Frames.FRAME_ID_V2_UNIQUE_FILE_ID, "UFID");
        r3.put(ID3v22Frames.FRAME_ID_V2_UNSYNC_LYRICS, "USLT");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_ARTIST_WEB, "WOAR");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_COMMERCIAL, "WCOM");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_COPYRIGHT, "WCOP");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_FILE_WEB, "WOAF");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_OFFICIAL_RADIO, "WORS");
        r3.put("WPAY", "WPAY");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_PUBLISHERS, "WPUB");
        r3.put(ID3v22Frames.FRAME_ID_V2_URL_SOURCE_WEB, "WOAS");
        r3.put(ID3v22Frames.FRAME_ID_V2_USER_DEFINED_INFO, "TXXX");
        r3.put(ID3v22Frames.FRAME_ID_V2_USER_DEFINED_URL, "WXXX");
        r3.put(ID3v22Frames.FRAME_ID_V2_TITLE, "TIT2");
        r3.put(ID3v22Frames.FRAME_ID_V2_IS_COMPILATION, "TCMP");
        r3.put(ID3v22Frames.FRAME_ID_V2_TITLE_SORT_ORDER_ITUNES, "TSOT");
        r3.put(ID3v22Frames.FRAME_ID_V2_ARTIST_SORT_ORDER_ITUNES, "TSOP");
        r3.put(ID3v22Frames.FRAME_ID_V2_ALBUM_SORT_ORDER_ITUNES, "TSOA");
        r3.put(ID3v22Frames.FRAME_ID_V2_ALBUM_ARTIST_SORT_ORDER_ITUNES, "TSO2");
        r3.put(ID3v22Frames.FRAME_ID_V2_COMPOSER_SORT_ORDER_ITUNES, "TSOC");
        Iterator<String> r4 = r3.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = r4.next();
        String r6 = convertv22Tov23.get(r5);
        convertv23Tov22.put(r6, r5);
        goto L4
    L6:
        Map<String, String> r7 = convertv23Tov22;
        r7.put(ID3v23Frames.FRAME_ID_V3_TITLE_SORT_ORDER_MUSICBRAINZ, ID3v22Frames.FRAME_ID_V2_TITLE_SORT_ORDER_ITUNES);
        r7.put(ID3v23Frames.FRAME_ID_V3_ARTIST_SORT_ORDER_MUSICBRAINZ, ID3v22Frames.FRAME_ID_V2_ARTIST_SORT_ORDER_ITUNES);
        r7.put(ID3v23Frames.FRAME_ID_V3_ALBUM_SORT_ORDER_MUSICBRAINZ, ID3v22Frames.FRAME_ID_V2_ALBUM_SORT_ORDER_ITUNES);
        forcev22Tov23.put("PIC", "APIC");
        forcev23Tov22.put("APIC", "PIC");
    }

    private static void loadID3v23ID3v24Mapping() {
        Map<String, String> r3 = convertv23Tov24;
        r3.put(ID3v23Frames.FRAME_ID_V3_TITLE_SORT_ORDER_MUSICBRAINZ, "TSOT");
        r3.put(ID3v23Frames.FRAME_ID_V3_ARTIST_SORT_ORDER_MUSICBRAINZ, "TSOP");
        r3.put(ID3v23Frames.FRAME_ID_V3_ALBUM_SORT_ORDER_MUSICBRAINZ, "TSOA");
        Map<String, String> r4 = forcev23Tov24;
        r4.put(ID3v23Frames.FRAME_ID_V3_RELATIVE_VOLUME_ADJUSTMENT, ID3v24Frames.FRAME_ID_RELATIVE_VOLUME_ADJUSTMENT2);
        r4.put(ID3v23Frames.FRAME_ID_V3_EQUALISATION, ID3v24Frames.FRAME_ID_EQUALISATION2);
        r4.put(ID3v23Frames.FRAME_ID_V3_INVOLVED_PEOPLE, ID3v24Frames.FRAME_ID_INVOLVED_PEOPLE);
        r4.put(ID3v23Frames.FRAME_ID_V3_TDAT, ID3v24Frames.FRAME_ID_YEAR);
        r4.put(ID3v23Frames.FRAME_ID_V3_TIME, ID3v24Frames.FRAME_ID_YEAR);
        r4.put(ID3v23Frames.FRAME_ID_V3_TORY, ID3v24Frames.FRAME_ID_ORIGINAL_RELEASE_TIME);
        r4.put(ID3v23Frames.FRAME_ID_V3_TRDA, ID3v24Frames.FRAME_ID_YEAR);
        r4.put(ID3v23Frames.FRAME_ID_V3_TYER, ID3v24Frames.FRAME_ID_YEAR);
        Map<String, String> r5 = forcev24Tov23;
        r5.put(ID3v24Frames.FRAME_ID_RELATIVE_VOLUME_ADJUSTMENT2, ID3v23Frames.FRAME_ID_V3_RELATIVE_VOLUME_ADJUSTMENT);
        r5.put(ID3v24Frames.FRAME_ID_INVOLVED_PEOPLE, ID3v23Frames.FRAME_ID_V3_INVOLVED_PEOPLE);
        r5.put(ID3v24Frames.FRAME_ID_MOOD, "TXXX");
        r5.put(ID3v24Frames.FRAME_ID_ORIGINAL_RELEASE_TIME, ID3v23Frames.FRAME_ID_V3_TORY);
    }

    public TreeSet<String> getSupportedFrames() {
        return this.supportedFrames;
    }

    public boolean isBinary(String r3) {
        return this.binaryFrames.contains(r3);
    }

    public boolean isCommon(String r3) {
        return this.commonFrames.contains(r3);
    }

    public boolean isDiscardIfFileAltered(String r3) {
        return this.discardIfFileAlteredFrames.contains(r3);
    }

    public boolean isExtensionFrames(String r3) {
        return this.extensionFrames.contains(r3);
    }

    public boolean isMultipleAllowed(String r3) {
        return this.multipleFrames.contains(r3);
    }

    public boolean isSupportedFrames(String r3) {
        return this.supportedFrames.contains(r3);
    }
}
