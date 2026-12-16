package com.tiktok.appevents;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Base64;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class TTAppEvent implements Serializable {
    private static final AtomicLong counter = null;
    private static final long serialVersionUID = 2;
    private String eventId;
    private String eventName;
    private Boolean isEdp;
    private String propertiesJson;
    private String screenShot;
    private List<String> tiktokAppIds;
    private Date timeStamp;
    private final TTAppEventType type;
    private final Long uniqueId;
    private final TTUserInfo userInfo;

    public static final enum TTAppEventType extends Enum<TTAppEventType> {
        private static final /* synthetic */ TTAppEventType[] $VALUES = null;
        public static final TTAppEventType identify = null;
        public static final TTAppEventType track = null;

        static {
            TTAppEventType r3 = new TTAppEventType("track", 0);
            track = r3;
            TTAppEventType r4 = new TTAppEventType("identify", 1);
            identify = r4;
            $VALUES = new TTAppEventType[]{r3, r4};
        }

        private TTAppEventType(String r3, int r4) {
            super(r3, r4);
        }

        public static TTAppEventType valueOf(String r3) {
            return (TTAppEventType) Enum.valueOf(TTAppEventType.class, r3);
        }

        public static TTAppEventType[] values() {
            return (TTAppEventType[]) $VALUES.clone();
        }
    }

    static {
        counter = new AtomicLong(new Date().getTime());
    }

    TTAppEvent(TTAppEventType r8, String r9, String r10, String r11, String[] r12) {
        this(r8, r9, new Date(), r10, r11, r12);
    }

    public Boolean getEdp() {
        return this.isEdp;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getEventName() {
        return this.eventName;
    }

    public String getPropertiesJson() {
        return this.propertiesJson;
    }

    public String getScreenShot() {
        return this.screenShot;
    }

    public List<String> getTiktokAppIds() {
        return this.tiktokAppIds;
    }

    public Date getTimeStamp() {
        return this.timeStamp;
    }

    public String getType() {
        return this.type.name();
    }

    public Long getUniqueId() {
        return this.uniqueId;
    }

    public TTUserInfo getUserInfo() {
        return this.userInfo;
    }

    public void setEdp(Boolean r3) {
        this.isEdp = r3;
    }

    public void setEventId(String r3) {
        this.eventId = r3;
    }

    public void setEventName(String r3) {
        this.eventName = r3;
    }

    public void setPropertiesJson(String r3) {
        this.propertiesJson = r3;
    }

    public void setScreenShot() {
        View r3 = TTLifecycleListener.getActivityRef().get().getWindow().getDecorView();     // Catch: Throwable -> L4
        Bitmap r4 = Bitmap.createBitmap(r3.getWidth(), r3.getHeight(), Bitmap.Config.RGB_565);     // Catch: Throwable -> L4
        r3.draw(new Canvas(r4));     // Catch: Throwable -> L4
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L4
        r4.compress(Bitmap.CompressFormat.JPEG, 5, r5);     // Catch: Throwable -> L4
        this.screenShot = Base64.encodeToString(r5.toByteArray(), 2);     // Catch: Throwable -> L4
        return;
    }

    public void setTiktokAppIds(List<String> r3) {
        this.tiktokAppIds = r3;
    }

    public void setTimeStamp(Date r3) {
        this.timeStamp = r3;
    }

    public String toString() {
        return "TTAppEvent{eventName='" + this.eventName + "', timeStamp=" + this.timeStamp + ", propertiesJson='" + this.propertiesJson + "', eventId='" + this.eventId + "', uniqueId=" + this.uniqueId + ", tiktokAppIds=" + this.tiktokAppIds + '}';
    }

    TTAppEvent(TTAppEventType r3, String r4, Date r5, String r6, String r7, String[] r8) {
        this.tiktokAppIds = new ArrayList();
        this.type = r3;
        this.eventName = r4;
        this.timeStamp = r5;
        this.propertiesJson = r6;
        this.eventId = r7;
        this.uniqueId = Long.valueOf(counter.getAndIncrement());
        this.userInfo = TTUserInfo.sharedInstance.clone();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.length <= 0) goto L12;
        int r9 = 0;
    L8:
        if (r9 >= r8.length) goto L13;
        this.tiktokAppIds.add(r8[r9]);
        r9 = r9 + 1;
        goto L8
    L13:
        return;
    }
}
