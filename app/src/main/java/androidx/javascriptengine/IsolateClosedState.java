package androidx.javascriptengine;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import androidx.core.util.Consumer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class IsolateClosedState implements IsolateState {
    private final String mDescription;

    IsolateClosedState(String r3) {
        this.mDescription = r3;
    }

    @Override // androidx.javascriptengine.IsolateState
    public void addOnTerminatedCallback(Executor r3, Consumer<TerminationInfo> r4) {
        throw new IllegalStateException("Calling addOnTerminatedCallback() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public boolean canDie() {
        return false;
    }

    @Override // androidx.javascriptengine.IsolateState
    public void clearConsoleCallback() {
        throw new IllegalStateException("Calling clearConsoleCallback() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public void close() {
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(String r3) {
        throw new IllegalStateException("Calling evaluateJavaScriptAsync() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public MessagePort provideMessagePort(String r3, Executor r4, MessagePortClient r5) {
        throw new IllegalStateException("Calling provideMessagePort() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public void provideNamedData(String r3, byte[] r4) {
        throw new IllegalStateException("Calling provideNamedData() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public void removeOnTerminatedCallback(Consumer<TerminationInfo> r3) {
        throw new IllegalStateException("Calling removeOnTerminatedCallback() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public void setConsoleCallback(Executor r3, JavaScriptConsoleCallback r4) {
        throw new IllegalStateException("Calling setConsoleCallback() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(AssetFileDescriptor r3) {
        throw new IllegalStateException("Calling evaluateJavaScriptAsync() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public void setConsoleCallback(JavaScriptConsoleCallback r3) {
        throw new IllegalStateException("Calling setConsoleCallback() when " + this.mDescription);
    }

    @Override // androidx.javascriptengine.IsolateState
    public ListenableFuture<String> evaluateJavaScriptAsync(ParcelFileDescriptor r3) {
        throw new IllegalStateException("Calling evaluateJavaScriptAsync() when " + this.mDescription);
    }
}
