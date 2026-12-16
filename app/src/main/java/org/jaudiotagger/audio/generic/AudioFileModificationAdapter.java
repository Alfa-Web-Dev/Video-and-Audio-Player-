package org.jaudiotagger.audio.generic;

import java.io.File;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.ModifyVetoException;

/* JADX INFO: loaded from: classes7.dex */
public class AudioFileModificationAdapter implements AudioFileModificationListener {
    public AudioFileModificationAdapter() {
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileModified(AudioFile r3, File r4) throws ModifyVetoException {
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileOperationFinished(File r3) {
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void fileWillBeModified(AudioFile r3, boolean r4) throws ModifyVetoException {
    }

    @Override // org.jaudiotagger.audio.generic.AudioFileModificationListener
    public void vetoThrown(AudioFileModificationListener r3, AudioFile r4, ModifyVetoException r5) {
    }
}
