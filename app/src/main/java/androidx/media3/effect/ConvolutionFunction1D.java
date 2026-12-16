package androidx.media3.effect;

import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ConvolutionFunction1D {

    public interface Provider {
        Size configure(Size r3);

        ConvolutionFunction1D getConvolution(long r3);
    }

    float domainEnd();

    float domainStart();

    float value(float r3);

    default float width() {
        return domainEnd() - domainStart();
    }
}
