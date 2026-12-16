package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@KeepForSdk
public final class Registrar implements ComponentRegistrar {

    private static class FIIDInternalAdapter implements FirebaseInstanceIdInternal {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final FirebaseInstanceId f44040a;

        public FIIDInternalAdapter(FirebaseInstanceId r3) {
            this.f44040a = r3;
        }

        static final /* synthetic */ String c(Task r3) {
            return ((InstanceIdResult) r3.getResult()).getToken();
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public Task a() {
            String r3 = this.f44040a.m();
            if (r3 == null) goto L7;
            return Tasks.forResult(r3);
        L7:
            return this.f44040a.i().continueWith(Registrar$FIIDInternalAdapter$$Lambda$0.f44041a);
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public void b(FirebaseInstanceIdInternal.NewTokenListener r3) {
            this.f44040a.a(r3);
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public String getToken() {
            return this.f44040a.m();
        }
    }

    public Registrar() {
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(ComponentContainer r5) {
        return new FirebaseInstanceId((FirebaseApp) r5.a(FirebaseApp.class), r5.c(UserAgentPublisher.class), r5.c(HeartBeatInfo.class), (FirebaseInstallationsApi) r5.a(FirebaseInstallationsApi.class));
    }

    static final /* synthetic */ FirebaseInstanceIdInternal lambda$getComponents$1$Registrar(ComponentContainer r3) {
        return new FIIDInternalAdapter((FirebaseInstanceId) r3.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.e(FirebaseInstanceId.class).b(Dependency.l(FirebaseApp.class)).b(Dependency.j(UserAgentPublisher.class)).b(Dependency.j(HeartBeatInfo.class)).b(Dependency.l(FirebaseInstallationsApi.class)).f(Registrar$$Lambda$0.f44038a).c().d(), Component.e(FirebaseInstanceIdInternal.class).b(Dependency.l(FirebaseInstanceId.class)).f(Registrar$$Lambda$1.f44039a).d(), LibraryVersionComponent.b("fire-iid", "21.1.0")});
    }
}
