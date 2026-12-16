package com.rocks.themelibrary;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/themelibrary/ThemeSharedPreferences;", "", "a", "Companion", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeSharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f75123a = null;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/rocks/themelibrary/ThemeSharedPreferences$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "imagePath", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/content/Context;", "context", TypedValues.Custom.S_STRING, "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "CUSTOM_THEME_PREFERENCE_FILE_NAME", "Ljava/lang/String;", "CUSTOM_THEME_IMAGE_PATH", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final String a(Context r3, String r4) {
            Intrinsics.h(r3, "context");
            Intrinsics.h(r4, TypedValues.Custom.S_STRING);
            return String.valueOf(r3.getSharedPreferences("THEME_PREFERENCE_FILE_", 0).getString(r4, ""));
        }

        public final void b(Activity r3, String r4) {
            Intrinsics.h(r3, "activity");
            Intrinsics.h(r4, "imagePath");
            SharedPreferences r5 = r3.getSharedPreferences("THEME_PREFERENCE_FILE_", 0);
            if (r5 != null) goto L5;
            return;
        L5:
            SharedPreferences.Editor r6 = r5.edit();
            r6.putString("CUSTOM_THEME_IAMGE_PATH", r4);
            r6.apply();
        }

        private Companion() {
        }
    }

    static {
        f75123a = new Companion(null);
    }
}
