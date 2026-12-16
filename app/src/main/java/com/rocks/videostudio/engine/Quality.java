package com.rocks.videostudio.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/videostudio/engine/Quality;", "", "width", "", "height", "<init>", "(Ljava/lang/String;III)V", "getWidth", "()I", "getHeight", "PREVIEW", "SD", "HD", "FHD", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Quality extends Enum<Quality> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ Quality[] $VALUES = null;
    public static final Quality FHD = null;
    public static final Quality HD = null;
    public static final Quality PREVIEW = null;
    public static final Quality SD = null;
    private final int height;
    private final int width;

    private static final /* synthetic */ Quality[] $values() {
        return new Quality[]{PREVIEW, SD, HD, FHD};
    }

    static {
        PREVIEW = new Quality("PREVIEW", 0, 540, 960);
        SD = new Quality("SD", 1, 480, 854);
        HD = new Quality("HD", 2, 720, 1280);
        FHD = new Quality("FHD", 3, 1080, 1920);
        Quality[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private Quality(String r3, int r4, int r5, int r6) {
        super(r3, r4);
        this.width = r5;
        this.height = r6;
    }

    @NotNull
    public static EnumEntries<Quality> getEntries() {
        return $ENTRIES;
    }

    public static Quality valueOf(String r3) {
        return (Quality) Enum.valueOf(Quality.class, r3);
    }

    public static Quality[] values() {
        return (Quality[]) $VALUES.clone();
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
