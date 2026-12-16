package ads_mobile_sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ps1 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g02 f12581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12582b;

    public static class a extends ps1 {
        public a(String r3) {
            super(r3);
        }
    }

    public ps1(IOException r3) {
        super(r3.getMessage(), r3);
        this.f12581a = null;
    }

    public static ps1 b() {
        return new ps1("Protocol message end-group tag did not match expected tag.");
    }

    public static ps1 c() {
        return new ps1("Protocol message contained an invalid tag (zero).");
    }

    public static ps1 d() {
        return new ps1("Protocol message had invalid UTF-8.");
    }

    public static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static ps1 f() {
        return new ps1("CodedInputStream encountered a malformed varint.");
    }

    public static ps1 g() {
        return new ps1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static ps1 h() {
        return new ps1("Failed to parse the message.");
    }

    public static ps1 i() {
        return new ps1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static ps1 k() {
        return new ps1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public static ps1 l() {
        return new ps1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public boolean a() {
        return this.f12582b;
    }

    public void j() {
        this.f12582b = true;
    }

    public ps1 a(g02 r3) {
        this.f12581a = r3;
        return this;
    }

    public ps1(String r3) {
        super(r3);
        this.f12581a = null;
    }

    public ps1(String r3, IOException r4) {
        super(r3, r4);
        this.f12581a = null;
    }
}
