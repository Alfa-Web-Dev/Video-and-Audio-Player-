package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/themelibrary/customization/VideoLayoutStyle;", "", "columnCount", "", "<init>", "(Ljava/lang/String;II)V", "getColumnCount", "()I", "LIST", "GRID_2", "GRID_3", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum VideoLayoutStyle extends Enum<VideoLayoutStyle> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ VideoLayoutStyle[] $VALUES = null;
    public static final VideoLayoutStyle GRID_2 = null;
    public static final VideoLayoutStyle GRID_3 = null;
    public static final VideoLayoutStyle LIST = null;
    private final int columnCount;

    private static final /* synthetic */ VideoLayoutStyle[] $values() {
        return new VideoLayoutStyle[]{LIST, GRID_2, GRID_3};
    }

    static {
        LIST = new VideoLayoutStyle("LIST", 0, 1);
        GRID_2 = new VideoLayoutStyle("GRID_2", 1, 2);
        GRID_3 = new VideoLayoutStyle("GRID_3", 2, 3);
        VideoLayoutStyle[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private VideoLayoutStyle(String r3, int r4, int r5) {
        super(r3, r4);
        this.columnCount = r5;
    }

    @NotNull
    public static EnumEntries<VideoLayoutStyle> getEntries() {
        return $ENTRIES;
    }

    public static VideoLayoutStyle valueOf(String r3) {
        return (VideoLayoutStyle) Enum.valueOf(VideoLayoutStyle.class, r3);
    }

    public static VideoLayoutStyle[] values() {
        return (VideoLayoutStyle[]) $VALUES.clone();
    }

    public final int getColumnCount() {
        return this.columnCount;
    }
}
