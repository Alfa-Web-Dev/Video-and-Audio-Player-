package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/rocks/themelibrary/customization/VideoOrderBy;", "", "<init>", "(Ljava/lang/String;I)V", ContentDescription.KEY_TITLE, "DATE", "LENGTH", "SIZE", "RESOLUTION", "TYPE", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum VideoOrderBy extends Enum<VideoOrderBy> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ VideoOrderBy[] $VALUES = null;
    public static final VideoOrderBy DATE = null;
    public static final VideoOrderBy LENGTH = null;
    public static final VideoOrderBy RESOLUTION = null;
    public static final VideoOrderBy SIZE = null;
    public static final VideoOrderBy TITLE = null;
    public static final VideoOrderBy TYPE = null;

    private static final /* synthetic */ VideoOrderBy[] $values() {
        return new VideoOrderBy[]{TITLE, DATE, LENGTH, SIZE, RESOLUTION, TYPE};
    }

    static {
        TITLE = new VideoOrderBy(ContentDescription.KEY_TITLE, 0);
        DATE = new VideoOrderBy("DATE", 1);
        LENGTH = new VideoOrderBy("LENGTH", 2);
        SIZE = new VideoOrderBy("SIZE", 3);
        RESOLUTION = new VideoOrderBy("RESOLUTION", 4);
        TYPE = new VideoOrderBy("TYPE", 5);
        VideoOrderBy[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private VideoOrderBy(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<VideoOrderBy> getEntries() {
        return $ENTRIES;
    }

    public static VideoOrderBy valueOf(String r3) {
        return (VideoOrderBy) Enum.valueOf(VideoOrderBy.class, r3);
    }

    public static VideoOrderBy[] values() {
        return (VideoOrderBy[]) $VALUES.clone();
    }
}
