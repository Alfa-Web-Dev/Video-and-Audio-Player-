package com.iab.omid.library.unity3d.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.internal.c;
import com.iab.omid.library.unity3d.internal.e;
import com.iab.omid.library.unity3d.internal.h;
import com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher;
import com.iab.omid.library.unity3d.publisher.b;
import com.iab.omid.library.unity3d.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f45883l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f45884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f45885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<e> f45886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.unity3d.weakreference.a f45887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f45888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f45891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PossibleObstructionListener f45894k;

    static {
        f45883l = Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    a(AdSessionConfiguration r4, AdSessionContext r5) {
        this.f45886c = new ArrayList();
        this.f45889f = false;
        this.f45890g = false;
        this.f45885b = r4;
        this.f45884a = r5;
        String r3 = UUID.randomUUID().toString();
        this.f45891h = r3;
        d(null);
        if (r5.getAdSessionContextType() != AdSessionContextType.HTML) goto L5;
    L9:
        AdSessionStatePublisher r6 = new com.iab.omid.library.unity3d.publisher.a(r3, r5.getWebView());
    L8:
        this.f45888e = r6;
        this.f45888e.i();
        c.c().a(this);
        this.f45888e.a(r4);
        return;
    L5:
        if (r5.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) goto L9;
        r6 = new b(r3, r5.getInjectedResourcesMap(), r5.getOmidJsScriptContent());
        goto L8
    }

    private void a() {
        if (this.f45892i == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private e b(View r4) {
        Iterator<e> r3 = this.f45886c.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        e r5 = r3.next();
        if (r5.c().get() != r4) goto L4;
        return r5;
    L8:
        return null;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void addFriendlyObstruction(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        if (this.f45890g == true) goto L10;
        a(r3);
        a(r5);
        if (b(r3) != null) goto L9;
        this.f45886c.add(new e(r3, r4, r5));
        return;
    L9:
        return;
    }

    public View c() {
        return this.f45887d.get();
    }

    public List<e> d() {
        return this.f45886c;
    }

    public boolean e() {
        if (this.f45894k == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void error(ErrorType r3, String r4) {
        if (this.f45890g == true) goto L7;
        g.a(r3, "Error type is null");
        g.a(r4, "Message is null");
        getAdSessionStatePublisher().a(r3, r4);
        return;
    L7:
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f45889f == true) goto L5;
        return false;
    L5:
        if (this.f45890g == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void finish() {
        if (this.f45890g == false) goto L5;
        return;
    L5:
        this.f45887d.clear();
        removeAllFriendlyObstructions();
        this.f45890g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f45888e = null;
        this.f45894k = null;
    }

    public boolean g() {
        return this.f45890g;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public String getAdSessionId() {
        return this.f45891h;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f45888e;
    }

    public boolean h() {
        return this.f45885b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f45885b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f45889f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f45892i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f45893j = true;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void registerAdView(View r3) {
        if (this.f45890g == true) goto L10;
        g.a(r3, "AdView is null");
        if (c() != r3) goto L8;
        return;
    L8:
        d(r3);
        getAdSessionStatePublisher().a();
        c(r3);
        return;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f45890g == false) goto L5;
        return;
    L5:
        this.f45886c.clear();
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void removeFriendlyObstruction(View r3) {
        if (this.f45890g == true) goto L10;
        a(r3);
        e r4 = b(r3);
        if (r4 == null) goto L9;
        this.f45886c.remove(r4);
        return;
    L9:
        return;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener r3) {
        this.f45894k = r3;
    }

    @Override // com.iab.omid.library.unity3d.adsession.AdSession
    public void start() {
        if (this.f45889f == false) goto L5;
        return;
    L5:
        this.f45889f = true;
        c.c().c(this);
        float r3 = h.c().b();
        this.f45888e.a(r3);
        this.f45888e.a(com.iab.omid.library.unity3d.internal.a.a().b());
        this.f45888e.a(this, this.f45884a);
    }

    private static void a(View r3) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    private void b() {
        if (this.f45893j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    private void c(View r4) {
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
        r6.f45887d.clear();
        goto L8
    L23:
        return;
    }

    private void d(View r3) {
        this.f45887d = new com.iab.omid.library.unity3d.weakreference.a(r3);
    }

    private void a(String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() > 50) goto L11;
        if (f45883l.matcher(r3).matches() == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    L11:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
    }

    public void a(List<com.iab.omid.library.unity3d.weakreference.a> r3) {
        if (e() == false) goto L17;
        ArrayList r4 = new ArrayList();
        Iterator<com.iab.omid.library.unity3d.weakreference.a> r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        View r6 = r5.next().get();
        if (r6 == null) goto L6;
        r4.add(r6);
        goto L6
    L10:
        this.f45894k.onPossibleObstructionsDetected(this.f45891h, r4);
        return;
    }

    void a(@NonNull JSONObject r3) {
        b();
        getAdSessionStatePublisher().a(r3);
        this.f45893j = true;
    }
}
