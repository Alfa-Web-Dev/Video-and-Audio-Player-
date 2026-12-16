package com.google.firebase.crashlytics.internal;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class DevelopmentPlatformProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f41986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DevelopmentPlatform f41987b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class DevelopmentPlatform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f41989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DevelopmentPlatformProvider f41990c;

        /* synthetic */ DevelopmentPlatform(DevelopmentPlatformProvider r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ String a(DevelopmentPlatform r3) {
            return r3.f41988a;
        }

        static /* synthetic */ String b(DevelopmentPlatform r3) {
            return r3.f41989b;
        }

        private DevelopmentPlatform(DevelopmentPlatformProvider r4) {
            this.f41990c = r4;
            int r3 = CommonUtils.p(DevelopmentPlatformProvider.a(r4), "com.google.firebase.crashlytics.unity_version", TypedValues.Custom.S_STRING);
            if (r3 == 0) goto L7;
            this.f41988a = "Unity";
            String r5 = DevelopmentPlatformProvider.a(r4).getResources().getString(r3);
            this.f41989b = r5;
            Logger.f().i("Unity Editor version is: " + r5);
            return;
        L7:
            if (DevelopmentPlatformProvider.b(r4, "flutter_assets/NOTICES.Z") == false) goto L10;
            this.f41988a = "Flutter";
            this.f41989b = null;
            Logger.f().i("Development platform is: Flutter");
            return;
        L10:
            this.f41988a = null;
            this.f41989b = null;
        }
    }

    public DevelopmentPlatformProvider(Context r3) {
        this.f41986a = r3;
        this.f41987b = null;
    }

    static /* synthetic */ Context a(DevelopmentPlatformProvider r3) {
        return r3.f41986a;
    }

    static /* synthetic */ boolean b(DevelopmentPlatformProvider r3, String r4) {
        return r3.c(r4);
    }

    private boolean c(String r3) {
        if (this.f41986a.getAssets() != null) goto L10;
        return false;
    L10:
        InputStream r4 = this.f41986a.getAssets().open(r3);     // Catch: IOException -> L9
        if (r4 == null) goto L8;
        r4.close();     // Catch: IOException -> L9
    L8:
        return true;
    L9:
        return false;
    }

    private DevelopmentPlatform f() {
        if (this.f41987b != null) goto L6;
        this.f41987b = new DevelopmentPlatform(this, null);
    L6:
        return this.f41987b;
    }

    public String d() {
        return DevelopmentPlatform.a(f());
    }

    public String e() {
        return DevelopmentPlatform.b(f());
    }
}
