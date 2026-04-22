package androidx.media;

import android.media.AudioAttributes;
import defpackage.t84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(t84 t84Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) t84Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = t84Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, t84 t84Var) {
        t84Var.getClass();
        t84Var.k(audioAttributesImplApi26.a, 1);
        t84Var.j(audioAttributesImplApi26.b, 2);
    }
}
