package ads_mobile_sdk;

import android.content.Context;
import android.media.AudioManager;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k84 f8429f;

    public /* synthetic */ k80() {
        this(false, false, false, 0, null, null);
    }

    public final JsonObject a(Context r9, String r10, String r11, fn r12) {
        Intrinsics.h(r9, "context");
        Intrinsics.h(r10, "afmaVersion");
        Intrinsics.h(r11, "adId");
        Intrinsics.h(r12, "appSettings");
        JsonArray r3 = new JsonArray();
        PowerManager r4 = (PowerManager) r9.getSystemService(PowerManager.class);
        k84 r5 = this.f8429f;
        if (r5 != null) goto L5;
        JsonObject r13 = new JsonObject();
    L19:
        r3.add(r13);
        JsonObject r14 = new JsonObject();
        r14.add("units", r3);
        return r14;
    L5:
        JsonObject r6 = new JsonObject();
        r6.addProperty("afmaVersion", r10);
        r6.add("activeViewJSON", new JsonObject());
        r6.addProperty(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(this.f8427d));
        r6.addProperty("isNative", Boolean.TRUE);
        r6.addProperty("adFormat", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        r6.addProperty("isMraid", Boolean.FALSE);
        r6.addProperty("hashCode", r11);
        r6.addProperty("isStopped", Boolean.valueOf(this.f8426c));
        r6.addProperty("isPaused", Boolean.valueOf(this.f8425b));
        r6.addProperty("isScreenOn", Boolean.valueOf(r4.isInteractive()));
        r6.addProperty("appMuted", Boolean.valueOf(r12.f4870d));
        r6.addProperty("appVolume", Float.valueOf(r12.f4869c));
        Intrinsics.h(r9, "context");
        AudioManager r15 = (AudioManager) r9.getSystemService(AudioManager.class);
        if (r15 == null) goto L10;
        int r16 = r15.getStreamMaxVolume(3);
        int r17 = r15.getStreamVolume(3);
        if (r16 == 0) goto L10;
        float r18 = r17 / r16;
    L12:
        r6.addProperty("deviceVolume", Float.valueOf(r18));
        DisplayMetrics r19 = r9.getResources().getDisplayMetrics();
        r6.addProperty("windowVisibility", Integer.valueOf(r5.f8441c));
        r6.addProperty("isAttachedToWindow", Boolean.valueOf(r5.f8443e));
        JsonObject r110 = new JsonObject();
        r110.addProperty(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(r5.f8444f.top));
        r110.addProperty("bottom", Integer.valueOf(r5.f8444f.bottom));
        r110.addProperty("left", Integer.valueOf(r5.f8444f.left));
        r110.addProperty("right", Integer.valueOf(r5.f8444f.right));
        Unit r111 = Unit.f86163a;
        r6.add("viewBox", r110);
        JsonObject r112 = new JsonObject();
        r112.addProperty(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(r5.f8442d.top));
        r112.addProperty("bottom", Integer.valueOf(r5.f8442d.bottom));
        r112.addProperty("left", Integer.valueOf(r5.f8442d.left));
        r112.addProperty("right", Integer.valueOf(r5.f8442d.right));
        r6.add("adBox", r112);
        JsonObject r113 = new JsonObject();
        r113.addProperty(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(r5.f8445g.top));
        r113.addProperty("bottom", Integer.valueOf(r5.f8445g.bottom));
        r113.addProperty("left", Integer.valueOf(r5.f8445g.left));
        r113.addProperty("right", Integer.valueOf(r5.f8445g.right));
        r6.add("globalVisibleBox", r113);
        r6.addProperty("globalVisibleBoxVisible", Boolean.valueOf(r5.f8446h));
        JsonObject r114 = new JsonObject();
        r114.addProperty(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(r5.f8447i.top));
        r114.addProperty("bottom", Integer.valueOf(r5.f8447i.bottom));
        r114.addProperty("left", Integer.valueOf(r5.f8447i.left));
        r114.addProperty("right", Integer.valueOf(r5.f8447i.right));
        r6.add("localVisibleBox", r114);
        r6.addProperty("localVisibleBoxVisible", Boolean.valueOf(r5.f8448j));
        JsonObject r115 = new JsonObject();
        r115.addProperty(ViewHierarchyConstants.DIMENSION_TOP_KEY, Integer.valueOf(r5.f8449k.top));
        r115.addProperty("bottom", Integer.valueOf(r5.f8449k.bottom));
        r115.addProperty("left", Integer.valueOf(r5.f8449k.left));
        r115.addProperty("right", Integer.valueOf(r5.f8449k.right));
        r6.add("hitBox", r115);
        r6.addProperty("screenDensity", Float.valueOf(r19.density));
        r6.addProperty("isVisible", Boolean.valueOf(this.f8424a));
        String r20 = this.f8428e;
        if (r20 != null) goto L15;
    L18:
        r13 = r6;
        goto L19
    L15:
        if (r20.length() == 0) goto L18;
        r6.addProperty("doneReasonCode", "u");
    L10:
        r18 = 0.0f;
        goto L12
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof k80) == true) goto L8;
        return false;
    L8:
        k80 r9 = (k80) r8;
        if (this.f8424a == r9.f8424a) goto L12;
        return false;
    L12:
        if (this.f8425b == r9.f8425b) goto L15;
        return false;
    L15:
        if (this.f8426c == r9.f8426c) goto L18;
        return false;
    L18:
        if (this.f8427d == r9.f8427d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f8428e, r9.f8428e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f8429f, r9.f8429f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final int hashCode() {
        boolean r3 = this.f8424a;
        ?? r4 = 1;
        ?? r5 = r3;
        if (r3 == false) goto L5;
        r5 = 1;
    L5:
        int r6 = r5 * 31;
        boolean r7 = this.f8425b;
        ?? r8 = r7;
        if (r7 == false) goto L8;
        r8 = 1;
    L8:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.f8426c;
        if (r10 == true) goto L12;
        r4 = r10;
    L12:
        int r11 = (Long.hashCode(this.f8427d) + ((r9 + r4) * 31)) * 31;
        String r12 = this.f8428e;
        int r13 = 0;
        if (r12 != null) goto L15;
        int r14 = 0;
    L16:
        int r15 = (r11 + r14) * 31;
        k84 r16 = this.f8429f;
        if (r16 == null) goto L21;
        r13 = r16.hashCode();
    L21:
        return r15 + r13;
    L15:
        r14 = r12.hashCode();
        goto L16
    }

    public final String toString() {
        return "CreativeWebViewViewabilityState(isVisible=" + this.f8424a + ", isPaused=" + this.f8425b + ", isStopped=" + this.f8426c + ", timestamp=" + this.f8427d + ", doneReason=" + this.f8428e + ", viewabilityEvent=" + this.f8429f + ")";
    }

    public k80(boolean r3, boolean r4, boolean r5, long r6, String r7, k84 r8) {
        this.f8424a = r3;
        this.f8425b = r4;
        this.f8426c = r5;
        this.f8427d = r6;
        this.f8428e = r7;
        this.f8429f = r8;
    }
}
