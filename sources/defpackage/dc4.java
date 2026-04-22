package defpackage;

import android.media.AudioManager$AudioPlaybackCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc4 extends AudioManager$AudioPlaybackCallback {
    public final /* synthetic */ fc4 a;

    public dc4(fc4 fc4Var) {
        this.a = fc4Var;
    }

    public final void onPlaybackConfigChanged(List list) {
        list.getClass();
        int size = list.size();
        fc4 fc4Var = this.a;
        if (size == 0) {
            fc4Var.a(-1);
        } else {
            fc4Var.a(ee3.e(list.get(0)).getAudioAttributes().getVolumeControlStream());
        }
    }
}
