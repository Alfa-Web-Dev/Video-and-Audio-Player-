package com.iab.omid.library.mmadbridge.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.internal.c;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.internal.f;
import com.iab.omid.library.mmadbridge.internal.i;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.iab.omid.library.mmadbridge.publisher.b;
import com.iab.omid.library.mmadbridge.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f45748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f45749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f45750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.mmadbridge.weakreference.a f45751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f45752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f45755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f45758k;

    a(AdSessionConfiguration r3, AdSessionContext r4) {
        this(r3, r4, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f45756i == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private void b() {
        if (this.f45757j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        if (this.f45754g == false) goto L5;
        return;
    L5:
        this.f45750c.a(r3, r4, r5);
    }

    public View c() {
        return this.f45751d.get();
    }

    public List<e> d() {
        return this.f45750c.a();
    }

    public boolean e() {
        if (this.f45758k == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void error(ErrorType r3, String r4) {
        if (this.f45754g == true) goto L7;
        g.a(r3, "Error type is null");
        g.a(r4, "Message is null");
        getAdSessionStatePublisher().a(r3, r4);
        return;
    L7:
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f45753f == true) goto L5;
        return false;
    L5:
        if (this.f45754g == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void finish() {
        if (this.f45754g == false) goto L5;
        return;
    L5:
        this.f45751d.clear();
        removeAllFriendlyObstructions();
        this.f45754g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f45752e = null;
        this.f45758k = null;
    }

    public boolean g() {
        return this.f45754g;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public String getAdSessionId() {
        return this.f45755h;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f45752e;
    }

    public boolean h() {
        return this.f45749b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f45749b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f45753f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f45756i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f45757j = true;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void registerAdView(View r3) {
        if (this.f45754g == true) goto L10;
        g.a(r3, "AdView is null");
        if (c() != r3) goto L8;
        return;
    L8:
        b(r3);
        getAdSessionStatePublisher().a();
        a(r3);
        return;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f45754g == false) goto L5;
        return;
    L5:
        this.f45750c.b();
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void removeFriendlyObstruction(View r3) {
        if (this.f45754g == false) goto L5;
        return;
    L5:
        this.f45750c.c(r3);
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener r3) {
        this.f45758k = r3;
    }

    @Override // com.iab.omid.library.mmadbridge.adsession.AdSession
    public void start() {
        if (this.f45753f == false) goto L5;
        return;
    L5:
        this.f45753f = true;
        c.c().c(this);
        float r3 = i.c().b();
        this.f45752e.a(r3);
        this.f45752e.a(com.iab.omid.library.mmadbridge.internal.a.a().b());
        this.f45752e.a(this, this.f45748a);
    }

    a(AdSessionConfiguration r3, AdSessionContext r4, String r5) {
        this.f45750c = new f();
        this.f45753f = false;
        this.f45754g = false;
        this.f45749b = r3;
        this.f45748a = r4;
        this.f45755h = r5;
        b(null);
        if (r4.getAdSessionContextType() != AdSessionContextType.HTML) goto L5;
    L9:
        AdSessionStatePublisher r6 = new com.iab.omid.library.mmadbridge.publisher.a(r5, r4.getWebView());
    L8:
        this.f45752e = r6;
        this.f45752e.i();
        c.c().a(this);
        this.f45752e.a(r3);
        return;
    L5:
        if (r4.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) goto L9;
        r6 = new b(r5, r4.getInjectedResourcesMap(), r4.getOmidJsScriptContent());
        goto L8
    }

    private void a(View r4) {
        Collection<a> r3 = c.c().b();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L22;
        Iterator<a> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L23;
        a r6 = r5.next();
        if (r6 == this) goto L8;
        if (r6.c() != r4) goto L8;
        r6.f45751d.clear();
        goto L8
    L23:
        return;
    }

    private void b(View r3) {
        this.f45751d = new com.iab.omid.library.mmadbridge.weakreference.a(r3);
    }

    public void a(List<com.iab.omid.library.mmadbridge.weakreference.a> r3) {
        if (e() == false) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<com.iab.omid.library.mmadbridge.weakreference.a> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        View r6 = r5.next().get();
        if (r6 == null) goto L6;
        r4.add(r6);
        goto L6
    L10:
        this.f45758k.onPossibleObstructionsDetected(this.f45755h, r4);
        return;
    }

    void a(@NonNull JSONObject r3) {
        b();
        getAdSessionStatePublisher().a(r3);
        this.f45757j = true;
    }
}
