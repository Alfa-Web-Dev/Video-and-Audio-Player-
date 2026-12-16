package com.rocks.smartplaylist.data;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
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

/* JADX INFO: loaded from: classes6.dex */
@Entity(indices = {@Index(unique = true, value = {"name"})}, tableName = SmartPlaylistKeys.TABLE_PLAYLIST)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0001;Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003Js\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\fHÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R \u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018¨\u0006<"}, d2 = {"Lcom/rocks/smartplaylist/data/SmartPlaylistEntity;", "", "id", "", "name", "", "coverPath", "description", "createdAt", "updatedAt", "lastPlayedAt", "playCount", "", "origin", "legacyName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJILjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "setId", "(J)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getCoverPath", "setCoverPath", "getDescription", "setDescription", "getCreatedAt", "setCreatedAt", "getUpdatedAt", "setUpdatedAt", "getLastPlayedAt", "setLastPlayedAt", "getPlayCount", "()I", "setPlayCount", "(I)V", "getOrigin", "setOrigin", "getLegacyName", "setLegacyName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartPlaylistEntity {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String FIXED_TYPE_MIXED = "MIXED";

    @NotNull
    public static final String FIXED_TYPE_MUSIC = "MUSIC";

    @NotNull
    public static final String FIXED_TYPE_VIDEO = "VIDEO";

    @NotNull
    public static final String ORIGIN_LEGACY_AUDIO = "LEGACY_AUDIO";

    @NotNull
    public static final String ORIGIN_LEGACY_VIDEO = "LEGACY_VIDEO";

    @NotNull
    public static final String ORIGIN_NATIVE = "NATIVE";

    @ColumnInfo(name = "coverPath")
    @Nullable
    private String coverPath;

    @ColumnInfo(name = "createdAt")
    private long createdAt;

    @ColumnInfo(name = "description")
    @Nullable
    private String description;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "lastPlayedAt")
    private long lastPlayedAt;

    @ColumnInfo(name = "legacyName")
    @Nullable
    private String legacyName;

    @ColumnInfo(name = "name")
    @NotNull
    private String name;

    @ColumnInfo(name = "origin")
    @NotNull
    private String origin;

    @ColumnInfo(name = "playCount")
    private int playCount;

    @ColumnInfo(name = "updatedAt")
    private long updatedAt;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/rocks/smartplaylist/data/SmartPlaylistEntity$Companion;", "", "<init>", "()V", "ORIGIN_NATIVE", "", "ORIGIN_LEGACY_VIDEO", "ORIGIN_LEGACY_AUDIO", "FIXED_TYPE_MIXED", "FIXED_TYPE_VIDEO", "FIXED_TYPE_MUSIC", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public SmartPlaylistEntity() {
        long r3 = 0;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        long r7 = 0;
        long r8 = 0;
        long r10 = 0;
        int r12 = 0;
        String r13 = null;
        String r14 = null;
        this(r3, r4, r5, r6, r7, r8, r10, r12, r13, r14, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ SmartPlaylistEntity copy$default(SmartPlaylistEntity r14, long r15, String r17, String r18, String r19, long r20, long r22, long r24, int r26, String r27, String r28, int r29, Object r30) {
        if ((r29 & 1) == 0) goto L5;
        long r3 = r14.id;
    L7:
        if ((r29 & 2) == 0) goto L9;
        String r4 = r14.name;
    L11:
        if ((r29 & 4) == 0) goto L13;
        String r5 = r14.coverPath;
    L15:
        if ((r29 & 8) == 0) goto L17;
        String r6 = r14.description;
    L19:
        if ((r29 & 16) == 0) goto L21;
        long r7 = r14.createdAt;
    L23:
        if ((r29 & 32) == 0) goto L25;
        long r8 = r14.updatedAt;
    L27:
        if ((r29 & 64) == 0) goto L29;
        long r10 = r14.lastPlayedAt;
    L31:
        if ((r29 & 128) == 0) goto L33;
        int r12 = r14.playCount;
    L35:
        if ((r29 & 256) == 0) goto L37;
        String r13 = r14.origin;
    L39:
        if ((r29 & 512) == 0) goto L42;
        String r210 = r14.legacyName;
    L44:
        return r14.copy(r3, r4, r5, r6, r7, r8, r10, r12, r13, r210);
    L42:
        r210 = r28;
        goto L44
    L37:
        r13 = r27;
        goto L39
    L33:
        r12 = r26;
        goto L35
    L29:
        r10 = r24;
        goto L31
    L25:
        r8 = r22;
        goto L27
    L21:
        r7 = r20;
        goto L23
    L17:
        r6 = r19;
        goto L19
    L13:
        r5 = r18;
        goto L15
    L9:
        r4 = r17;
        goto L11
    L5:
        r3 = r15;
        goto L7
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final String component10() {
        return this.legacyName;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final String component3() {
        return this.coverPath;
    }

    @Nullable
    public final String component4() {
        return this.description;
    }

    public final long component5() {
        return this.createdAt;
    }

    public final long component6() {
        return this.updatedAt;
    }

    public final long component7() {
        return this.lastPlayedAt;
    }

    public final int component8() {
        return this.playCount;
    }

    @NotNull
    public final String component9() {
        return this.origin;
    }

    @NotNull
    public final SmartPlaylistEntity copy(long r17, @NotNull String r19, @Nullable String r20, @Nullable String r21, long r22, long r24, long r26, int r28, @NotNull String r29, @Nullable String r30) {
        Intrinsics.h(r19, "name");
        Intrinsics.h(r29, "origin");
        return new SmartPlaylistEntity(r17, r19, r20, r21, r22, r24, r26, r28, r29, r30);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SmartPlaylistEntity) == true) goto L8;
        return false;
    L8:
        SmartPlaylistEntity r9 = (SmartPlaylistEntity) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r9.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.coverPath, r9.coverPath) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.description, r9.description) == true) goto L21;
        return false;
    L21:
        if (this.createdAt == r9.createdAt) goto L24;
        return false;
    L24:
        if (this.updatedAt == r9.updatedAt) goto L27;
        return false;
    L27:
        if (this.lastPlayedAt == r9.lastPlayedAt) goto L30;
        return false;
    L30:
        if (this.playCount == r9.playCount) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.origin, r9.origin) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.legacyName, r9.legacyName) == true) goto L38;
        return false;
    L38:
        return true;
    }

    @Nullable
    public final String getCoverPath() {
        return this.coverPath;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final long getId() {
        return this.id;
    }

    public final long getLastPlayedAt() {
        return this.lastPlayedAt;
    }

    @Nullable
    public final String getLegacyName() {
        return this.legacyName;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public final int getPlayCount() {
        return this.playCount;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int r3 = ((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String r4 = this.coverPath;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.description;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (((((((((((r7 + r9) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + Long.hashCode(this.lastPlayedAt)) * 31) + Integer.hashCode(this.playCount)) * 31) + this.origin.hashCode()) * 31;
        String r11 = this.legacyName;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return r10 + r5;
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final void setCoverPath(@Nullable String r3) {
        this.coverPath = r3;
    }

    public final void setCreatedAt(long r3) {
        this.createdAt = r3;
    }

    public final void setDescription(@Nullable String r3) {
        this.description = r3;
    }

    public final void setId(long r3) {
        this.id = r3;
    }

    public final void setLastPlayedAt(long r3) {
        this.lastPlayedAt = r3;
    }

    public final void setLegacyName(@Nullable String r3) {
        this.legacyName = r3;
    }

    public final void setName(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.name = r3;
    }

    public final void setOrigin(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.origin = r3;
    }

    public final void setPlayCount(int r3) {
        this.playCount = r3;
    }

    public final void setUpdatedAt(long r3) {
        this.updatedAt = r3;
    }

    @NotNull
    public String toString() {
        return "SmartPlaylistEntity(id=" + this.id + ", name=" + this.name + ", coverPath=" + this.coverPath + ", description=" + this.description + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", lastPlayedAt=" + this.lastPlayedAt + ", playCount=" + this.playCount + ", origin=" + this.origin + ", legacyName=" + this.legacyName + ")";
    }

    public SmartPlaylistEntity(long r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, long r7, long r9, long r11, int r13, @NotNull String r14, @Nullable String r15) {
        Intrinsics.h(r4, "name");
        Intrinsics.h(r14, "origin");
        this.id = r3;
        this.name = r4;
        this.coverPath = r5;
        this.description = r6;
        this.createdAt = r7;
        this.updatedAt = r9;
        this.lastPlayedAt = r11;
        this.playCount = r13;
        this.origin = r14;
        this.legacyName = r15;
    }

    public /* synthetic */ SmartPlaylistEntity(long r16, String r18, String r19, String r20, long r21, long r23, long r25, int r27, String r28, String r29, int r30, DefaultConstructorMarker r31) {
        long r3 = 0;
        if ((r30 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r30 & 2) == 0) goto L9;
        String r5 = "";
    L11:
        if ((r30 & 4) == 0) goto L13;
        String r6 = null;
    L15:
        if ((r30 & 8) == 0) goto L17;
        String r8 = null;
    L19:
        if ((r30 & 16) == 0) goto L21;
        long r9 = 0;
    L23:
        if ((r30 & 32) == 0) goto L25;
        long r11 = 0;
    L27:
        if ((r30 & 64) != 0) goto L31;
        r3 = r25;
    L31:
        if ((r30 & 128) == 0) goto L33;
        int r13 = 0;
    L35:
        if ((r30 & 256) == 0) goto L37;
        String r14 = ORIGIN_NATIVE;
    L39:
        if ((r30 & 512) == 0) goto L42;
        String r32 = null;
    L43:
        this(r4, r5, r6, r8, r9, r11, r3, r13, r14, r32);
        return;
    L42:
        r32 = r29;
        goto L43
    L37:
        r14 = r28;
        goto L39
    L33:
        r13 = r27;
        goto L35
    L25:
        r11 = r23;
        goto L27
    L21:
        r9 = r21;
        goto L23
    L17:
        r8 = r20;
        goto L19
    L13:
        r6 = r19;
        goto L15
    L9:
        r5 = r18;
        goto L11
    L5:
        r4 = r16;
        goto L7
    }
}
