package com.facebook.ads;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSize implements Serializable {

    @Deprecated
    public static final AdSize BANNER_320_50 = null;
    public static final AdSize BANNER_HEIGHT_50 = null;
    public static final AdSize BANNER_HEIGHT_90 = null;
    public static final AdSize INTERSTITIAL = null;
    public static final AdSize RECTANGLE_HEIGHT_250 = null;
    private final int UNDEFINED;

    @Nullable
    private AdSizeApi mAdSizeApi;
    private final int mInitHeight;
    private final int mInitSizeType;
    private final int mInitWidth;

    static {
        BANNER_320_50 = new AdSize(4);
        INTERSTITIAL = new AdSize(100);
        BANNER_HEIGHT_50 = new AdSize(5);
        BANNER_HEIGHT_90 = new AdSize(6);
        RECTANGLE_HEIGHT_250 = new AdSize(7);
    }

    public AdSize(int r3, int r4) {
        this.UNDEFINED = -1;
        this.mInitSizeType = -1;
        this.mInitWidth = r3;
        this.mInitHeight = r4;
    }

    public static AdSize fromWidthAndHeight(int r3, int r4) {
        AdSize r5 = INTERSTITIAL;
        if (r5.getHeight() == r4) goto L5;
    L7:
        AdSize r6 = BANNER_320_50;
        if (r6.getHeight() == r4) goto L10;
    L12:
        AdSize r7 = BANNER_HEIGHT_50;
        if (r7.getHeight() == r4) goto L15;
    L17:
        AdSize r8 = BANNER_HEIGHT_90;
        if (r8.getHeight() == r4) goto L20;
    L22:
        AdSize r9 = RECTANGLE_HEIGHT_250;
        if (r9.getHeight() != r4) goto L28;
        if (r9.getWidth() != r3) goto L28;
        return r9;
    L28:
        throw new IllegalArgumentException("Can't create AdSize using this width = " + r3 + " && height = " + r4);
    L20:
        if (r8.getWidth() != r3) goto L22;
        return r8;
    L15:
        if (r7.getWidth() != r3) goto L17;
        return r7;
    L10:
        if (r6.getWidth() != r3) goto L12;
        return r6;
    L5:
        if (r5.getWidth() != r3) goto L7;
        return r5;
    }

    private AdSizeApi getAdSizeApi(int r3) {
        if (this.mAdSizeApi != null) goto L6;
        this.mAdSizeApi = DynamicLoaderFactory.makeLoaderUnsafe().createAdSizeApi(r3);
    L6:
        return this.mAdSizeApi;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L16:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L16;
        AdSize r6 = (AdSize) r5;
        if (getWidth() == r6.getWidth()) goto L14;
        return false;
    L14:
        if (getHeight() != r6.getHeight()) goto L16;
        return true;
    }

    public int getHeight() {
        int r3 = this.mInitSizeType;
        if (r3 == (-1)) goto L7;
        return getAdSizeApi(r3).getHeight();
    L7:
        return this.mInitHeight;
    }

    public int getWidth() {
        int r3 = this.mInitSizeType;
        if (r3 == (-1)) goto L7;
        return getAdSizeApi(r3).getWidth();
    L7:
        return this.mInitWidth;
    }

    public int hashCode() {
        return (getWidth() * 31) + getHeight();
    }

    private AdSize(int r3) {
        this.UNDEFINED = -1;
        this.mInitSizeType = r3;
        this.mInitWidth = -1;
        this.mInitHeight = -1;
    }
}
