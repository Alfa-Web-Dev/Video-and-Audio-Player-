package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class zk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yc1 f20037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ApplicationInfo f20038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f20039d;

    public zk(Context r3, yc1 r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "initializationConfigWrapper");
        this.f20036a = r3;
        this.f20037b = r4;
        this.f20038c = r3.getApplicationInfo();
        this.f20039d = new AtomicReference();
    }

    public final z21 a() {
        JsonObject r3 = new JsonObject();
        Drawable r4 = null;
        r3.addProperty("name", this.f20036a.getPackageManager().getApplicationLabel(this.f20036a.getPackageManager().getApplicationInfo(this.f20038c.packageName, 0)).toString());     // Catch: PackageManager.NameNotFoundException -> L27
        r3.addProperty("packageName", this.f20038c.packageName);
        InitializationConfig r5 = this.f20037b.a();
        String r6 = "";
        if (r5 == null) goto L8;
        String r7 = r5.c();
        if (r7 == null) goto L8;
    L9:
        r3.addProperty("adMobAppId", r7);
        CharSequence r8 = (CharSequence) this.f20039d.get();
        if (r8 != null) goto L12;
    L13:
        AtomicReference r9 = this.f20039d;
        ApplicationInfo r10 = this.f20036a.getPackageManager().getApplicationInfo(this.f20036a.getApplicationInfo().packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L30
        Intrinsics.g(r10, "getApplicationInfo(...)");     // Catch: PackageManager.NameNotFoundException -> L30
        r4 = this.f20036a.getPackageManager().getApplicationIcon(r10);     // Catch: PackageManager.NameNotFoundException -> L30
    L15:
        if (r4 == null) goto L18;
        r4.setBounds(0, 0, 256, 256);
        Bitmap r11 = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
        Intrinsics.g(r11, "createBitmap(...)");
        r4.draw(new Canvas(r11));
        ByteArrayOutputStream r12 = new ByteArrayOutputStream();
        r11.compress(Bitmap.CompressFormat.PNG, 100, r12);
        r6 = Base64.encodeToString(r12.toByteArray(), 2);
    L18:
        r9.set(r6);
    L19:
        CharSequence r13 = (CharSequence) this.f20039d.get();
        if (r13 == null) goto L26;
        if (StringsKt.w0(r13) == true) goto L26;
        r3.addProperty("icon", (String) this.f20039d.get());
        r3.addProperty("iconWidthPx", 256);
        r3.addProperty("iconHeightPx", 256);
    L26:
        return new u21(r3);
    L12:
        if (StringsKt.w0(r8) == false) goto L19;
    L8:
        r7 = "";
    L27:
        e = move-exception;
        return new n21(e, null, null, 6);
    }
}
