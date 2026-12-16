package androidx.javascriptengine;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import androidx.core.util.Consumer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
interface IsolateState {
    void addOnTerminatedCallback(Executor r3, Consumer<TerminationInfo> r4);

    boolean canDie();

    void clearConsoleCallback();

    void close();

    ListenableFuture<String> evaluateJavaScriptAsync(AssetFileDescriptor r3);

    ListenableFuture<String> evaluateJavaScriptAsync(ParcelFileDescriptor r3);

    ListenableFuture<String> evaluateJavaScriptAsync(String r3);

    default void onDied(TerminationInfo r3) {
    }

    MessagePort provideMessagePort(String r3, Executor r4, MessagePortClient r5);

    void provideNamedData(String r3, byte[] r4);

    void removeOnTerminatedCallback(Consumer<TerminationInfo> r3);

    void setConsoleCallback(JavaScriptConsoleCallback r3);

    void setConsoleCallback(Executor r3, JavaScriptConsoleCallback r4);
}
