package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
interface EbmlReaderOutput {
    public static final int TYPE_BINARY = 4;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_MASTER = 1;
    public static final int TYPE_STRING = 3;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_UNSIGNED_INT = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ElementType {
    }

    void binaryElement(int r3, int r4, ExtractorInput r5) throws IOException, InterruptedException;

    void endMasterElement(int r3) throws ParserException;

    void floatElement(int r3, double r4) throws ParserException;

    int getElementType(int r3);

    void integerElement(int r3, long r4) throws ParserException;

    boolean isLevel1Element(int r3);

    void startMasterElement(int r3, long r4, long r5) throws ParserException;

    void stringElement(int r3, String r4) throws ParserException;
}
