package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/client/plugins/UserAgent$Config;", "", "a", "(Lio/ktor/client/plugins/UserAgent$Config;)V"}, k = 3, mv = {1, 6, 0})
final class UserAgentKt$BrowserUserAgent$1 extends Lambda implements Function1<UserAgent.Config, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final UserAgentKt$BrowserUserAgent$1 f82825i = null;

    static {
        f82825i = new UserAgentKt$BrowserUserAgent$1();
    }

    UserAgentKt$BrowserUserAgent$1() {
        super(1);
    }

    public final void a(UserAgent.Config r3) {
        Intrinsics.h(r3, "$this$install");
        r3.b("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Ubuntu Chromium/70.0.3538.77 Chrome/70.0.3538.77 Safari/537.36");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((UserAgent.Config) r3);
        return Unit.f86163a;
    }
}
