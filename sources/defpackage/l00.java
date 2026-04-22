package defpackage;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l00 extends MediaController.Callback {
    public final MediaController a;
    public final /* synthetic */ m00 b;

    public l00(m00 m00Var, MediaController mediaController) {
        this.b = m00Var;
        this.a = mediaController;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        playbackInfo.getClass();
        int playbackType = playbackInfo.getPlaybackType();
        MediaController mediaController = this.a;
        m00 m00Var = this.b;
        if (playbackType != 2 && um1.d((MediaController) m00Var.g, mediaController)) {
            m00.a(m00Var, null);
            return;
        }
        if (um1.d((MediaController) m00Var.g, mediaController)) {
            Iterator it = ((CopyOnWriteArrayList) m00Var.c).iterator();
            while (it.hasNext()) {
                ((wn2) it.next()).a.g().e(new un2(playbackInfo.getCurrentVolume(), playbackInfo.getMaxVolume(), 1));
            }
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        MediaController mediaController = this.a;
        m00 m00Var = this.b;
        if (playbackState != null && playbackState.getState() == 3) {
            m00.a(m00Var, mediaController);
        } else if (um1.d((MediaController) m00Var.g, mediaController)) {
            m00.a(m00Var, null);
        }
    }
}
