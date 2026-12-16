package com.facebook.ads.internal.api;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.infer.annotation.Nullsafe;
import com.facebook.proguard.annotations.DoNotStripAny;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@DoNotStripAny
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface AudienceNetworkActivityApi {
    public static final int EXTERNAL_FINISH_REASON = 0;

    void dump(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6);

    void finish(int r3);

    void onActivityResult(int r3, int r4, Intent r5);

    void onBackPressed();

    void onConfigurationChanged(Configuration r3);

    void onCreate(Bundle r3);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle r3);

    void onStart();

    void onStop();

    boolean onTouchEvent(MotionEvent r3);
}
