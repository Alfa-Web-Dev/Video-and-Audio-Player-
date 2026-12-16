package io.ktor.client.plugins.logging;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lio/ktor/client/plugins/logging/Logger;", "", "", PglCryptUtils.KEY_MESSAGE, "", "a", "(Ljava/lang/String;)V", "Companion", "ktor-client-logging"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f82978a = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/logging/Logger$Companion;", "", "()V", "ktor-client-logging"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f82979a = null;

        static {
            f82979a = new Companion();
        }

        private Companion() {
        }
    }

    static {
        f82978a = Companion.f82979a;
    }

    void a(String r3);
}
