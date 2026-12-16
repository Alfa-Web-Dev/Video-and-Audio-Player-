package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaMetadata {
    public static final MediaMetadata EMPTY = null;
    private static final String FIELD_ALBUM_ARTIST = null;
    private static final String FIELD_ALBUM_TITLE = null;
    private static final String FIELD_ARTIST = null;
    private static final String FIELD_ARTWORK_DATA = null;
    private static final String FIELD_ARTWORK_DATA_TYPE = null;
    private static final String FIELD_ARTWORK_URI = null;
    private static final String FIELD_COMPILATION = null;
    private static final String FIELD_COMPOSER = null;
    private static final String FIELD_CONDUCTOR = null;
    private static final String FIELD_DESCRIPTION = null;
    private static final String FIELD_DISC_NUMBER = null;
    private static final String FIELD_DISPLAY_TITLE = null;
    private static final String FIELD_DURATION_MS = null;
    private static final String FIELD_EXTRAS = null;
    private static final String FIELD_FOLDER_TYPE = null;
    private static final String FIELD_GENRE = null;
    private static final String FIELD_IS_BROWSABLE = null;
    private static final String FIELD_IS_PLAYABLE = null;
    private static final String FIELD_MEDIA_TYPE = null;
    private static final String FIELD_OVERALL_RATING = null;
    private static final String FIELD_RECORDING_DAY = null;
    private static final String FIELD_RECORDING_MONTH = null;
    private static final String FIELD_RECORDING_YEAR = null;
    private static final String FIELD_RELEASE_DAY = null;
    private static final String FIELD_RELEASE_MONTH = null;
    private static final String FIELD_RELEASE_YEAR = null;
    private static final String FIELD_STATION = null;
    private static final String FIELD_SUBTITLE = null;
    private static final String FIELD_SUPPORTED_COMMANDS = null;
    private static final String FIELD_TITLE = null;
    private static final String FIELD_TOTAL_DISC_COUNT = null;
    private static final String FIELD_TOTAL_TRACK_COUNT = null;
    private static final String FIELD_TRACK_NUMBER = null;
    private static final String FIELD_USER_RATING = null;
    private static final String FIELD_WRITER = null;

    @Deprecated
    public static final int FOLDER_TYPE_ALBUMS = 2;

    @Deprecated
    public static final int FOLDER_TYPE_ARTISTS = 3;

    @Deprecated
    public static final int FOLDER_TYPE_GENRES = 4;

    @Deprecated
    public static final int FOLDER_TYPE_MIXED = 0;

    @Deprecated
    public static final int FOLDER_TYPE_NONE = -1;

    @Deprecated
    public static final int FOLDER_TYPE_PLAYLISTS = 5;

    @Deprecated
    public static final int FOLDER_TYPE_TITLES = 1;

    @Deprecated
    public static final int FOLDER_TYPE_YEARS = 6;
    public static final int MEDIA_TYPE_ALBUM = 10;
    public static final int MEDIA_TYPE_ARTIST = 11;
    public static final int MEDIA_TYPE_AUDIO_BOOK = 15;
    public static final int MEDIA_TYPE_AUDIO_BOOK_CHAPTER = 2;
    public static final int MEDIA_TYPE_FOLDER_ALBUMS = 21;
    public static final int MEDIA_TYPE_FOLDER_ARTISTS = 22;
    public static final int MEDIA_TYPE_FOLDER_AUDIO_BOOKS = 26;
    public static final int MEDIA_TYPE_FOLDER_GENRES = 23;
    public static final int MEDIA_TYPE_FOLDER_MIXED = 20;
    public static final int MEDIA_TYPE_FOLDER_MOVIES = 35;
    public static final int MEDIA_TYPE_FOLDER_NEWS = 32;
    public static final int MEDIA_TYPE_FOLDER_PLAYLISTS = 24;
    public static final int MEDIA_TYPE_FOLDER_PODCASTS = 27;
    public static final int MEDIA_TYPE_FOLDER_RADIO_STATIONS = 31;
    public static final int MEDIA_TYPE_FOLDER_TRAILERS = 34;
    public static final int MEDIA_TYPE_FOLDER_TV_CHANNELS = 28;
    public static final int MEDIA_TYPE_FOLDER_TV_SERIES = 29;
    public static final int MEDIA_TYPE_FOLDER_TV_SHOWS = 30;
    public static final int MEDIA_TYPE_FOLDER_VIDEOS = 33;
    public static final int MEDIA_TYPE_FOLDER_YEARS = 25;
    public static final int MEDIA_TYPE_GENRE = 12;
    public static final int MEDIA_TYPE_MIXED = 0;
    public static final int MEDIA_TYPE_MOVIE = 8;
    public static final int MEDIA_TYPE_MUSIC = 1;
    public static final int MEDIA_TYPE_NEWS = 5;
    public static final int MEDIA_TYPE_PLAYLIST = 13;
    public static final int MEDIA_TYPE_PODCAST = 16;
    public static final int MEDIA_TYPE_PODCAST_EPISODE = 3;
    public static final int MEDIA_TYPE_RADIO_STATION = 4;
    public static final int MEDIA_TYPE_TRAILER = 7;
    public static final int MEDIA_TYPE_TV_CHANNEL = 17;
    public static final int MEDIA_TYPE_TV_SEASON = 19;
    public static final int MEDIA_TYPE_TV_SERIES = 18;
    public static final int MEDIA_TYPE_TV_SHOW = 9;
    public static final int MEDIA_TYPE_VIDEO = 6;
    public static final int MEDIA_TYPE_YEAR = 14;
    public static final int PICTURE_TYPE_ARTIST_PERFORMER = 8;
    public static final int PICTURE_TYPE_A_BRIGHT_COLORED_FISH = 17;
    public static final int PICTURE_TYPE_BACK_COVER = 4;
    public static final int PICTURE_TYPE_BAND_ARTIST_LOGO = 19;
    public static final int PICTURE_TYPE_BAND_ORCHESTRA = 10;
    public static final int PICTURE_TYPE_COMPOSER = 11;
    public static final int PICTURE_TYPE_CONDUCTOR = 9;
    public static final int PICTURE_TYPE_DURING_PERFORMANCE = 15;
    public static final int PICTURE_TYPE_DURING_RECORDING = 14;
    public static final int PICTURE_TYPE_FILE_ICON = 1;
    public static final int PICTURE_TYPE_FILE_ICON_OTHER = 2;
    public static final int PICTURE_TYPE_FRONT_COVER = 3;
    public static final int PICTURE_TYPE_ILLUSTRATION = 18;
    public static final int PICTURE_TYPE_LEAD_ARTIST_PERFORMER = 7;
    public static final int PICTURE_TYPE_LEAFLET_PAGE = 5;
    public static final int PICTURE_TYPE_LYRICIST = 12;
    public static final int PICTURE_TYPE_MEDIA = 6;
    public static final int PICTURE_TYPE_MOVIE_VIDEO_SCREEN_CAPTURE = 16;
    public static final int PICTURE_TYPE_OTHER = 0;
    public static final int PICTURE_TYPE_PUBLISHER_STUDIO_LOGO = 20;
    public static final int PICTURE_TYPE_RECORDING_LOCATION = 13;

    @Nullable
    public final CharSequence albumArtist;

    @Nullable
    public final CharSequence albumTitle;

    @Nullable
    public final CharSequence artist;

    @Nullable
    public final byte[] artworkData;

    @Nullable
    public final Integer artworkDataType;

    @Nullable
    public final Uri artworkUri;

    @Nullable
    @UnstableApi
    public final CharSequence author;

    @Nullable
    public final CharSequence compilation;

    @Nullable
    public final CharSequence composer;

    @Nullable
    public final CharSequence conductor;

    @Nullable
    public final CharSequence description;

    @Nullable
    public final Integer discNumber;

    @Nullable
    public final CharSequence displayTitle;

    @Nullable
    public final Long durationMs;

    @Nullable
    public final Bundle extras;

    @Nullable
    @Deprecated
    public final Integer folderType;

    @Nullable
    public final CharSequence genre;

    @Nullable
    public final Boolean isBrowsable;

    @Nullable
    public final Boolean isPlayable;

    @Nullable
    public final Integer mediaType;

    @Nullable
    public final Rating overallRating;

    @Nullable
    public final Integer recordingDay;

    @Nullable
    public final Integer recordingMonth;

    @Nullable
    public final Integer recordingYear;

    @Nullable
    public final Integer releaseDay;

    @Nullable
    public final Integer releaseMonth;

    @Nullable
    public final Integer releaseYear;

    @Nullable
    public final CharSequence station;

    @Nullable
    public final CharSequence subtitle;

    @UnstableApi
    public final ImmutableList<String> supportedCommands;

    @Nullable
    public final CharSequence title;

    @Nullable
    public final Integer totalDiscCount;

    @Nullable
    public final Integer totalTrackCount;

    @Nullable
    public final Integer trackNumber;

    @Nullable
    public final Rating userRating;

    @Nullable
    public final CharSequence writer;

    @Nullable
    @UnstableApi
    @Deprecated
    public final Integer year;

    /* JADX INFO: renamed from: androidx.media3.common.MediaMetadata$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        @Nullable
        private CharSequence albumArtist;

        @Nullable
        private CharSequence albumTitle;

        @Nullable
        private CharSequence artist;

        @Nullable
        private byte[] artworkData;

        @Nullable
        private Integer artworkDataType;

        @Nullable
        private Uri artworkUri;

        @Nullable
        private CharSequence author;

        @Nullable
        private CharSequence compilation;

        @Nullable
        private CharSequence composer;

        @Nullable
        private CharSequence conductor;

        @Nullable
        private CharSequence description;

        @Nullable
        private Integer discNumber;

        @Nullable
        private CharSequence displayTitle;

        @Nullable
        private Long durationMs;

        @Nullable
        private Bundle extras;

        @Nullable
        private Integer folderType;

        @Nullable
        private CharSequence genre;

        @Nullable
        private Boolean isBrowsable;

        @Nullable
        private Boolean isPlayable;

        @Nullable
        private Integer mediaType;

        @Nullable
        private Rating overallRating;

        @Nullable
        private Integer recordingDay;

        @Nullable
        private Integer recordingMonth;

        @Nullable
        private Integer recordingYear;

        @Nullable
        private Integer releaseDay;

        @Nullable
        private Integer releaseMonth;

        @Nullable
        private Integer releaseYear;

        @Nullable
        private CharSequence station;

        @Nullable
        private CharSequence subtitle;
        private ImmutableList<String> supportedCommands;

        @Nullable
        private CharSequence title;

        @Nullable
        private Integer totalDiscCount;

        @Nullable
        private Integer totalTrackCount;

        @Nullable
        private Integer trackNumber;

        @Nullable
        private Rating userRating;

        @Nullable
        private CharSequence writer;

        /* synthetic */ Builder(MediaMetadata r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ Boolean access$100(Builder r3) {
            return r3.isBrowsable;
        }

        static /* synthetic */ CharSequence access$1000(Builder r3) {
            return r3.description;
        }

        static /* synthetic */ Long access$1100(Builder r3) {
            return r3.durationMs;
        }

        static /* synthetic */ Rating access$1200(Builder r3) {
            return r3.userRating;
        }

        static /* synthetic */ Rating access$1300(Builder r3) {
            return r3.overallRating;
        }

        static /* synthetic */ byte[] access$1400(Builder r3) {
            return r3.artworkData;
        }

        static /* synthetic */ Integer access$1500(Builder r3) {
            return r3.artworkDataType;
        }

        static /* synthetic */ Uri access$1600(Builder r3) {
            return r3.artworkUri;
        }

        static /* synthetic */ Integer access$1700(Builder r3) {
            return r3.trackNumber;
        }

        static /* synthetic */ Integer access$1800(Builder r3) {
            return r3.totalTrackCount;
        }

        static /* synthetic */ Boolean access$1900(Builder r3) {
            return r3.isPlayable;
        }

        static /* synthetic */ Integer access$200(Builder r3) {
            return r3.folderType;
        }

        static /* synthetic */ Integer access$2000(Builder r3) {
            return r3.recordingYear;
        }

        static /* synthetic */ Integer access$2100(Builder r3) {
            return r3.recordingMonth;
        }

        static /* synthetic */ Integer access$2200(Builder r3) {
            return r3.recordingDay;
        }

        static /* synthetic */ Integer access$2300(Builder r3) {
            return r3.releaseYear;
        }

        static /* synthetic */ Integer access$2400(Builder r3) {
            return r3.releaseMonth;
        }

        static /* synthetic */ Integer access$2500(Builder r3) {
            return r3.releaseDay;
        }

        static /* synthetic */ CharSequence access$2600(Builder r3) {
            return r3.writer;
        }

        static /* synthetic */ CharSequence access$2700(Builder r3) {
            return r3.author;
        }

        static /* synthetic */ CharSequence access$2800(Builder r3) {
            return r3.composer;
        }

        static /* synthetic */ CharSequence access$2900(Builder r3) {
            return r3.conductor;
        }

        static /* synthetic */ Integer access$300(Builder r3) {
            return r3.mediaType;
        }

        static /* synthetic */ Integer access$3000(Builder r3) {
            return r3.discNumber;
        }

        static /* synthetic */ Integer access$3100(Builder r3) {
            return r3.totalDiscCount;
        }

        static /* synthetic */ CharSequence access$3200(Builder r3) {
            return r3.genre;
        }

        static /* synthetic */ CharSequence access$3300(Builder r3) {
            return r3.compilation;
        }

        static /* synthetic */ CharSequence access$3400(Builder r3) {
            return r3.station;
        }

        static /* synthetic */ ImmutableList access$3500(Builder r3) {
            return r3.supportedCommands;
        }

        static /* synthetic */ Bundle access$3600(Builder r3) {
            return r3.extras;
        }

        static /* synthetic */ CharSequence access$400(Builder r3) {
            return r3.title;
        }

        static /* synthetic */ CharSequence access$500(Builder r3) {
            return r3.artist;
        }

        static /* synthetic */ CharSequence access$600(Builder r3) {
            return r3.albumTitle;
        }

        static /* synthetic */ CharSequence access$700(Builder r3) {
            return r3.albumArtist;
        }

        static /* synthetic */ CharSequence access$800(Builder r3) {
            return r3.displayTitle;
        }

        static /* synthetic */ CharSequence access$900(Builder r3) {
            return r3.subtitle;
        }

        public MediaMetadata build() {
            return new MediaMetadata(this, null);
        }

        @CanIgnoreReturnValue
        public Builder maybeSetArtworkData(byte[] r3, int r4) {
            if (this.artworkData != null) goto L5;
        L10:
            this.artworkData = (byte[]) r3.clone();
            this.artworkDataType = Integer.valueOf(r4);
            return this;
        L5:
            if (r4 == 3) goto L10;
            if (Objects.equals(this.artworkDataType, 3) == false) goto L10;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder populate(@Nullable MediaMetadata r3) {
            if (r3 == null) goto L108;
            CharSequence r4 = r3.title;
            if (r4 == null) goto L7;
            setTitle(r4);
        L7:
            CharSequence r5 = r3.artist;
            if (r5 == null) goto L10;
            setArtist(r5);
        L10:
            CharSequence r6 = r3.albumTitle;
            if (r6 == null) goto L13;
            setAlbumTitle(r6);
        L13:
            CharSequence r7 = r3.albumArtist;
            if (r7 == null) goto L16;
            setAlbumArtist(r7);
        L16:
            CharSequence r8 = r3.displayTitle;
            if (r8 == null) goto L19;
            setDisplayTitle(r8);
        L19:
            CharSequence r9 = r3.subtitle;
            if (r9 == null) goto L22;
            setSubtitle(r9);
        L22:
            CharSequence r10 = r3.description;
            if (r10 == null) goto L25;
            setDescription(r10);
        L25:
            Long r11 = r3.durationMs;
            if (r11 == null) goto L28;
            setDurationMs(r11);
        L28:
            Rating r12 = r3.userRating;
            if (r12 == null) goto L31;
            setUserRating(r12);
        L31:
            Rating r13 = r3.overallRating;
            if (r13 == null) goto L34;
            setOverallRating(r13);
        L34:
            Uri r14 = r3.artworkUri;
            if (r14 == null) goto L37;
        L38:
            setArtworkUri(r14);
            setArtworkData(r3.artworkData, r3.artworkDataType);
        L39:
            Integer r15 = r3.trackNumber;
            if (r15 == null) goto L42;
            setTrackNumber(r15);
        L42:
            Integer r16 = r3.totalTrackCount;
            if (r16 == null) goto L45;
            setTotalTrackCount(r16);
        L45:
            Integer r17 = r3.folderType;
            if (r17 == null) goto L48;
            setFolderType(r17);
        L48:
            Boolean r18 = r3.isBrowsable;
            if (r18 == null) goto L51;
            setIsBrowsable(r18);
        L51:
            Boolean r19 = r3.isPlayable;
            if (r19 == null) goto L54;
            setIsPlayable(r19);
        L54:
            Integer r20 = r3.year;
            if (r20 == null) goto L57;
            setRecordingYear(r20);
        L57:
            Integer r21 = r3.recordingYear;
            if (r21 == null) goto L60;
            setRecordingYear(r21);
        L60:
            Integer r22 = r3.recordingMonth;
            if (r22 == null) goto L63;
            setRecordingMonth(r22);
        L63:
            Integer r23 = r3.recordingDay;
            if (r23 == null) goto L66;
            setRecordingDay(r23);
        L66:
            Integer r24 = r3.releaseYear;
            if (r24 == null) goto L69;
            setReleaseYear(r24);
        L69:
            Integer r25 = r3.releaseMonth;
            if (r25 == null) goto L72;
            setReleaseMonth(r25);
        L72:
            Integer r26 = r3.releaseDay;
            if (r26 == null) goto L75;
            setReleaseDay(r26);
        L75:
            CharSequence r27 = r3.writer;
            if (r27 == null) goto L78;
            setWriter(r27);
        L78:
            CharSequence r28 = r3.composer;
            if (r28 == null) goto L81;
            setComposer(r28);
        L81:
            CharSequence r29 = r3.conductor;
            if (r29 == null) goto L84;
            setConductor(r29);
        L84:
            Integer r30 = r3.discNumber;
            if (r30 == null) goto L87;
            setDiscNumber(r30);
        L87:
            Integer r31 = r3.totalDiscCount;
            if (r31 == null) goto L90;
            setTotalDiscCount(r31);
        L90:
            CharSequence r32 = r3.genre;
            if (r32 == null) goto L93;
            setGenre(r32);
        L93:
            CharSequence r33 = r3.compilation;
            if (r33 == null) goto L96;
            setCompilation(r33);
        L96:
            CharSequence r34 = r3.station;
            if (r34 == null) goto L99;
            setStation(r34);
        L99:
            Integer r35 = r3.mediaType;
            if (r35 == null) goto L102;
            setMediaType(r35);
        L102:
            Bundle r36 = r3.extras;
            if (r36 == null) goto L106;
            setExtras(r36);
        L106:
            if (r3.supportedCommands.isEmpty() == true) goto L108;
            setSupportedCommands(r3.supportedCommands);
            goto L108
        L37:
            if (r3.artworkData == null) goto L39;
        L108:
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder populateFromMetadata(Metadata r3) {
            int r4 = 0;
        L4:
            if (r4 >= r3.length()) goto L6;
            r3.get(r4).populateMediaMetadata(this);
            r4 = r4 + 1;
            goto L4
        L6:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAlbumArtist(@Nullable CharSequence r3) {
            this.albumArtist = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAlbumTitle(@Nullable CharSequence r3) {
            this.albumTitle = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setArtist(@Nullable CharSequence r3) {
            this.artist = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setArtworkData(@Nullable byte[] r3) {
            return setArtworkData(r3, null);
        }

        @CanIgnoreReturnValue
        public Builder setArtworkUri(@Nullable Uri r3) {
            this.artworkUri = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setAuthor(@Nullable CharSequence r3) {
            this.author = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setCompilation(@Nullable CharSequence r3) {
            this.compilation = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setComposer(@Nullable CharSequence r3) {
            this.composer = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setConductor(@Nullable CharSequence r3) {
            this.conductor = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDescription(@Nullable CharSequence r3) {
            this.description = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDiscNumber(@Nullable Integer r3) {
            this.discNumber = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDisplayTitle(@Nullable CharSequence r3) {
            this.displayTitle = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDurationMs(@Nullable Long r5) {
            if (r5 != null) goto L4;
        L7:
            boolean r3 = true;
        L8:
            Preconditions.d(r3);
            this.durationMs = r5;
            return this;
        L4:
            if (r5.longValue() >= 0) goto L7;
            r3 = false;
            goto L8
        }

        @CanIgnoreReturnValue
        public Builder setExtras(@Nullable Bundle r3) {
            this.extras = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @Deprecated
        public Builder setFolderType(@Nullable Integer r3) {
            this.folderType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setGenre(@Nullable CharSequence r3) {
            this.genre = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setIsBrowsable(@Nullable Boolean r3) {
            this.isBrowsable = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setIsPlayable(@Nullable Boolean r3) {
            this.isPlayable = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMediaType(@Nullable Integer r3) {
            this.mediaType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOverallRating(@Nullable Rating r3) {
            this.overallRating = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRecordingDay(@IntRange(from = 1, to = 31) @Nullable Integer r3) {
            this.recordingDay = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRecordingMonth(@IntRange(from = 1, to = 12) @Nullable Integer r3) {
            this.recordingMonth = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRecordingYear(@Nullable Integer r3) {
            this.recordingYear = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setReleaseDay(@IntRange(from = 1, to = 31) @Nullable Integer r3) {
            this.releaseDay = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setReleaseMonth(@IntRange(from = 1, to = 12) @Nullable Integer r3) {
            this.releaseMonth = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setReleaseYear(@Nullable Integer r3) {
            this.releaseYear = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setStation(@Nullable CharSequence r3) {
            this.station = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSubtitle(@Nullable CharSequence r3) {
            this.subtitle = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setSupportedCommands(List<String> r3) {
            this.supportedCommands = ImmutableList.y(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTitle(@Nullable CharSequence r3) {
            this.title = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTotalDiscCount(@Nullable Integer r3) {
            this.totalDiscCount = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTotalTrackCount(@Nullable Integer r3) {
            this.totalTrackCount = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTrackNumber(@Nullable Integer r3) {
            this.trackNumber = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUserRating(@Nullable Rating r3) {
            this.userRating = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setWriter(@Nullable CharSequence r3) {
            this.writer = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setYear(@Nullable Integer r3) {
            return setRecordingYear(r3);
        }

        public Builder() {
            this.supportedCommands = ImmutableList.F();
        }

        @CanIgnoreReturnValue
        public Builder setArtworkData(@Nullable byte[] r3, @Nullable Integer r4) {
            if (r3 != null) goto L4;
            byte[] r5 = null;
        L5:
            this.artworkData = r5;
            this.artworkDataType = r4;
            return this;
        L4:
            r5 = (byte[]) r3.clone();
            goto L5
        }

        private Builder(MediaMetadata r3) {
            this.title = r3.title;
            this.artist = r3.artist;
            this.albumTitle = r3.albumTitle;
            this.albumArtist = r3.albumArtist;
            this.displayTitle = r3.displayTitle;
            this.subtitle = r3.subtitle;
            this.description = r3.description;
            this.durationMs = r3.durationMs;
            this.userRating = r3.userRating;
            this.overallRating = r3.overallRating;
            this.artworkData = r3.artworkData;
            this.artworkDataType = r3.artworkDataType;
            this.artworkUri = r3.artworkUri;
            this.trackNumber = r3.trackNumber;
            this.totalTrackCount = r3.totalTrackCount;
            this.folderType = r3.folderType;
            this.isBrowsable = r3.isBrowsable;
            this.isPlayable = r3.isPlayable;
            this.recordingYear = r3.recordingYear;
            this.recordingMonth = r3.recordingMonth;
            this.recordingDay = r3.recordingDay;
            this.releaseYear = r3.releaseYear;
            this.releaseMonth = r3.releaseMonth;
            this.releaseDay = r3.releaseDay;
            this.writer = r3.writer;
            this.author = r3.author;
            this.composer = r3.composer;
            this.conductor = r3.conductor;
            this.discNumber = r3.discNumber;
            this.totalDiscCount = r3.totalDiscCount;
            this.genre = r3.genre;
            this.compilation = r3.compilation;
            this.station = r3.station;
            this.mediaType = r3.mediaType;
            this.supportedCommands = r3.supportedCommands;
            this.extras = r3.extras;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder populateFromMetadata(List<Metadata> r6) {
            int r3 = 0;
        L4:
            if (r3 >= r6.size()) goto L10;
            Metadata r4 = r6.get(r3);
            int r5 = 0;
        L7:
            if (r5 >= r4.length()) goto L9;
            r4.get(r5).populateMediaMetadata(this);
            r5 = r5 + 1;
            goto L7
        L9:
            r3 = r3 + 1;
            goto L4
        L10:
            return this;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PictureType {
    }

    static {
        EMPTY = new Builder().build();
        FIELD_TITLE = Util.intToStringMaxRadix(0);
        FIELD_ARTIST = Util.intToStringMaxRadix(1);
        FIELD_ALBUM_TITLE = Util.intToStringMaxRadix(2);
        FIELD_ALBUM_ARTIST = Util.intToStringMaxRadix(3);
        FIELD_DISPLAY_TITLE = Util.intToStringMaxRadix(4);
        FIELD_SUBTITLE = Util.intToStringMaxRadix(5);
        FIELD_DESCRIPTION = Util.intToStringMaxRadix(6);
        FIELD_USER_RATING = Util.intToStringMaxRadix(8);
        FIELD_OVERALL_RATING = Util.intToStringMaxRadix(9);
        FIELD_ARTWORK_DATA = Util.intToStringMaxRadix(10);
        FIELD_ARTWORK_URI = Util.intToStringMaxRadix(11);
        FIELD_TRACK_NUMBER = Util.intToStringMaxRadix(12);
        FIELD_TOTAL_TRACK_COUNT = Util.intToStringMaxRadix(13);
        FIELD_FOLDER_TYPE = Util.intToStringMaxRadix(14);
        FIELD_IS_PLAYABLE = Util.intToStringMaxRadix(15);
        FIELD_RECORDING_YEAR = Util.intToStringMaxRadix(16);
        FIELD_RECORDING_MONTH = Util.intToStringMaxRadix(17);
        FIELD_RECORDING_DAY = Util.intToStringMaxRadix(18);
        FIELD_RELEASE_YEAR = Util.intToStringMaxRadix(19);
        FIELD_RELEASE_MONTH = Util.intToStringMaxRadix(20);
        FIELD_RELEASE_DAY = Util.intToStringMaxRadix(21);
        FIELD_WRITER = Util.intToStringMaxRadix(22);
        FIELD_COMPOSER = Util.intToStringMaxRadix(23);
        FIELD_CONDUCTOR = Util.intToStringMaxRadix(24);
        FIELD_DISC_NUMBER = Util.intToStringMaxRadix(25);
        FIELD_TOTAL_DISC_COUNT = Util.intToStringMaxRadix(26);
        FIELD_GENRE = Util.intToStringMaxRadix(27);
        FIELD_COMPILATION = Util.intToStringMaxRadix(28);
        FIELD_ARTWORK_DATA_TYPE = Util.intToStringMaxRadix(29);
        FIELD_STATION = Util.intToStringMaxRadix(30);
        FIELD_MEDIA_TYPE = Util.intToStringMaxRadix(31);
        FIELD_IS_BROWSABLE = Util.intToStringMaxRadix(32);
        FIELD_DURATION_MS = Util.intToStringMaxRadix(33);
        FIELD_SUPPORTED_COMMANDS = Util.intToStringMaxRadix(34);
        FIELD_EXTRAS = Util.intToStringMaxRadix(1000);
    }

    /* synthetic */ MediaMetadata(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    @UnstableApi
    public static MediaMetadata fromBundle(Bundle r5) {
        Builder r3 = new Builder();
        Builder r4 = r3.setTitle(r5.getCharSequence(FIELD_TITLE)).setArtist(r5.getCharSequence(FIELD_ARTIST)).setAlbumTitle(r5.getCharSequence(FIELD_ALBUM_TITLE)).setAlbumArtist(r5.getCharSequence(FIELD_ALBUM_ARTIST)).setDisplayTitle(r5.getCharSequence(FIELD_DISPLAY_TITLE)).setSubtitle(r5.getCharSequence(FIELD_SUBTITLE)).setDescription(r5.getCharSequence(FIELD_DESCRIPTION));
        byte[] r6 = r5.getByteArray(FIELD_ARTWORK_DATA);
        String r7 = FIELD_ARTWORK_DATA_TYPE;
        if (r5.containsKey(r7) == false) goto L5;
        Integer r8 = Integer.valueOf(r5.getInt(r7));
    L6:
        r4.setArtworkData(r6, r8).setArtworkUri((Uri) r5.getParcelable(FIELD_ARTWORK_URI)).setWriter(r5.getCharSequence(FIELD_WRITER)).setComposer(r5.getCharSequence(FIELD_COMPOSER)).setConductor(r5.getCharSequence(FIELD_CONDUCTOR)).setGenre(r5.getCharSequence(FIELD_GENRE)).setCompilation(r5.getCharSequence(FIELD_COMPILATION)).setStation(r5.getCharSequence(FIELD_STATION)).setExtras(Util.convertToNullIfInvalid(r5.getBundle(FIELD_EXTRAS)));
        String r9 = FIELD_USER_RATING;
        if (r5.containsKey(r9) == false) goto L11;
        Bundle r10 = r5.getBundle(r9);
        if (r10 == null) goto L11;
        r3.setUserRating(Rating.fromBundle(r10));
    L11:
        String r11 = FIELD_OVERALL_RATING;
        if (r5.containsKey(r11) == false) goto L16;
        Bundle r12 = r5.getBundle(r11);
        if (r12 == null) goto L16;
        r3.setOverallRating(Rating.fromBundle(r12));
    L16:
        String r13 = FIELD_DURATION_MS;
        if (r5.containsKey(r13) == false) goto L19;
        r3.setDurationMs(Long.valueOf(r5.getLong(r13)));
    L19:
        String r14 = FIELD_TRACK_NUMBER;
        if (r5.containsKey(r14) == false) goto L22;
        r3.setTrackNumber(Integer.valueOf(r5.getInt(r14)));
    L22:
        String r15 = FIELD_TOTAL_TRACK_COUNT;
        if (r5.containsKey(r15) == false) goto L25;
        r3.setTotalTrackCount(Integer.valueOf(r5.getInt(r15)));
    L25:
        String r16 = FIELD_FOLDER_TYPE;
        if (r5.containsKey(r16) == false) goto L28;
        r3.setFolderType(Integer.valueOf(r5.getInt(r16)));
    L28:
        String r17 = FIELD_IS_BROWSABLE;
        if (r5.containsKey(r17) == false) goto L31;
        r3.setIsBrowsable(Boolean.valueOf(r5.getBoolean(r17)));
    L31:
        String r18 = FIELD_IS_PLAYABLE;
        if (r5.containsKey(r18) == false) goto L34;
        r3.setIsPlayable(Boolean.valueOf(r5.getBoolean(r18)));
    L34:
        String r19 = FIELD_RECORDING_YEAR;
        if (r5.containsKey(r19) == false) goto L37;
        r3.setRecordingYear(Integer.valueOf(r5.getInt(r19)));
    L37:
        String r20 = FIELD_RECORDING_MONTH;
        if (r5.containsKey(r20) == false) goto L40;
        r3.setRecordingMonth(Integer.valueOf(r5.getInt(r20)));
    L40:
        String r21 = FIELD_RECORDING_DAY;
        if (r5.containsKey(r21) == false) goto L43;
        r3.setRecordingDay(Integer.valueOf(r5.getInt(r21)));
    L43:
        String r22 = FIELD_RELEASE_YEAR;
        if (r5.containsKey(r22) == false) goto L46;
        r3.setReleaseYear(Integer.valueOf(r5.getInt(r22)));
    L46:
        String r23 = FIELD_RELEASE_MONTH;
        if (r5.containsKey(r23) == false) goto L49;
        r3.setReleaseMonth(Integer.valueOf(r5.getInt(r23)));
    L49:
        String r24 = FIELD_RELEASE_DAY;
        if (r5.containsKey(r24) == false) goto L52;
        r3.setReleaseDay(Integer.valueOf(r5.getInt(r24)));
    L52:
        String r25 = FIELD_DISC_NUMBER;
        if (r5.containsKey(r25) == false) goto L55;
        r3.setDiscNumber(Integer.valueOf(r5.getInt(r25)));
    L55:
        String r26 = FIELD_TOTAL_DISC_COUNT;
        if (r5.containsKey(r26) == false) goto L58;
        r3.setTotalDiscCount(Integer.valueOf(r5.getInt(r26)));
    L58:
        String r27 = FIELD_MEDIA_TYPE;
        if (r5.containsKey(r27) == false) goto L61;
        r3.setMediaType(Integer.valueOf(r5.getInt(r27)));
    L61:
        ArrayList<String> r28 = r5.getStringArrayList(FIELD_SUPPORTED_COMMANDS);
        if (r28 == null) goto L65;
        r3.setSupportedCommands(r28);
    L65:
        return r3.build();
    L5:
        r8 = null;
        goto L6
    }

    private static int getFolderTypeFromMediaType(int r3) {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L15;
            case 3: goto L15;
            case 4: goto L15;
            case 5: goto L15;
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L15;
            case 13: goto L15;
            case 14: goto L15;
            case 15: goto L15;
            case 16: goto L15;
            case 17: goto L15;
            case 18: goto L15;
            case 19: goto L15;
            case 20: goto L3;
            case 21: goto L13;
            case 22: goto L11;
            case 23: goto L9;
            case 24: goto L7;
            case 25: goto L5;
            case 26: goto L3;
            case 27: goto L3;
            case 28: goto L3;
            case 29: goto L3;
            case 30: goto L3;
            case 31: goto L15;
            case 32: goto L15;
            case 33: goto L15;
            case 34: goto L15;
            case 35: goto L15;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 6;
    L7:
        return 5;
    L9:
        return 4;
    L11:
        return 3;
    L13:
        return 2;
    L15:
        return 1;
    }

    private static int getMediaTypeFromFolderType(int r3) {
        switch(r3) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L5;
            default: goto L3;
        };
    L3:
        return 20;
    L5:
        return 25;
    L7:
        return 24;
    L9:
        return 23;
    L11:
        return 22;
    L13:
        return 21;
    L15:
        return 0;
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L88:
        return false;
    L8:
        if (MediaMetadata.class != r5.getClass()) goto L88;
        MediaMetadata r6 = (MediaMetadata) r5;
        if (TextUtils.equals(this.title, r6.title) == false) goto L88;
        if (TextUtils.equals(this.artist, r6.artist) == false) goto L88;
        if (TextUtils.equals(this.albumTitle, r6.albumTitle) == false) goto L88;
        if (TextUtils.equals(this.albumArtist, r6.albumArtist) == false) goto L88;
        if (TextUtils.equals(this.displayTitle, r6.displayTitle) == false) goto L88;
        if (TextUtils.equals(this.subtitle, r6.subtitle) == false) goto L88;
        if (TextUtils.equals(this.description, r6.description) == false) goto L88;
        if (Objects.equals(this.durationMs, r6.durationMs) == false) goto L88;
        if (Objects.equals(this.userRating, r6.userRating) == false) goto L88;
        if (Objects.equals(this.overallRating, r6.overallRating) == false) goto L88;
        if (Arrays.equals(this.artworkData, r6.artworkData) == false) goto L88;
        if (Objects.equals(this.artworkDataType, r6.artworkDataType) == false) goto L88;
        if (Objects.equals(this.artworkUri, r6.artworkUri) == false) goto L88;
        if (Objects.equals(this.trackNumber, r6.trackNumber) == false) goto L88;
        if (Objects.equals(this.totalTrackCount, r6.totalTrackCount) == false) goto L88;
        if (Objects.equals(this.folderType, r6.folderType) == false) goto L88;
        if (Objects.equals(this.isBrowsable, r6.isBrowsable) == false) goto L88;
        if (Objects.equals(this.isPlayable, r6.isPlayable) == false) goto L88;
        if (Objects.equals(this.recordingYear, r6.recordingYear) == false) goto L88;
        if (Objects.equals(this.recordingMonth, r6.recordingMonth) == false) goto L88;
        if (Objects.equals(this.recordingDay, r6.recordingDay) == false) goto L88;
        if (Objects.equals(this.releaseYear, r6.releaseYear) == false) goto L88;
        if (Objects.equals(this.releaseMonth, r6.releaseMonth) == false) goto L88;
        if (Objects.equals(this.releaseDay, r6.releaseDay) == false) goto L88;
        if (TextUtils.equals(this.writer, r6.writer) == false) goto L88;
        if (TextUtils.equals(this.composer, r6.composer) == false) goto L88;
        if (TextUtils.equals(this.conductor, r6.conductor) == false) goto L88;
        if (Objects.equals(this.discNumber, r6.discNumber) == false) goto L88;
        if (Objects.equals(this.totalDiscCount, r6.totalDiscCount) == false) goto L88;
        if (TextUtils.equals(this.genre, r6.genre) == false) goto L88;
        if (TextUtils.equals(this.compilation, r6.compilation) == false) goto L88;
        if (TextUtils.equals(this.station, r6.station) == false) goto L88;
        if (Objects.equals(this.mediaType, r6.mediaType) == false) goto L88;
        if (Objects.equals(this.supportedCommands, r6.supportedCommands) == false) goto L88;
        if (this.extras != null) goto L81;
        boolean r3 = true;
    L83:
        if (r6.extras != null) goto L85;
        boolean r7 = true;
    L86:
        if (r3 != r7) goto L88;
        return true;
    L85:
        r7 = false;
        goto L86
    L81:
        r3 = false;
        goto L83
    }

    public int hashCode() {
        CharSequence r3 = this.title;
        CharSequence r4 = this.artist;
        CharSequence r5 = this.albumTitle;
        CharSequence r6 = this.albumArtist;
        CharSequence r7 = this.displayTitle;
        CharSequence r8 = this.subtitle;
        CharSequence r9 = this.description;
        Long r10 = this.durationMs;
        Rating r11 = this.userRating;
        Rating r12 = this.overallRating;
        Integer r13 = Integer.valueOf(Arrays.hashCode(this.artworkData));
        Integer r14 = this.artworkDataType;
        Uri r15 = this.artworkUri;
        Integer r16 = this.trackNumber;
        Integer r17 = this.totalTrackCount;
        Integer r18 = this.folderType;
        Boolean r19 = this.isBrowsable;
        Boolean r20 = this.isPlayable;
        Integer r21 = this.recordingYear;
        Integer r22 = this.recordingMonth;
        Integer r23 = this.recordingDay;
        Integer r24 = this.releaseYear;
        Integer r25 = this.releaseMonth;
        Integer r26 = this.releaseDay;
        CharSequence r27 = this.writer;
        CharSequence r28 = this.composer;
        CharSequence r29 = this.conductor;
        Integer r30 = this.discNumber;
        Integer r31 = this.totalDiscCount;
        CharSequence r32 = this.genre;
        CharSequence r33 = this.compilation;
        CharSequence r34 = this.station;
        Integer r35 = this.mediaType;
        if (this.extras != null) goto L5;
        boolean r36 = true;
    L7:
        return Objects.hash(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, Boolean.valueOf(r36), this.supportedCommands});
    L5:
        r36 = false;
        goto L7
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        CharSequence r4 = this.title;
        if (r4 == null) goto L5;
        r3.putCharSequence(FIELD_TITLE, r4);
    L5:
        CharSequence r5 = this.artist;
        if (r5 == null) goto L8;
        r3.putCharSequence(FIELD_ARTIST, r5);
    L8:
        CharSequence r6 = this.albumTitle;
        if (r6 == null) goto L11;
        r3.putCharSequence(FIELD_ALBUM_TITLE, r6);
    L11:
        CharSequence r7 = this.albumArtist;
        if (r7 == null) goto L14;
        r3.putCharSequence(FIELD_ALBUM_ARTIST, r7);
    L14:
        CharSequence r8 = this.displayTitle;
        if (r8 == null) goto L17;
        r3.putCharSequence(FIELD_DISPLAY_TITLE, r8);
    L17:
        CharSequence r9 = this.subtitle;
        if (r9 == null) goto L20;
        r3.putCharSequence(FIELD_SUBTITLE, r9);
    L20:
        CharSequence r10 = this.description;
        if (r10 == null) goto L23;
        r3.putCharSequence(FIELD_DESCRIPTION, r10);
    L23:
        Long r11 = this.durationMs;
        if (r11 == null) goto L26;
        r3.putLong(FIELD_DURATION_MS, r11.longValue());
    L26:
        byte[] r12 = this.artworkData;
        if (r12 == null) goto L29;
        r3.putByteArray(FIELD_ARTWORK_DATA, r12);
    L29:
        Uri r13 = this.artworkUri;
        if (r13 == null) goto L32;
        r3.putParcelable(FIELD_ARTWORK_URI, r13);
    L32:
        CharSequence r14 = this.writer;
        if (r14 == null) goto L35;
        r3.putCharSequence(FIELD_WRITER, r14);
    L35:
        CharSequence r15 = this.composer;
        if (r15 == null) goto L38;
        r3.putCharSequence(FIELD_COMPOSER, r15);
    L38:
        CharSequence r16 = this.conductor;
        if (r16 == null) goto L41;
        r3.putCharSequence(FIELD_CONDUCTOR, r16);
    L41:
        CharSequence r17 = this.genre;
        if (r17 == null) goto L44;
        r3.putCharSequence(FIELD_GENRE, r17);
    L44:
        CharSequence r18 = this.compilation;
        if (r18 == null) goto L47;
        r3.putCharSequence(FIELD_COMPILATION, r18);
    L47:
        CharSequence r19 = this.station;
        if (r19 == null) goto L50;
        r3.putCharSequence(FIELD_STATION, r19);
    L50:
        Rating r20 = this.userRating;
        if (r20 == null) goto L53;
        r3.putBundle(FIELD_USER_RATING, r20.toBundle());
    L53:
        Rating r21 = this.overallRating;
        if (r21 == null) goto L56;
        r3.putBundle(FIELD_OVERALL_RATING, r21.toBundle());
    L56:
        Integer r22 = this.trackNumber;
        if (r22 == null) goto L59;
        r3.putInt(FIELD_TRACK_NUMBER, r22.intValue());
    L59:
        Integer r23 = this.totalTrackCount;
        if (r23 == null) goto L62;
        r3.putInt(FIELD_TOTAL_TRACK_COUNT, r23.intValue());
    L62:
        Integer r24 = this.folderType;
        if (r24 == null) goto L65;
        r3.putInt(FIELD_FOLDER_TYPE, r24.intValue());
    L65:
        Boolean r25 = this.isBrowsable;
        if (r25 == null) goto L68;
        r3.putBoolean(FIELD_IS_BROWSABLE, r25.booleanValue());
    L68:
        Boolean r26 = this.isPlayable;
        if (r26 == null) goto L71;
        r3.putBoolean(FIELD_IS_PLAYABLE, r26.booleanValue());
    L71:
        Integer r27 = this.recordingYear;
        if (r27 == null) goto L74;
        r3.putInt(FIELD_RECORDING_YEAR, r27.intValue());
    L74:
        Integer r28 = this.recordingMonth;
        if (r28 == null) goto L77;
        r3.putInt(FIELD_RECORDING_MONTH, r28.intValue());
    L77:
        Integer r29 = this.recordingDay;
        if (r29 == null) goto L80;
        r3.putInt(FIELD_RECORDING_DAY, r29.intValue());
    L80:
        Integer r30 = this.releaseYear;
        if (r30 == null) goto L83;
        r3.putInt(FIELD_RELEASE_YEAR, r30.intValue());
    L83:
        Integer r31 = this.releaseMonth;
        if (r31 == null) goto L86;
        r3.putInt(FIELD_RELEASE_MONTH, r31.intValue());
    L86:
        Integer r32 = this.releaseDay;
        if (r32 == null) goto L89;
        r3.putInt(FIELD_RELEASE_DAY, r32.intValue());
    L89:
        Integer r33 = this.discNumber;
        if (r33 == null) goto L92;
        r3.putInt(FIELD_DISC_NUMBER, r33.intValue());
    L92:
        Integer r34 = this.totalDiscCount;
        if (r34 == null) goto L95;
        r3.putInt(FIELD_TOTAL_DISC_COUNT, r34.intValue());
    L95:
        Integer r35 = this.artworkDataType;
        if (r35 == null) goto L98;
        r3.putInt(FIELD_ARTWORK_DATA_TYPE, r35.intValue());
    L98:
        Integer r36 = this.mediaType;
        if (r36 == null) goto L102;
        r3.putInt(FIELD_MEDIA_TYPE, r36.intValue());
    L102:
        if (this.supportedCommands.isEmpty() == true) goto L104;
        r3.putStringArrayList(FIELD_SUPPORTED_COMMANDS, new ArrayList(this.supportedCommands));
    L104:
        Bundle r37 = this.extras;
        if (r37 == null) goto L107;
        r3.putBundle(FIELD_EXTRAS, r37);
    L107:
        return r3;
    }

    private MediaMetadata(Builder r7) {
        Boolean r3 = Builder.access$100(r7);
        Integer r4 = Builder.access$200(r7);
        Integer r5 = Builder.access$300(r7);
        boolean r6 = false;
        int r8 = 0;
        if (r3 != null) goto L5;
        if (r4 != null) goto L15;
    L21:
        this.title = Builder.access$400(r7);
        this.artist = Builder.access$500(r7);
        this.albumTitle = Builder.access$600(r7);
        this.albumArtist = Builder.access$700(r7);
        this.displayTitle = Builder.access$800(r7);
        this.subtitle = Builder.access$900(r7);
        this.description = Builder.access$1000(r7);
        this.durationMs = Builder.access$1100(r7);
        this.userRating = Builder.access$1200(r7);
        this.overallRating = Builder.access$1300(r7);
        this.artworkData = Builder.access$1400(r7);
        this.artworkDataType = Builder.access$1500(r7);
        this.artworkUri = Builder.access$1600(r7);
        this.trackNumber = Builder.access$1700(r7);
        this.totalTrackCount = Builder.access$1800(r7);
        this.folderType = r4;
        this.isBrowsable = r3;
        this.isPlayable = Builder.access$1900(r7);
        this.year = Builder.access$2000(r7);
        this.recordingYear = Builder.access$2000(r7);
        this.recordingMonth = Builder.access$2100(r7);
        this.recordingDay = Builder.access$2200(r7);
        this.releaseYear = Builder.access$2300(r7);
        this.releaseMonth = Builder.access$2400(r7);
        this.releaseDay = Builder.access$2500(r7);
        this.writer = Builder.access$2600(r7);
        this.author = Builder.access$2700(r7);
        this.composer = Builder.access$2800(r7);
        this.conductor = Builder.access$2900(r7);
        this.discNumber = Builder.access$3000(r7);
        this.totalDiscCount = Builder.access$3100(r7);
        this.genre = Builder.access$3200(r7);
        this.compilation = Builder.access$3300(r7);
        this.station = Builder.access$3400(r7);
        this.mediaType = r5;
        this.supportedCommands = Builder.access$3500(r7);
        this.extras = Builder.access$3600(r7);
        return;
    L15:
        if (r4.intValue() == (-1)) goto L17;
        r6 = true;
    L17:
        r3 = Boolean.valueOf(r6);
        if (r6 == false) goto L21;
        if (r5 != null) goto L21;
        r5 = Integer.valueOf(getMediaTypeFromFolderType(r4.intValue()));
        goto L21
    L5:
        if (r3.booleanValue() == true) goto L7;
        r4 = -1;
        goto L21
    L7:
        if (r4 != null) goto L9;
    L10:
        if (r5 == null) goto L12;
        r8 = getFolderTypeFromMediaType(r5.intValue());
    L12:
        r4 = Integer.valueOf(r8);
        goto L21
    L9:
        if (r4.intValue() != (-1)) goto L21;
        goto L10
    }
}
