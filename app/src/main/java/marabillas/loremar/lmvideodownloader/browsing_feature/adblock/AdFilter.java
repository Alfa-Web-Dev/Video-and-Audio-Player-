package marabillas.loremar.lmvideodownloader.browsing_feature.adblock;

import androidx.room.Entity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Entity
public final class AdFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f94451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f94452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f94453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f94454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f94455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f94456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f94457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    List f94458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List f94459i;

    public AdFilter() {
        this.f94452b = null;
        this.f94453c = "";
        this.f94454d = "";
        this.f94455e = new ArrayList();
        this.f94456f = false;
        this.f94457g = false;
        this.f94458h = new ArrayList();
        this.f94459i = new ArrayList();
    }

    public String toString() {
        return "{ fiterStr: " + this.f94452b + "\nstartsWith: " + this.f94453c + "\nstartsWithDomain: " + this.f94454d + "\ncontains: " + this.f94455e + "\nendsWidthLast: " + this.f94456f + "\nisException: " + this.f94457g + "\ndomains: " + this.f94458h + "\nexcDomains" + this.f94459i + " }";
    }
}
