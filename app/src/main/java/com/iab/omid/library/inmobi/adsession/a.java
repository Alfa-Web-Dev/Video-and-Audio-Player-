package com.iab.omid.library.inmobi.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.inmobi.internal.c;
import com.iab.omid.library.inmobi.internal.e;
import com.iab.omid.library.inmobi.internal.f;
import com.iab.omid.library.inmobi.internal.i;
import com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher;
import com.iab.omid.library.inmobi.publisher.b;
import com.iab.omid.library.inmobi.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f45607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f45608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f45609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.inmobi.weakreference.a f45610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f45611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f45614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f45617k;

    a(AdSessionConfiguration r3, AdSessionContext r4) {
        this(r3, r4, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f45615i == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private void b() {
        if (this.f45616j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        if (this.f45613g == false) goto L5;
        return;
    L5:
        this.f45609c.a(r3, r4, r5);
    }

    public String c() {
        return this.f45614h;
    }

    public AdSessionStatePublisher d() {
        return this.f45611e;
    }

    public View e() {
        return this.f45610d.get();
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void error(ErrorType r3, String r4) {
        if (this.f45613g == true) goto L7;
        g.a(r3, "Error type is null");
        g.a(r4, "Message is null");
        d().a(r3, r4);
        return;
    L7:
        throw new IllegalStateException("AdSession is finished");
    }

    public List<e> f() {
        return this.f45609c.a();
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void finish() {
        if (this.f45613g == false) goto L5;
        return;
    L5:
        this.f45610d.clear();
        removeAllFriendlyObstructions();
        this.f45613g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f45611e = null;
        this.f45617k = null;
    }

    public boolean g() {
        if (this.f45617k == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean h() {
        if (this.f45612f == true) goto L5;
        return false;
    L5:
        if (this.f45613g == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean i() {
        return this.f45613g;
    }

    public boolean j() {
        return this.f45608b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f45608b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f45612f;
    }

    void m() {
        a();
        d().g();
        this.f45615i = true;
    }

    void n() {
        b();
        d().h();
        this.f45616j = true;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void registerAdView(@Nullable View r3) {
        if (this.f45613g == false) goto L6;
        return;
    L6:
        if (e() != r3) goto L8;
        return;
    L8:
        b(r3);
        d().a();
        a(r3);
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f45613g == false) goto L5;
        return;
    L5:
        this.f45609c.b();
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void removeFriendlyObstruction(View r3) {
        if (this.f45613g == false) goto L5;
        return;
    L5:
        this.f45609c.c(r3);
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener r3) {
        this.f45617k = r3;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void start() {
        if (this.f45612f == false) goto L5;
        return;
    L5:
        if (this.f45611e == null) goto L10;
        this.f45612f = true;
        c.c().c(this);
        float r3 = i.c().b();
        this.f45611e.a(r3);
        this.f45611e.a(com.iab.omid.library.inmobi.internal.a.a().b());
        this.f45611e.a(this, this.f45607a);
        return;
    }

    a(AdSessionConfiguration r3, AdSessionContext r4, String r5) {
        this.f45609c = new f();
        this.f45612f = false;
        this.f45613g = false;
        this.f45608b = r3;
        this.f45607a = r4;
        this.f45614h = r5;
        b(null);
        if (r4.getAdSessionContextType() != AdSessionContextType.HTML) goto L5;
    L9:
        AdSessionStatePublisher r6 = new com.iab.omid.library.inmobi.publisher.a(r5, r4.getWebView());
    L8:
        this.f45611e = r6;
        this.f45611e.i();
        c.c().a(this);
        this.f45611e.a(r3);
        return;
    L5:
        if (r4.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) goto L9;
        r6 = new b(r5, r4.getInjectedResourcesMap(), r4.getOmidJsScriptContent());
        goto L8
    }

    private void a(@Nullable View r4) {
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
        if (r6.e() != r4) goto L8;
        r6.f45610d.clear();
        goto L8
    L23:
        return;
    }

    private void b(@Nullable View r3) {
        this.f45610d = new com.iab.omid.library.inmobi.weakreference.a(r3);
    }

    public void a(List<com.iab.omid.library.inmobi.weakreference.a> r3) {
        if (g() == false) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<com.iab.omid.library.inmobi.weakreference.a> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        View r6 = r5.next().get();
        if (r6 == null) goto L6;
        r4.add(r6);
        goto L6
    L10:
        this.f45617k.onPossibleObstructionsDetected(this.f45614h, r4);
        return;
    }

    void a(@NonNull JSONObject r3) {
        b();
        d().a(r3);
        this.f45616j = true;
    }
}
