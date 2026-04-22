package androidx.media;

import defpackage.t84;
import defpackage.v84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(t84 t84Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        v84 v84VarH = audioAttributesCompat.a;
        if (t84Var.e(1)) {
            v84VarH = t84Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) v84VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, t84 t84Var) {
        t84Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        t84Var.i(1);
        t84Var.l(audioAttributesImpl);
    }
}
