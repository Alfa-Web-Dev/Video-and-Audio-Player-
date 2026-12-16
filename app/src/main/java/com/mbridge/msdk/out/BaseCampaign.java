package com.mbridge.msdk.out;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
abstract class BaseCampaign implements Serializable, NoProGuard, c {
    public static final int TYPE_BIG = 3;
    public static final int TYPE_ICON = 2;
    public static final int TYPE_MB = 1;
    private static final long serialVersionUID = 1;
    public String adCall;
    private int adchoiceSizeHeight;
    private int adchoiceSizeWidth;
    private String appDesc;
    private String appName;
    private Drawable bigDrawable;
    private long creativeId;
    private Drawable iconDrawable;
    private String iconUrl;
    private String id;
    private String imageUrl;
    private OnImageLoadListener mOnImageLoadListener;
    private Object nativead;
    private int numberRating;
    private String packageName;
    private double rating;
    private String size;
    private String subType;
    private long timestamp;
    private int type;
    private int videoLength;

    BaseCampaign() {
        this.adchoiceSizeHeight = 0;
        this.adchoiceSizeWidth = 0;
        this.appDesc = "";
        this.appName = "";
        this.iconUrl = "";
        this.id = "";
        this.imageUrl = "";
        this.numberRating = 33333;
        this.packageName = "";
        this.size = "";
        this.timestamp = 0;
        this.type = 1;
        this.videoLength = 0;
        this.creativeId = 0;
    }

    private Drawable BitmapToDrawable(Bitmap r3) {
        return new BitmapDrawable(r3);
    }

    public String getAdCall() {
        return this.adCall;
    }

    public int getAdchoiceSizeHeight() {
        return this.adchoiceSizeHeight;
    }

    public int getAdchoiceSizeWidth() {
        return this.adchoiceSizeWidth;
    }

    public String getAppDesc() {
        return this.appDesc;
    }

    public String getAppName() {
        return this.appName;
    }

    public Drawable getBigDrawable() {
        return this.bigDrawable;
    }

    public long getCreativeId() {
        return this.creativeId;
    }

    public Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Object getNativead() {
        return this.nativead;
    }

    public int getNumberRating() {
        return this.numberRating;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public double getRating() {
        return this.rating;
    }

    public String getSize() {
        return this.size;
    }

    public String getSubType() {
        return this.subType;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getType() {
        return this.type;
    }

    public int getVideoLength() {
        return this.videoLength;
    }

    public void loadIconUrlAsyncWithBlock(OnImageLoadListener r3) {
        this.mOnImageLoadListener = r3;
        if (TextUtils.isEmpty(getIconUrl()) == true) goto L6;
        b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(getIconUrl(), this);
        return;
    }

    public void loadImageUrlAsyncWithBlock(OnImageLoadListener r3) {
        this.mOnImageLoadListener = r3;
        if (TextUtils.isEmpty(getImageUrl()) == true) goto L6;
        b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(getImageUrl(), this);
        return;
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onFailedLoad(String r3, String r4) {
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onSuccessLoad(Bitmap r4, String r5) {
        if (TextUtils.isEmpty(getImageUrl()) == true) goto L11;
        if (getImageUrl().equals(r5) == false) goto L11;
        if (r4 == null) goto L11;
        setBigDrawable(BitmapToDrawable(r4));
        OnImageLoadListener r3 = this.mOnImageLoadListener;
        if (r3 == null) goto L11;
        r3.loadSuccess(BitmapToDrawable(r4), 3);
    L11:
        if (TextUtils.isEmpty(getIconUrl()) == false) goto L13;
        return;
    L13:
        if (getIconUrl() != null) goto L15;
        return;
    L15:
        if (getIconUrl().equals(r5) == false) goto L23;
        if (r4 == null) goto L24;
        setIconDrawable(BitmapToDrawable(r4));
        OnImageLoadListener r6 = this.mOnImageLoadListener;
        if (r6 == null) goto L25;
        r6.loadSuccess(BitmapToDrawable(r4), 2);
        return;
    L25:
        return;
    L24:
        return;
    }

    public void setAdCall(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.adCall = r3;
    }

    public void setAdchoiceSizeHeight(int r3) {
        this.adchoiceSizeHeight = r3;
    }

    public void setAdchoiceSizeWidth(int r3) {
        this.adchoiceSizeWidth = r3;
    }

    public void setAppDesc(String r3) {
        this.appDesc = r3;
    }

    public void setAppName(String r3) {
        this.appName = r3;
    }

    public void setBigDrawable(Drawable r3) {
        this.bigDrawable = r3;
    }

    public void setCreativeId(long r3) {
        this.creativeId = r3;
    }

    public void setIconDrawable(Drawable r3) {
        this.iconDrawable = r3;
    }

    public void setIconUrl(String r3) {
        this.iconUrl = r3;
    }

    public void setId(String r3) {
        this.id = r3;
    }

    public void setImageUrl(String r3) {
        this.imageUrl = r3;
    }

    public void setNativead(Object r3) {
        this.nativead = r3;
    }

    public void setNumberRating(int r3) {
        if (r3 <= 0) goto L5;
        this.numberRating = r3;
        return;
    }

    public void setOnImageLoadListener(OnImageLoadListener r3) {
        this.mOnImageLoadListener = r3;
    }

    public void setPackageName(String r3) {
        this.packageName = r3;
    }

    public void setRating(double r3) {
        this.rating = r3;
    }

    public void setSize(String r3) {
        this.size = r3;
    }

    public void setSubType(String r3) {
        this.subType = r3;
    }

    public void setTimestamp(long r3) {
        this.timestamp = r3;
    }

    public void setType(int r3) {
        this.type = r3;
    }

    public void setVideoLength(int r3) {
        this.videoLength = r3;
    }
}
