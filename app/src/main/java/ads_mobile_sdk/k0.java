package ads_mobile_sdk;

import android.content.res.Configuration;
import androidx.activity.ComponentActivity;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface k0 {
    default void a() {
    }

    void a(ComponentActivity r3);

    default void b() {
    }

    default void c() {
    }

    default void e() {
    }

    default void onConfigurationChanged(Configuration r3) {
        Intrinsics.h(r3, "configuration");
    }

    void onDestroy();

    default void onPause() {
    }

    default void onResume() {
    }

    default void onStop() {
    }

    default Object a(FullScreenContentError r3, Continuation r4) {
        return Unit.f86163a;
    }
}
