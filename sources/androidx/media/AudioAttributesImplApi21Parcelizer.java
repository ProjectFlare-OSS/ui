package androidx.media;

import android.media.AudioAttributes;
import defpackage.t84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(t84 t84Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) t84Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = t84Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, t84 t84Var) {
        t84Var.getClass();
        t84Var.k(audioAttributesImplApi21.a, 1);
        t84Var.j(audioAttributesImplApi21.b, 2);
    }
}
