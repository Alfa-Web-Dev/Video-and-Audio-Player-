package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/rocks/themelibrary/customization/VideoDetail;", "", "<init>", "(Ljava/lang/String;I)V", "DURATION", "RESOLUTION", "FILE_TYPE", "FILE_SIZE", "DATE", "FOLDER_NAME", "FULL_PATH", "FAVORITE", "RECENTLY_PLAYED", "WATCH_PROGRESS", "FRAME_RATE", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum VideoDetail extends Enum<VideoDetail> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ VideoDetail[] $VALUES = null;
    public static final VideoDetail DATE = null;
    public static final VideoDetail DURATION = null;
    public static final VideoDetail FAVORITE = null;
    public static final VideoDetail FILE_SIZE = null;
    public static final VideoDetail FILE_TYPE = null;
    public static final VideoDetail FOLDER_NAME = null;
    public static final VideoDetail FRAME_RATE = null;
    public static final VideoDetail FULL_PATH = null;
    public static final VideoDetail RECENTLY_PLAYED = null;
    public static final VideoDetail RESOLUTION = null;
    public static final VideoDetail WATCH_PROGRESS = null;

    private static final /* synthetic */ VideoDetail[] $values() {
        return new VideoDetail[]{DURATION, RESOLUTION, FILE_TYPE, FILE_SIZE, DATE, FOLDER_NAME, FULL_PATH, FAVORITE, RECENTLY_PLAYED, WATCH_PROGRESS, FRAME_RATE};
    }

    static {
        DURATION = new VideoDetail("DURATION", 0);
        RESOLUTION = new VideoDetail("RESOLUTION", 1);
        FILE_TYPE = new VideoDetail("FILE_TYPE", 2);
        FILE_SIZE = new VideoDetail("FILE_SIZE", 3);
        DATE = new VideoDetail("DATE", 4);
        FOLDER_NAME = new VideoDetail("FOLDER_NAME", 5);
        FULL_PATH = new VideoDetail("FULL_PATH", 6);
        FAVORITE = new VideoDetail("FAVORITE", 7);
        RECENTLY_PLAYED = new VideoDetail("RECENTLY_PLAYED", 8);
        WATCH_PROGRESS = new VideoDetail("WATCH_PROGRESS", 9);
        FRAME_RATE = new VideoDetail("FRAME_RATE", 10);
        VideoDetail[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private VideoDetail(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<VideoDetail> getEntries() {
        return $ENTRIES;
    }

    public static VideoDetail valueOf(String r3) {
        return (VideoDetail) Enum.valueOf(VideoDetail.class, r3);
    }

    public static VideoDetail[] values() {
        return (VideoDetail[]) $VALUES.clone();
    }
}
