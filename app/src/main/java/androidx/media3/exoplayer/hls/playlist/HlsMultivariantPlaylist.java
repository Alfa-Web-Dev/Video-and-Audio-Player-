package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class HlsMultivariantPlaylist extends HlsPlaylist {
    public static final HlsMultivariantPlaylist EMPTY = null;
    public static final int GROUP_INDEX_AUDIO = 1;
    public static final int GROUP_INDEX_SUBTITLE = 2;
    public static final int GROUP_INDEX_VARIANT = 0;
    public final List<Rendition> audios;
    public final List<Rendition> closedCaptions;
    public final List<Uri> mediaPlaylistUrls;

    @Nullable
    public final Format muxedAudioFormat;

    @Nullable
    public final List<Format> muxedCaptionFormats;
    public final List<DrmInitData> sessionKeyDrmInitData;
    public final List<Rendition> subtitles;
    public final Map<String, String> variableDefinitions;
    public final List<Variant> variants;
    public final List<Rendition> videos;

    public static final class Rendition {
        public final Format format;
        public final String groupId;
        public final String name;

        @Nullable
        public final Uri url;

        public Rendition(@Nullable Uri r3, Format r4, String r5, String r6) {
            this.url = r3;
            this.format = r4;
            this.groupId = r5;
            this.name = r6;
        }
    }

    public static final class Variant {

        @Nullable
        public final String audioGroupId;

        @Nullable
        public final String captionGroupId;
        public final Format format;

        @Nullable
        public final String subtitleGroupId;
        public final Uri url;

        @Nullable
        public final String videoGroupId;

        public Variant(Uri r3, Format r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
            this.url = r3;
            this.format = r4;
            this.videoGroupId = r5;
            this.audioGroupId = r6;
            this.subtitleGroupId = r7;
            this.captionGroupId = r8;
        }

        public static Variant createMediaPlaylistVariantUrl(Uri r8) {
            return new Variant(r8, new Format.Builder().setId("0").setContainerMimeType("application/x-mpegURL").build(), null, null, null, null);
        }

        public Variant copyWithFormat(Format r8) {
            return new Variant(this.url, r8, this.videoGroupId, this.audioGroupId, this.subtitleGroupId, this.captionGroupId);
        }
    }

    static {
        List r3 = Collections.EMPTY_LIST;
        EMPTY = new HlsMultivariantPlaylist("", r3, r3, r3, r3, r3, r3, null, r3, false, Collections.EMPTY_MAP, r3);
    }

    public HlsMultivariantPlaylist(String r3, List<String> r4, List<Variant> r5, List<Rendition> r6, List<Rendition> r7, List<Rendition> r8, List<Rendition> r9, @Nullable Format r10, @Nullable List<Format> r11, boolean r12, Map<String, String> r13, List<DrmInitData> r14) {
        super(r3, r4, r12);
        this.mediaPlaylistUrls = Collections.unmodifiableList(getMediaPlaylistUrls(r5, r6, r7, r8, r9));
        this.variants = Collections.unmodifiableList(r5);
        this.videos = Collections.unmodifiableList(r6);
        this.audios = Collections.unmodifiableList(r7);
        this.subtitles = Collections.unmodifiableList(r8);
        this.closedCaptions = Collections.unmodifiableList(r9);
        this.muxedAudioFormat = r10;
        if (r11 == null) goto L5;
        List<Format> r15 = Collections.unmodifiableList(r11);
    L6:
        this.muxedCaptionFormats = r15;
        this.variableDefinitions = Collections.unmodifiableMap(r13);
        this.sessionKeyDrmInitData = Collections.unmodifiableList(r14);
        return;
    L5:
        r15 = null;
        goto L6
    }

    private static void addMediaPlaylistUrls(List<Rendition> r3, List<Uri> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L11;
        Uri r6 = r3.get(r5).url;
        if (r6 == null) goto L10;
        if (r4.contains(r6) == true) goto L10;
        r4.add(r6);
    L10:
        r5 = r5 + 1;
        goto L4
    }

    private static <T> List<T> copyStreams(List<T> r7, int r8, List<StreamKey> r9) {
        ArrayList r3 = new ArrayList(r9.size());
        int r4 = 0;
    L4:
        if (r4 >= r7.size()) goto L15;
        T r5 = r7.get(r4);
        int r6 = 0;
    L7:
        if (r6 >= r9.size()) goto L14;
        StreamKey r10 = r9.get(r6);
        if (r10.groupIndex != r8) goto L13;
        if (r10.streamIndex != r4) goto L13;
        r3.add(r5);
    L13:
        r6 = r6 + 1;
    L14:
        r4 = r4 + 1;
        goto L4
    L15:
        return r3;
    }

    public static HlsMultivariantPlaylist createSingleVariantMultivariantPlaylist(String r13) {
        List r3 = Collections.singletonList(Variant.createMediaPlaylistVariantUrl(Uri.parse(r13)));
        List r4 = Collections.EMPTY_LIST;
        return new HlsMultivariantPlaylist("", r4, r3, r4, r4, r4, r4, null, null, false, Collections.EMPTY_MAP, r4);
    }

    private static List<Uri> getMediaPlaylistUrls(List<Variant> r4, List<Rendition> r5, List<Rendition> r6, List<Rendition> r7, List<Rendition> r8) {
        ArrayList r3 = new ArrayList();
        int r9 = 0;
    L4:
        if (r9 >= r4.size()) goto L9;
        Uri r10 = r4.get(r9).url;
        if (r3.contains(r10) == true) goto L8;
        r3.add(r10);
    L8:
        r9 = r9 + 1;
        goto L4
    L9:
        addMediaPlaylistUrls(r5, r3);
        addMediaPlaylistUrls(r6, r3);
        addMediaPlaylistUrls(r7, r3);
        addMediaPlaylistUrls(r8, r3);
        return r3;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    /* JADX INFO: renamed from: copy, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ HlsPlaylist copy2(List r3) {
        return copy(r3);
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public HlsPlaylist copy(List<StreamKey> r14) {
        String r3 = this.baseUri;
        List<String> r4 = this.tags;
        List r5 = copyStreams(this.variants, 0, r14);
        List r6 = Collections.EMPTY_LIST;
        return new HlsMultivariantPlaylist(r3, r4, r5, r6, copyStreams(this.audios, 1, r14), copyStreams(this.subtitles, 2, r14), r6, this.muxedAudioFormat, this.muxedCaptionFormats, this.hasIndependentSegments, this.variableDefinitions, this.sessionKeyDrmInitData);
    }
}
