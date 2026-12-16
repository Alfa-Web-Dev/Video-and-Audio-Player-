package com.bytedance.sdk.openadsdk.core.mug;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private final AdSession jdl;
    protected String lej;
    protected int nf;
    private boolean no;
    protected boolean qam;
    protected VastProperties sh;
    private final AdEvents wc;

    public no(AdSession r3, AdEvents r4, View r5) {
        this.no = false;
        this.qam = false;
        this.nf = 0;
        this.jdl = r3;
        this.wc = r4;
        this.lej = r3.getAdSessionId();
        qam(r5);
    }

    public void lej() {
        qam(3);
    }

    void nf(int r3) {
    }

    void qam(float r3, boolean r4) {
    }

    void nf() {
        qam(4);
    }

    public void qam(boolean r3) {
    }

    public void qam(boolean r3, float r4) {
    }

    void qam(View r3) {
        if (r3 == null) goto L9;
        AdSession r4 = this.jdl;
        if (r4 == null) goto L8;
        r4.registerAdView(r3);
        return;
    L8:
        return;
    }

    public void qam(View r3, FriendlyObstructionPurpose r4) {
        AdSession r5 = this.jdl;
        if (r5 == null) goto L6;
        r5.addFriendlyObstruction(r3, r4, null);
        return;
    }

    boolean qam() {
        return this.qam;
    }

    public void qam(int r4) {
        if (this.jdl != null) goto L5;
        return;
    L5:
        if (this.wc != null) goto L8;
        return;
    L8:
        if (jdl.lej() == true) goto L10;
        return;
    L10:
        if (r4 == 1) goto L35;
        if (r4 == 2) goto L29;
        if (r4 == 3) goto L23;
        if (r4 != 4) goto L48;
        int r3 = this.nf;
        if (r3 == 0) goto L41;
        if (r3 == 4) goto L42;
        this.jdl.finish();
        this.qam = false;
    L37:
        this.nf = r4;
        return;
    L42:
        return;
    L41:
        return;
    L48:
        return;
    L23:
        if (this.no == true) goto L43;
        int r5 = this.nf;
        if (r5 == 1) goto L27;
        if (r5 == 2) goto L27;
        return;
    L27:
        this.wc.impressionOccurred();
        this.no = true;
        goto L37
    L43:
        return;
    L29:
        if (this.nf != 0) goto L45;
        this.jdl.start();
        if (this.sh != null) goto L33;
        this.sh = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
    L33:
        this.wc.loaded(this.sh);
        this.qam = true;
        this.sh = null;
        goto L37
    L45:
        return;
    L35:
        if (this.nf != 0) goto L46;
        this.jdl.start();
        this.wc.loaded();
        this.qam = true;
        goto L37
    }

    public void qam(Set<Pair<View, FriendlyObstructionPurpose>> r3) {
        Iterator<Pair<View, FriendlyObstructionPurpose>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Pair<View, FriendlyObstructionPurpose> r5 = r4.next();
        qam((View) r5.first, (FriendlyObstructionPurpose) r5.second);
        goto L4
    }
}
