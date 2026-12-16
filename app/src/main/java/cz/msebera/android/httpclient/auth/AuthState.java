package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.util.Args;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class AuthState {
    private Queue<AuthOption> authOptions;
    private AuthScheme authScheme;
    private AuthScope authScope;
    private Credentials credentials;
    private AuthProtocolState state;

    public AuthState() {
        this.state = AuthProtocolState.UNCHALLENGED;
    }

    public Queue<AuthOption> getAuthOptions() {
        return this.authOptions;
    }

    public AuthScheme getAuthScheme() {
        return this.authScheme;
    }

    @Deprecated
    public AuthScope getAuthScope() {
        return this.authScope;
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public AuthProtocolState getState() {
        return this.state;
    }

    public boolean hasAuthOptions() {
        Queue<AuthOption> r3 = this.authOptions;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Deprecated
    public void invalidate() {
        reset();
    }

    public boolean isConnectionBased() {
        AuthScheme r3 = this.authScheme;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isConnectionBased() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Deprecated
    public boolean isValid() {
        if (this.authScheme == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void reset() {
        this.state = AuthProtocolState.UNCHALLENGED;
        this.authOptions = null;
        this.authScheme = null;
        this.authScope = null;
        this.credentials = null;
    }

    @Deprecated
    public void setAuthScheme(AuthScheme r3) {
        if (r3 != null) goto L5;
        reset();
        return;
    L5:
        this.authScheme = r3;
    }

    @Deprecated
    public void setAuthScope(AuthScope r3) {
        this.authScope = r3;
    }

    @Deprecated
    public void setCredentials(Credentials r3) {
        this.credentials = r3;
    }

    public void setState(AuthProtocolState r3) {
        if (r3 != null) goto L5;
        r3 = AuthProtocolState.UNCHALLENGED;
    L5:
        this.state = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("state:");
        r3.append(this.state);
        r3.append(";");
        if (this.authScheme == null) goto L6;
        r3.append("auth scheme:");
        r3.append(this.authScheme.getSchemeName());
        r3.append(";");
    L6:
        if (this.credentials == null) goto L9;
        r3.append("credentials present");
    L9:
        return r3.toString();
    }

    public void update(AuthScheme r3, Credentials r4) {
        Args.notNull(r3, "Auth scheme");
        Args.notNull(r4, "Credentials");
        this.authScheme = r3;
        this.credentials = r4;
        this.authOptions = null;
    }

    public void update(Queue<AuthOption> r3) {
        Args.notEmpty(r3, "Queue of auth options");
        this.authOptions = r3;
        this.authScheme = null;
        this.credentials = null;
    }
}
