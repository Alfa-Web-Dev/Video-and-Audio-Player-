package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum CacheFlag extends Enum<CacheFlag> {
    private static final /* synthetic */ CacheFlag[] $VALUES = null;
    public static final EnumSet<CacheFlag> ALL = null;
    public static final CacheFlag ICON = null;
    public static final CacheFlag IMAGE = null;
    public static final CacheFlag NONE = null;
    public static final CacheFlag VIDEO = null;

    private static /* synthetic */ CacheFlag[] $values() {
        return new CacheFlag[]{NONE, ICON, IMAGE, VIDEO};
    }

    static {
        NONE = new CacheFlag(ListAdTypeShortCode.NONE, 0);
        ICON = new CacheFlag("ICON", 1);
        IMAGE = new CacheFlag("IMAGE", 2);
        VIDEO = new CacheFlag(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 3);
        $VALUES = $values();
        ALL = EnumSet.allOf(CacheFlag.class);
    }

    private CacheFlag(String r3, int r4) {
        super(r3, r4);
    }

    public static CacheFlag valueOf(String r3) {
        return (CacheFlag) Enum.valueOf(CacheFlag.class, r3);
    }

    public static CacheFlag[] values() {
        return (CacheFlag[]) $VALUES.clone();
    }
}
