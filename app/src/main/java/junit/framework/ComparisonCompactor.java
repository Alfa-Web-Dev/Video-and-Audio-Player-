package junit.framework;

/* JADX INFO: loaded from: classes7.dex */
public class ComparisonCompactor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f86037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86039e;

    public ComparisonCompactor(int r3, String r4, String r5) {
        this.f86035a = r3;
        this.f86036b = r4;
        this.f86037c = r5;
    }

    private boolean a() {
        return this.f86036b.equals(this.f86037c);
    }

    private String c(String r5) {
        String r6 = "[" + r5.substring(this.f86038d, (r5.length() - this.f86039e) + 1) + "]";
        if (this.f86038d <= 0) goto L6;
        r6 = d() + r6;
    L6:
        if (this.f86039e > 0) goto L8;
        return r6;
    L8:
        return r6 + e();
    }

    private String d() {
        StringBuilder r3 = new StringBuilder();
        if (this.f86038d <= this.f86035a) goto L5;
        String r4 = "...";
    L6:
        r3.append(r4);
        r3.append(this.f86036b.substring(Math.max(0, this.f86038d - this.f86035a), this.f86038d));
        return r3.toString();
    L5:
        r4 = "";
        goto L6
    }

    private String e() {
        int r3 = Math.min(((this.f86036b.length() - this.f86039e) + 1) + this.f86035a, this.f86036b.length());
        StringBuilder r4 = new StringBuilder();
        String r5 = this.f86036b;
        r4.append(r5.substring((r5.length() - this.f86039e) + 1, r3));
        if (((this.f86036b.length() - this.f86039e) + 1) >= (this.f86036b.length() - this.f86035a)) goto L5;
        String r6 = "...";
    L6:
        r4.append(r6);
        return r4.toString();
    L5:
        r6 = "";
        goto L6
    }

    private void f() {
        this.f86038d = 0;
        int r3 = Math.min(this.f86036b.length(), this.f86037c.length());
    L3:
        int r4 = this.f86038d;
        if (r4 >= r3) goto L9;
        if (this.f86036b.charAt(r4) != this.f86037c.charAt(this.f86038d)) goto L12;
        this.f86038d++;
        goto L3
    L12:
        return;
    }

    private void g() {
        int r3 = this.f86036b.length() - 1;
        int r4 = this.f86037c.length() - 1;
    L3:
        int r5 = this.f86038d;
        if (r4 < r5) goto L10;
        if (r3 < r5) goto L10;
        if (this.f86036b.charAt(r3) != this.f86037c.charAt(r4)) goto L10;
        r4 = r4 - 1;
        r3 = r3 - 1;
    L10:
        this.f86039e = this.f86036b.length() - r3;
    }

    public String b(String r3) {
        if (this.f86036b == null) goto L12;
        if (this.f86037c == null) goto L12;
        if (a() == true) goto L12;
        f();
        g();
        return Assert.f(r3, c(this.f86036b), c(this.f86037c));
    L12:
        return Assert.f(r3, this.f86036b, this.f86037c);
    }
}
