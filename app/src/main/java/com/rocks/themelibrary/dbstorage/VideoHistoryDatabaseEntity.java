package com.rocks.themelibrary.dbstorage;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Entity
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\bH\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\fHÆ\u0003J\t\u0010G\u001a\u00020\fHÆ\u0003J\t\u0010H\u001a\u00020\fHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00100J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00100J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003JÄ\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\f2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020UHÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010*\"\u0004\b+\u0010,R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010*\"\u0004\b-\u0010,R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010*\"\u0004\b.\u0010,R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010\u001bR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b8\u00100\"\u0004\b9\u00102R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b:\u00100\"\u0004\b;\u00102R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u001d¨\u0006W"}, d2 = {"Lcom/rocks/themelibrary/dbstorage/VideoHistoryDatabaseEntity;", "", "filePath", "", "rowId", "", "folderPath", "folderName", "fileName", "createdTime", "playingTime", "isDirectory", "", "isYoutubeVideo", "isNonYoutubeOnline", "lastPlayedDuration", "newTag", "resolution", "videoSize", "videoDuration", "recentTag", "timeStamp", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZZZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;J)V", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getRowId", "()J", "setRowId", "(J)V", "getFolderPath", "setFolderPath", "getFolderName", "setFolderName", "getFileName", "setFileName", "getCreatedTime", "setCreatedTime", "getPlayingTime", "setPlayingTime", "()Z", "setDirectory", "(Z)V", "setYoutubeVideo", "setNonYoutubeOnline", "getLastPlayedDuration", "()Ljava/lang/Long;", "setLastPlayedDuration", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getNewTag", "setNewTag", "getResolution", "setResolution", "getVideoSize", "setVideoSize", "getVideoDuration", "setVideoDuration", "getRecentTag", "setRecentTag", "getTimeStamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZZZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;J)Lcom/rocks/themelibrary/dbstorage/VideoHistoryDatabaseEntity;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoHistoryDatabaseEntity {
    private long createdTime;

    @Nullable
    private String fileName;

    @PrimaryKey
    @NotNull
    private String filePath;

    @Nullable
    private String folderName;

    @Nullable
    private String folderPath;
    private boolean isDirectory;
    private boolean isNonYoutubeOnline;
    private boolean isYoutubeVideo;

    @Nullable
    private Long lastPlayedDuration;

    @NotNull
    private String newTag;
    private long playingTime;

    @NotNull
    private String recentTag;

    @NotNull
    private String resolution;
    private long rowId;
    private final long timeStamp;

    @Nullable
    private Long videoDuration;

    @Nullable
    private Long videoSize;

    public VideoHistoryDatabaseEntity(@NotNull String r5, long r6, @Nullable String r8, @Nullable String r9, @Nullable String r10, long r11, long r13, boolean r15, boolean r16, boolean r17, @Nullable Long r18, @NotNull String r19, @NotNull String r20, @Nullable Long r21, @Nullable Long r22, @NotNull String r23, long r24) {
        Intrinsics.h(r5, "filePath");
        Intrinsics.h(r19, "newTag");
        Intrinsics.h(r20, "resolution");
        Intrinsics.h(r23, "recentTag");
        this.filePath = r5;
        this.rowId = r6;
        this.folderPath = r8;
        this.folderName = r9;
        this.fileName = r10;
        this.createdTime = r11;
        this.playingTime = r13;
        this.isDirectory = r15;
        this.isYoutubeVideo = r16;
        this.isNonYoutubeOnline = r17;
        this.lastPlayedDuration = r18;
        this.newTag = r19;
        this.resolution = r20;
        this.videoSize = r21;
        this.videoDuration = r22;
        this.recentTag = r23;
        this.timeStamp = r24;
    }

    public static /* synthetic */ VideoHistoryDatabaseEntity copy$default(VideoHistoryDatabaseEntity r17, String r18, long r19, String r21, String r22, String r23, long r24, long r26, boolean r28, boolean r29, boolean r30, Long r31, String r32, String r33, Long r34, Long r35, String r36, long r37, int r39, Object r40) {
        if ((r39 & 1) == 0) goto L5;
        String r3 = r17.filePath;
    L7:
        if ((r39 & 2) == 0) goto L9;
        long r4 = r17.rowId;
    L11:
        if ((r39 & 4) == 0) goto L13;
        String r5 = r17.folderPath;
    L15:
        if ((r39 & 8) == 0) goto L17;
        String r6 = r17.folderName;
    L19:
        if ((r39 & 16) == 0) goto L21;
        String r7 = r17.fileName;
    L23:
        if ((r39 & 32) == 0) goto L25;
        long r8 = r17.createdTime;
    L27:
        if ((r39 & 64) == 0) goto L29;
        long r10 = r17.playingTime;
    L31:
        if ((r39 & 128) == 0) goto L33;
        boolean r12 = r17.isDirectory;
    L35:
        if ((r39 & 256) == 0) goto L37;
        boolean r13 = r17.isYoutubeVideo;
    L39:
        if ((r39 & 512) == 0) goto L41;
        boolean r14 = r17.isNonYoutubeOnline;
    L43:
        if ((r39 & 1024) == 0) goto L45;
        Long r15 = r17.lastPlayedDuration;
    L46:
        String r110 = r3;
        if ((r39 & 2048) == 0) goto L49;
        String r9 = r17.newTag;
    L50:
        String r111 = r9;
        if ((r39 & 4096) == 0) goto L53;
        String r11 = r17.resolution;
    L54:
        String r20 = r11;
        if ((r39 & 8192) == 0) goto L57;
        Long r16 = r17.videoSize;
    L58:
        Long r25 = r16;
        if ((r39 & 16384) == 0) goto L61;
        Long r27 = r17.videoDuration;
    L63:
        if ((r39 & 32768) == 0) goto L65;
        String r38 = r17.recentTag;
    L67:
        if ((r39 & 65536) == 0) goto L70;
        String r210 = r38;
        Long r310 = r27;
        String r311 = r210;
        long r312 = r17.timeStamp;
    L72:
        return r17.copy(r110, r4, r5, r6, r7, r8, r10, r12, r13, r14, r15, r111, r20, r25, r310, r311, r312);
    L70:
        r312 = r37;
        r311 = r38;
        r310 = r27;
        goto L72
    L65:
        r38 = r36;
        goto L67
    L61:
        r27 = r35;
        goto L63
    L57:
        r16 = r34;
        goto L58
    L53:
        r11 = r33;
        goto L54
    L49:
        r9 = r32;
        goto L50
    L45:
        r15 = r31;
        goto L46
    L41:
        r14 = r30;
        goto L43
    L37:
        r13 = r29;
        goto L39
    L33:
        r12 = r28;
        goto L35
    L29:
        r10 = r26;
        goto L31
    L25:
        r8 = r24;
        goto L27
    L21:
        r7 = r23;
        goto L23
    L17:
        r6 = r22;
        goto L19
    L13:
        r5 = r21;
        goto L15
    L9:
        r4 = r19;
        goto L11
    L5:
        r3 = r18;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.filePath;
    }

    public final boolean component10() {
        return this.isNonYoutubeOnline;
    }

    @Nullable
    public final Long component11() {
        return this.lastPlayedDuration;
    }

    @NotNull
    public final String component12() {
        return this.newTag;
    }

    @NotNull
    public final String component13() {
        return this.resolution;
    }

    @Nullable
    public final Long component14() {
        return this.videoSize;
    }

    @Nullable
    public final Long component15() {
        return this.videoDuration;
    }

    @NotNull
    public final String component16() {
        return this.recentTag;
    }

    public final long component17() {
        return this.timeStamp;
    }

    public final long component2() {
        return this.rowId;
    }

    @Nullable
    public final String component3() {
        return this.folderPath;
    }

    @Nullable
    public final String component4() {
        return this.folderName;
    }

    @Nullable
    public final String component5() {
        return this.fileName;
    }

    public final long component6() {
        return this.createdTime;
    }

    public final long component7() {
        return this.playingTime;
    }

    public final boolean component8() {
        return this.isDirectory;
    }

    public final boolean component9() {
        return this.isYoutubeVideo;
    }

    @NotNull
    public final VideoHistoryDatabaseEntity copy(@NotNull String r24, long r25, @Nullable String r27, @Nullable String r28, @Nullable String r29, long r30, long r32, boolean r34, boolean r35, boolean r36, @Nullable Long r37, @NotNull String r38, @NotNull String r39, @Nullable Long r40, @Nullable Long r41, @NotNull String r42, long r43) {
        Intrinsics.h(r24, "filePath");
        Intrinsics.h(r38, "newTag");
        Intrinsics.h(r39, "resolution");
        Intrinsics.h(r42, "recentTag");
        return new VideoHistoryDatabaseEntity(r24, r25, r27, r28, r29, r30, r32, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof VideoHistoryDatabaseEntity) == true) goto L8;
        return false;
    L8:
        VideoHistoryDatabaseEntity r9 = (VideoHistoryDatabaseEntity) r8;
        if (Intrinsics.c(this.filePath, r9.filePath) == true) goto L12;
        return false;
    L12:
        if (this.rowId == r9.rowId) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.folderPath, r9.folderPath) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.folderName, r9.folderName) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.fileName, r9.fileName) == true) goto L24;
        return false;
    L24:
        if (this.createdTime == r9.createdTime) goto L27;
        return false;
    L27:
        if (this.playingTime == r9.playingTime) goto L30;
        return false;
    L30:
        if (this.isDirectory == r9.isDirectory) goto L33;
        return false;
    L33:
        if (this.isYoutubeVideo == r9.isYoutubeVideo) goto L36;
        return false;
    L36:
        if (this.isNonYoutubeOnline == r9.isNonYoutubeOnline) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.lastPlayedDuration, r9.lastPlayedDuration) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.newTag, r9.newTag) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.resolution, r9.resolution) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.videoSize, r9.videoSize) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.videoDuration, r9.videoDuration) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.recentTag, r9.recentTag) == true) goto L57;
        return false;
    L57:
        if (this.timeStamp == r9.timeStamp) goto L59;
        return false;
    L59:
        return true;
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    @Nullable
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    public final String getFolderName() {
        return this.folderName;
    }

    @Nullable
    public final String getFolderPath() {
        return this.folderPath;
    }

    @Nullable
    public final Long getLastPlayedDuration() {
        return this.lastPlayedDuration;
    }

    @NotNull
    public final String getNewTag() {
        return this.newTag;
    }

    public final long getPlayingTime() {
        return this.playingTime;
    }

    @NotNull
    public final String getRecentTag() {
        return this.recentTag;
    }

    @NotNull
    public final String getResolution() {
        return this.resolution;
    }

    public final long getRowId() {
        return this.rowId;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    @Nullable
    public final Long getVideoDuration() {
        return this.videoDuration;
    }

    @Nullable
    public final Long getVideoSize() {
        return this.videoSize;
    }

    public int hashCode() {
        int r3 = ((this.filePath.hashCode() * 31) + Long.hashCode(this.rowId)) * 31;
        String r4 = this.folderPath;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.folderName;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.fileName;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (((((((((((r10 + r12) * 31) + Long.hashCode(this.createdTime)) * 31) + Long.hashCode(this.playingTime)) * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Boolean.hashCode(this.isYoutubeVideo)) * 31) + Boolean.hashCode(this.isNonYoutubeOnline)) * 31;
        Long r14 = this.lastPlayedDuration;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (((((r13 + r15) * 31) + this.newTag.hashCode()) * 31) + this.resolution.hashCode()) * 31;
        Long r17 = this.videoSize;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        Long r20 = this.videoDuration;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return ((((r19 + r5) * 31) + this.recentTag.hashCode()) * 31) + Long.hashCode(this.timeStamp);
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isNonYoutubeOnline() {
        return this.isNonYoutubeOnline;
    }

    public final boolean isYoutubeVideo() {
        return this.isYoutubeVideo;
    }

    public final void setCreatedTime(long r3) {
        this.createdTime = r3;
    }

    public final void setDirectory(boolean r3) {
        this.isDirectory = r3;
    }

    public final void setFileName(@Nullable String r3) {
        this.fileName = r3;
    }

    public final void setFilePath(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.filePath = r3;
    }

    public final void setFolderName(@Nullable String r3) {
        this.folderName = r3;
    }

    public final void setFolderPath(@Nullable String r3) {
        this.folderPath = r3;
    }

    public final void setLastPlayedDuration(@Nullable Long r3) {
        this.lastPlayedDuration = r3;
    }

    public final void setNewTag(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.newTag = r3;
    }

    public final void setNonYoutubeOnline(boolean r3) {
        this.isNonYoutubeOnline = r3;
    }

    public final void setPlayingTime(long r3) {
        this.playingTime = r3;
    }

    public final void setRecentTag(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.recentTag = r3;
    }

    public final void setResolution(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.resolution = r3;
    }

    public final void setRowId(long r3) {
        this.rowId = r3;
    }

    public final void setVideoDuration(@Nullable Long r3) {
        this.videoDuration = r3;
    }

    public final void setVideoSize(@Nullable Long r3) {
        this.videoSize = r3;
    }

    public final void setYoutubeVideo(boolean r3) {
        this.isYoutubeVideo = r3;
    }

    @NotNull
    public String toString() {
        return "VideoHistoryDatabaseEntity(filePath=" + this.filePath + ", rowId=" + this.rowId + ", folderPath=" + this.folderPath + ", folderName=" + this.folderName + ", fileName=" + this.fileName + ", createdTime=" + this.createdTime + ", playingTime=" + this.playingTime + ", isDirectory=" + this.isDirectory + ", isYoutubeVideo=" + this.isYoutubeVideo + ", isNonYoutubeOnline=" + this.isNonYoutubeOnline + ", lastPlayedDuration=" + this.lastPlayedDuration + ", newTag=" + this.newTag + ", resolution=" + this.resolution + ", videoSize=" + this.videoSize + ", videoDuration=" + this.videoDuration + ", recentTag=" + this.recentTag + ", timeStamp=" + this.timeStamp + ")";
    }

    public /* synthetic */ VideoHistoryDatabaseEntity(String r20, long r21, String r23, String r24, String r25, long r26, long r28, boolean r30, boolean r31, boolean r32, Long r33, String r34, String r35, Long r36, Long r37, String r38, long r39, int r41, DefaultConstructorMarker r42) {
        long r3 = 0;
        if ((r41 & 2) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r41 & 4) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r41 & 8) == 0) goto L13;
        String r7 = null;
    L15:
        if ((r41 & 16) == 0) goto L17;
        String r8 = null;
    L19:
        if ((r41 & 32) == 0) goto L21;
        long r9 = 0;
    L23:
        if ((r41 & 64) != 0) goto L26;
        r3 = r28;
    L26:
        boolean r12 = false;
        if ((r41 & 128) == 0) goto L29;
        boolean r11 = false;
    L31:
        if ((r41 & 256) == 0) goto L33;
        boolean r13 = false;
    L35:
        if ((r41 & 512) != 0) goto L39;
        r12 = r32;
    L39:
        if ((r41 & 1024) == 0) goto L41;
        Long r14 = null;
    L42:
        String r16 = "";
        if ((r41 & 2048) == 0) goto L45;
        String r15 = "";
    L47:
        if ((r41 & 4096) == 0) goto L49;
        String r6 = "";
    L50:
        String r22 = r5;
        if ((r41 & 8192) == 0) goto L53;
        Long r10 = null;
    L54:
        Long r27 = r10;
        if ((r41 & 16384) == 0) goto L57;
        Long r17 = null;
    L59:
        if ((r41 & 32768) != 0) goto L63;
        r16 = r38;
    L63:
        if ((r41 & 65536) == 0) goto L66;
        long r43 = System.currentTimeMillis();
    L67:
        this(r20, r4, r22, r7, r8, r9, r3, r11, r13, r12, r14, r15, r6, r27, r17, r16, r43);
        return;
    L66:
        r43 = r39;
        goto L67
    L57:
        r17 = r37;
        goto L59
    L53:
        r10 = r36;
        goto L54
    L49:
        r6 = r35;
        goto L50
    L45:
        r15 = r34;
        goto L47
    L41:
        r14 = r33;
        goto L42
    L33:
        r13 = r31;
        goto L35
    L29:
        r11 = r30;
        goto L31
    L21:
        r9 = r26;
        goto L23
    L17:
        r8 = r25;
        goto L19
    L13:
        r7 = r24;
        goto L15
    L9:
        r5 = r23;
        goto L11
    L5:
        r4 = r21;
        goto L7
    }
}
