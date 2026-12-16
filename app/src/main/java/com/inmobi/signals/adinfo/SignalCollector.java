package com.inmobi.signals.adinfo;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.inmobi.media.Ui;
import com.inmobi.media.Vi;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u0010\u001a\u00020\u000f28\u0010\u000e\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0012\u001a\u00020\r28\u0010\u000e\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/inmobi/signals/adinfo/SignalCollector;", "", "", "", "listOfTopics", "<init>", "(Ljava/util/List;)V", "Lkotlin/Function2;", "Landroid/os/Bundle;", "Lkotlin/ParameterName;", "name", "bundle", "topic", "", "onEvent", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "createSubscriber", "(Lkotlin/jvm/functions/Function2;)Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "setupAppLovinCommunicator", "(Lkotlin/jvm/functions/Function2;)V", "Ljava/util/List;", "getListOfTopics", "()Ljava/util/List;", "Lcom/applovin/communicator/AppLovinCommunicator;", "communicator", "Lcom/applovin/communicator/AppLovinCommunicator;", "communicatorSubscriber", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "Companion", "com/inmobi/media/Ui", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignalCollector {

    @NotNull
    public static final Ui Companion = null;

    @NotNull
    private static final String TAG = "SignalCollector";

    @NotNull
    private final AppLovinCommunicator communicator;

    @Nullable
    private AppLovinCommunicatorSubscriber communicatorSubscriber;

    @NotNull
    private final List<String> listOfTopics;

    static {
        Companion = new Ui();
    }

    public SignalCollector(@NotNull List<String> r3) {
        Intrinsics.h(r3, "listOfTopics");
        this.listOfTopics = r3;
        AppLovinCommunicator r4 = AppLovinCommunicator.getInstance();
        Intrinsics.g(r4, "getInstance(...)");
        this.communicator = r4;
    }

    private final AppLovinCommunicatorSubscriber createSubscriber(Function2<? super Bundle, ? super String, Unit> r3) {
        return new Vi(r3);
    }

    @NotNull
    public final List<String> getListOfTopics() {
        return this.listOfTopics;
    }

    public final void setupAppLovinCommunicator(@NotNull Function2<? super Bundle, ? super String, Unit> r3) {
        Intrinsics.h(r3, "onEvent");
        AppLovinCommunicatorSubscriber r4 = createSubscriber(r3);     // Catch: Throwable -> L5
        this.communicatorSubscriber = r4;     // Catch: Throwable -> L5
        this.communicator.subscribe(r4, this.listOfTopics);     // Catch: Throwable -> L5
        Objects.toString(this.listOfTopics);     // Catch: Throwable -> L5
        return;
    }
}
