package com.rocks.videostudio.data;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/rocks/videostudio/data/ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ItemType extends Enum<ItemType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ItemType f77214a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ItemType f77215b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ItemType[] f77216c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f77217d = null;

    static {
        f77214a = new ItemType("TEMPLATE", 0);
        f77215b = new ItemType("EFFECT", 1);
        ItemType[] r3 = d();
        f77216c = r3;
        f77217d = EnumEntriesKt.a(r3);
    }

    private ItemType(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ ItemType[] d() {
        return new ItemType[]{f77214a, f77215b};
    }

    public static ItemType valueOf(String r3) {
        return (ItemType) Enum.valueOf(ItemType.class, r3);
    }

    public static ItemType[] values() {
        return (ItemType[]) f77216c.clone();
    }
}
