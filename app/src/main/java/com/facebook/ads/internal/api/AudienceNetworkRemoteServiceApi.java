package com.facebook.ads.internal.api;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.Message;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.infer.annotation.Nullsafe;
import com.facebook.proguard.annotations.DoNotStripAny;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@DoNotStripAny
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface AudienceNetworkRemoteServiceApi {

    @Keep
    @DoNotStripAny
    public interface HorizonWorldUrlLauncher {
        boolean launchUrl(Context r3, Uri r4);
    }

    @Keep
    @DoNotStripAny
    public interface MessageHandler {
        boolean handleMessage(Message r3);
    }

    @Keep
    @DoNotStripAny
    public interface PackageVerifier {
        @Nullable
        String verifyPackage(Context r3, Message r4, @Nullable String r5);
    }

    @Nullable
    IBinder onBind(Intent r3);

    void onCreate();

    void onDestroy();

    void setHorizonWorldUrlLauncher(HorizonWorldUrlLauncher r3);

    void setMessageHandler(MessageHandler r3);

    void setPackageVerifier(PackageVerifier r3);
}
