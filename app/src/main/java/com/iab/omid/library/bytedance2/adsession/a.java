package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.internal.c;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.internal.f;
import com.iab.omid.library.bytedance2.internal.i;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.b;
import com.iab.omid.library.bytedance2.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f45477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f45478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f45479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.bytedance2.weakreference.a f45480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f45481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f45484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f45487k;

    a(AdSessionConfiguration r3, AdSessionContext r4) {
        this(r3, r4, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f45485i == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private void b() {
        if (this.f45486j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        if (this.f45483g == false) goto L5;
        return;
    L5:
        this.f45479c.a(r3, r4, r5);
    }

    public View c() {
        return this.f45480d.get();
    }

    public List<e> d() {
        return this.f45479c.a();
    }

    public boolean e() {
        if (this.f45487k == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void error(ErrorType r3, String r4) {
        if (this.f45483g == true) goto L7;
        g.a(r3, "Error type is null");
        g.a(r4, "Message is null");
        getAdSessionStatePublisher().a(r3, r4);
        return;
    L7:
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f45482f == true) goto L5;
        return false;
    L5:
        if (this.f45483g == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void finish() {
        if (this.f45483g == false) goto L5;
        return;
    L5:
        this.f45480d.clear();
        removeAllFriendlyObstructions();
        this.f45483g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f45481e = null;
        this.f45487k = null;
    }

    public boolean g() {
        return this.f45483g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public String getAdSessionId() {
        return this.f45484h;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f45481e;
    }

    public boolean h() {
        return this.f45478b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f45478b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f45482f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f45485i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f45486j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void registerAdView(View r3) {
        if (this.f45483g == true) goto L10;
        g.a(r3, "AdView is null");
        if (c() != r3) goto L8;
        return;
    L8:
        b(r3);
        getAdSessionStatePublisher().a();
        a(r3);
        return;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f45483g == false) goto L5;
        return;
    L5:
        this.f45479c.b();
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeFriendlyObstruction(View r3) {
        if (this.f45483g == false) goto L5;
        return;
    L5:
        this.f45479c.c(r3);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener r3) {
        this.f45487k = r3;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void start() {
        if (this.f45482f == false) goto L5;
        return;
    L5:
        this.f45482f = true;
        c.c().c(this);
        float r3 = i.c().b();
        this.f45481e.a(r3);
        this.f45481e.a(com.iab.omid.library.bytedance2.internal.a.a().b());
        this.f45481e.a(this, this.f45477a);
    }

    a(AdSessionConfiguration r3, AdSessionContext r4, String r5) {
        this.f45479c = new f();
        this.f45482f = false;
        this.f45483g = false;
        this.f45478b = r3;
        this.f45477a = r4;
        this.f45484h = r5;
        b(null);
        if (r4.getAdSessionContextType() != AdSessionContextType.HTML) goto L5;
    L8:
        AdSessionStatePublisher r6 = new com.iab.omid.library.bytedance2.publisher.a(r5, r4.getWebView());
    L7:
        this.f45481e = r6;
        this.f45481e.i();
        c.c().a(this);
        this.f45481e.a(r3);
        return;
    L5:
        if (r4.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) goto L8;
        r6 = new b(r5, r4.getInjectedResourcesMap(), r4.getOmidJsScriptContent());
        goto L7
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
        r6.f45480d.clear();
        goto L8
    L23:
        return;
    }

    private void b(View r3) {
        this.f45480d = new com.iab.omid.library.bytedance2.weakreference.a(r3);
    }

    public void a(List<com.iab.omid.library.bytedance2.weakreference.a> r3) {
        if (e() == false) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<com.iab.omid.library.bytedance2.weakreference.a> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        View r6 = r5.next().get();
        if (r6 == null) goto L6;
        r4.add(r6);
        goto L6
    L10:
        this.f45487k.onPossibleObstructionsDetected(this.f45484h, r4);
        return;
    }

    void a(@NonNull JSONObject r3) {
        b();
        getAdSessionStatePublisher().a(r3);
        this.f45486j = true;
    }
}
