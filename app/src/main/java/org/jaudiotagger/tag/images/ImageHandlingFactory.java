package org.jaudiotagger.tag.images;

import org.jaudiotagger.tag.TagOptionSingleton;

/* JADX INFO: loaded from: classes5.dex */
public class ImageHandlingFactory {
    private static AndroidImageHandler androidImageHandler;
    private static StandardImageHandler standardImageHandler;

    public ImageHandlingFactory() {
    }

    public static ImageHandler getInstance() {
        if (TagOptionSingleton.getInstance().isAndroid() == true) goto L10;
        if (standardImageHandler != null) goto L8;
        standardImageHandler = StandardImageHandler.getInstanceOf();
    L8:
        return standardImageHandler;
    L10:
        if (androidImageHandler != null) goto L13;
        androidImageHandler = AndroidImageHandler.getInstanceOf();
    L13:
        return androidImageHandler;
    }
}
