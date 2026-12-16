package com.iab.omid.library.vungle.adsession;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.utils.g;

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

    public abstract void registerAdView(@Nullable View r3);

    public abstract void removeAllFriendlyObstructions();

    public abstract void removeFriendlyObstruction(View r3);

    public abstract void setPossibleObstructionListener(PossibleObstructionListener r3);

    public abstract void start();
}
