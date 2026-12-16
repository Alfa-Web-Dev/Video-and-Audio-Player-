package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AdSession {
    public AdSession() {
    }

    public static AdSession createAdSession(AdSessionConfiguration r3, AdSessionContext r4) {
        g.a();
        g.a(r3, "AdSessionConfiguration is null");
        g.a(r4, "AdSessionContext is null");
        return new a(r3, r4);
    }

    public abstract void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5);

    public abstract void error(ErrorType r3, String r4);

    public abstract void finish();

    public abstract String getAdSessionId();

    public abstract AdSessionStatePublisher getAdSessionStatePublisher();

    public abstract void registerAdView(View r3);

    public abstract void removeAllFriendlyObstructions();

    public abstract void removeFriendlyObstruction(View r3);

    public abstract void setPossibleObstructionListener(PossibleObstructionListener r3);

    public abstract void start();
}
