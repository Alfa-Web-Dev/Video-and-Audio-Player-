package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface c52 {
    View a();

    void a(View r3);

    void a(View r3, Map r4, Map r5);

    void b(View r3);

    boolean b();

    View c();

    boolean d();

    void destroy();

    float e();

    ArrayList f();

    String getAdvertiser();

    String getBody();

    String getCallToAction();

    Bundle getExtras();

    boolean getHasVideoContent();

    String getHeadline();

    hc1 getIcon();

    String getPrice();

    String getStore();

    void recordImpression();
}
