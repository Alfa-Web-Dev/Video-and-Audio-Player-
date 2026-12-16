package com.rocks.smartplaylist.data;

import androidx.core.app.FrameMetricsAggregator;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes6.dex */
@Entity(indices = {@Index(unique = true, value = {"filePath"})}, tableName = SmartPlaylistKeys.TABLE_FAVORITE_AUDIO)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Ji\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00065"}, d2 = {"Lcom/rocks/smartplaylist/data/FavoriteAudioEntity;", "", "id", "", "filePath", "", "songId", "albumId", "title", "artistName", "durationMs", IjkMediaMeta.IJKM_KEY_FORMAT, "favoritedAt", "<init>", "(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "getId", "()J", "setId", "(J)V", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getSongId", "setSongId", "getAlbumId", "setAlbumId", "getTitle", "setTitle", "getArtistName", "setArtistName", "getDurationMs", "setDurationMs", "getFormat", "setFormat", "getFavoritedAt", "setFavoritedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FavoriteAudioEntity {

    @ColumnInfo(name = "albumId")
    private long albumId;

    @ColumnInfo(name = "artistName")
    @Nullable
    private String artistName;

    @ColumnInfo(name = "durationMs")
    private long durationMs;

    @ColumnInfo(name = "favoritedAt")
    private long favoritedAt;

    @ColumnInfo(name = "filePath")
    @NotNull
    private String filePath;

    @ColumnInfo(name = IjkMediaMeta.IJKM_KEY_FORMAT)
    @Nullable
    private String format;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "songId")
    private long songId;

    @ColumnInfo(name = "title")
    @Nullable
    private String title;

    public FavoriteAudioEntity() {
        long r3 = 0;
        String r4 = null;
        long r5 = 0;
        long r6 = 0;
        String r8 = null;
        String r9 = null;
        long r10 = 0;
        String r12 = null;
        long r13 = 0;
        this(r3, r4, r5, r6, r8, r9, r10, r12, r13, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ FavoriteAudioEntity copy$default(FavoriteAudioEntity r16, long r17, String r19, long r20, long r22, String r24, String r25, long r26, String r28, long r29, int r31, Object r32) {
        if ((r31 & 1) == 0) goto L5;
        long r3 = r16.id;
    L7:
        if ((r31 & 2) == 0) goto L9;
        String r4 = r16.filePath;
    L11:
        if ((r31 & 4) == 0) goto L13;
        long r5 = r16.songId;
    L15:
        if ((r31 & 8) == 0) goto L17;
        long r7 = r16.albumId;
    L19:
        if ((r31 & 16) == 0) goto L21;
        String r9 = r16.title;
    L23:
        if ((r31 & 32) == 0) goto L25;
        String r10 = r16.artistName;
    L27:
        if ((r31 & 64) == 0) goto L29;
        long r11 = r16.durationMs;
    L31:
        if ((r31 & 128) == 0) goto L33;
        String r13 = r16.format;
    L35:
        if ((r31 & 256) == 0) goto L38;
        long r30 = r16.favoritedAt;
    L40:
        return r16.copy(r3, r4, r5, r7, r9, r10, r11, r13, r30);
    L38:
        r30 = r29;
        goto L40
    L33:
        r13 = r28;
        goto L35
    L29:
        r11 = r26;
        goto L31
    L25:
        r10 = r25;
        goto L27
    L21:
        r9 = r24;
        goto L23
    L17:
        r7 = r22;
        goto L19
    L13:
        r5 = r20;
        goto L15
    L9:
        r4 = r19;
        goto L11
    L5:
        r3 = r17;
        goto L7
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.filePath;
    }

    public final long component3() {
        return this.songId;
    }

    public final long component4() {
        return this.albumId;
    }

    @Nullable
    public final String component5() {
        return this.title;
    }

    @Nullable
    public final String component6() {
        return this.artistName;
    }

    public final long component7() {
        return this.durationMs;
    }

    @Nullable
    public final String component8() {
        return this.format;
    }

    public final long component9() {
        return this.favoritedAt;
    }

    @NotNull
    public final FavoriteAudioEntity copy(long r17, @NotNull String r19, long r20, long r22, @Nullable String r24, @Nullable String r25, long r26, @Nullable String r28, long r29) {
        Intrinsics.h(r19, "filePath");
        return new FavoriteAudioEntity(r17, r19, r20, r22, r24, r25, r26, r28, r29);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FavoriteAudioEntity) == true) goto L8;
        return false;
    L8:
        FavoriteAudioEntity r9 = (FavoriteAudioEntity) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.filePath, r9.filePath) == true) goto L15;
        return false;
    L15:
        if (this.songId == r9.songId) goto L18;
        return false;
    L18:
        if (this.albumId == r9.albumId) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.title, r9.title) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.artistName, r9.artistName) == true) goto L27;
        return false;
    L27:
        if (this.durationMs == r9.durationMs) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.format, r9.format) == true) goto L33;
        return false;
    L33:
        if (this.favoritedAt == r9.favoritedAt) goto L35;
        return false;
    L35:
        return true;
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    @Nullable
    public final String getArtistName() {
        return this.artistName;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getFavoritedAt() {
        return this.favoritedAt;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    public final String getFormat() {
        return this.format;
    }

    public final long getId() {
        return this.id;
    }

    public final long getSongId() {
        return this.songId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int r3 = ((((((Long.hashCode(this.id) * 31) + this.filePath.hashCode()) * 31) + Long.hashCode(this.songId)) * 31) + Long.hashCode(this.albumId)) * 31;
        String r4 = this.title;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.artistName;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (((r7 + r9) * 31) + Long.hashCode(this.durationMs)) * 31;
        String r11 = this.format;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return ((r10 + r5) * 31) + Long.hashCode(this.favoritedAt);
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final void setAlbumId(long r3) {
        this.albumId = r3;
    }

    public final void setArtistName(@Nullable String r3) {
        this.artistName = r3;
    }

    public final void setDurationMs(long r3) {
        this.durationMs = r3;
    }

    public final void setFavoritedAt(long r3) {
        this.favoritedAt = r3;
    }

    public final void setFilePath(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.filePath = r3;
    }

    public final void setFormat(@Nullable String r3) {
        this.format = r3;
    }

    public final void setId(long r3) {
        this.id = r3;
    }

    public final void setSongId(long r3) {
        this.songId = r3;
    }

    public final void setTitle(@Nullable String r3) {
        this.title = r3;
    }

    @NotNull
    public String toString() {
        return "FavoriteAudioEntity(id=" + this.id + ", filePath=" + this.filePath + ", songId=" + this.songId + ", albumId=" + this.albumId + ", title=" + this.title + ", artistName=" + this.artistName + ", durationMs=" + this.durationMs + ", format=" + this.format + ", favoritedAt=" + this.favoritedAt + ")";
    }

    public FavoriteAudioEntity(long r3, @NotNull String r4, long r5, long r7, @Nullable String r9, @Nullable String r10, long r11, @Nullable String r13, long r14) {
        Intrinsics.h(r4, "filePath");
        this.id = r3;
        this.filePath = r4;
        this.songId = r5;
        this.albumId = r7;
        this.title = r9;
        this.artistName = r10;
        this.durationMs = r11;
        this.format = r13;
        this.favoritedAt = r14;
    }

    public /* synthetic */ FavoriteAudioEntity(long r17, String r19, long r20, long r22, String r24, String r25, long r26, String r28, long r29, int r31, DefaultConstructorMarker r32) {
        if ((r31 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r31 & 2) == 0) goto L9;
        String r3 = "";
    L11:
        if ((r31 & 4) == 0) goto L13;
        long r6 = 0;
    L15:
        if ((r31 & 8) == 0) goto L17;
        long r8 = 0;
    L18:
        String r11 = null;
        if ((r31 & 16) == 0) goto L21;
        String r10 = null;
    L23:
        if ((r31 & 32) == 0) goto L25;
        String r12 = null;
    L27:
        if ((r31 & 64) == 0) goto L29;
        long r13 = 0;
    L31:
        if ((r31 & 128) != 0) goto L35;
        r11 = r28;
    L35:
        if ((r31 & 256) == 0) goto L38;
        long r30 = 0;
    L39:
        this(r4, r3, r6, r8, r10, r12, r13, r11, r30);
        return;
    L38:
        r30 = r29;
        goto L39
    L29:
        r13 = r26;
        goto L31
    L25:
        r12 = r25;
        goto L27
    L21:
        r10 = r24;
        goto L23
    L17:
        r8 = r22;
        goto L18
    L13:
        r6 = r20;
        goto L15
    L9:
        r3 = r19;
        goto L11
    L5:
        r4 = r17;
        goto L7
    }
}
