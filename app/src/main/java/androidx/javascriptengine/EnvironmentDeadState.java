package androidx.javascriptengine;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Consumer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class EnvironmentDeadState implements IsolateState {
    private final TerminationInfo mTerminationInfo;

    EnvironmentDeadState(TerminationInfo r3) {
        this.mTerminationInfo = r3;
    }

    public static /* synthetic */ Object a(EnvironmentDeadState r3, CallbackToFutureAdapter.Completer r4) {
        r4.setException(r3.mTerminationInfo.toJavaScriptException());
        return "evaluateJavascript Future";
    }

    public static /* synthetic */ void b(EnvironmentDeadState r3, Consumer r4) {
        r4.accept(r3.mTerminationInfo);
    }

    private ListenableFuture<String> getEnvironmentDeadFuture() {
        return CallbackToFutureAdapter.getFuture(new a(this));
    }

    @Override // androidx.javascriptengine.IsolateState
    public void addOnTerminatedCallback(Executor r3, final Consumer<TerminationInfo> r4) {
        r3.execute(new b(this, r4));
    }

    @Override // androidx.javascriptengine.IsolateState
    public boolean canDie() {
        return false;
    }

    @Override // androidx.javascriptengine.IsolateState
    public void clearConsoleCallback() {
    }

    @Override // androidx.javascriptengine.IsolateState
    public void close() {
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(String r3) {
        return getEnvironmentDeadFuture();
    }

    @Override // androidx.javascriptengine.IsolateState
    public MessagePort provideMessagePort(String r3, Executor r4, MessagePortClient r5) {
        return new MessagePort();
    }

    @Override // androidx.javascriptengine.IsolateState
    public void provideNamedData(String r3, byte[] r4) {
    }

    @Override // androidx.javascriptengine.IsolateState
    public void removeOnTerminatedCallback(Consumer<TerminationInfo> r3) {
    }

    @Override // androidx.javascriptengine.IsolateState
    public void setConsoleCallback(JavaScriptConsoleCallback r3) {
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(AssetFileDescriptor r3) {
        return getEnvironmentDeadFuture();
    }

    @Override // androidx.javascriptengine.IsolateState
    public void setConsoleCallback(Executor r3, JavaScriptConsoleCallback r4) {
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(ParcelFileDescriptor r3) {
        return getEnvironmentDeadFuture();
    }
}
