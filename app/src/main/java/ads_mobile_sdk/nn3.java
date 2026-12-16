package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public interface nn3 {
    ListenableFuture a();

    ListenableFuture a(Context r3);

    ListenableFuture a(Context r3, String r4, View r5, Activity r6);

    void a(InputEvent r3);

    ListenableFuture b(Context r3, String r4, View r5, Activity r6);

    String b();

    xb c();
}
