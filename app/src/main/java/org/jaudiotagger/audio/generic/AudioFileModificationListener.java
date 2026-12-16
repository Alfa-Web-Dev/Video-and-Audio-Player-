package org.jaudiotagger.audio.generic;

import java.io.File;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

/* JADX INFO: loaded from: classes7.dex */
public interface AudioFileModificationListener {
    void fileModified(AudioFile r3, File r4) throws ModifyVetoException;

    void fileOperationFinished(File r3);

    void fileWillBeModified(AudioFile r3, boolean r4) throws ModifyVetoException;

    void vetoThrown(AudioFileModificationListener r3, AudioFile r4, ModifyVetoException r5);
}
