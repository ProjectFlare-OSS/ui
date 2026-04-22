package androidx.media;

import defpackage.t84;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(t84 t84Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = t84Var.f(0, 1);
        audioAttributesImplBase.b = t84Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = t84Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = t84Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, t84 t84Var) {
        t84Var.getClass();
        t84Var.j(audioAttributesImplBase.a, 1);
        t84Var.j(audioAttributesImplBase.b, 2);
        t84Var.j(audioAttributesImplBase.c, 3);
        t84Var.j(audioAttributesImplBase.d, 4);
    }
}
