package defpackage;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k00 implements MediaSessionManager.OnActiveSessionsChangedListener {
    public final /* synthetic */ m00 a;

    public /* synthetic */ k00(m00 m00Var) {
        this.a = m00Var;
    }

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public final void onActiveSessionsChanged(List list) {
        m00 m00Var = this.a;
        HashMap map = (HashMap) m00Var.f;
        HashMap map2 = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaController mediaController = (MediaController) it.next();
                MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
                if (playbackInfo != null && playbackInfo.getPlaybackType() == 2) {
                    MediaSession.Token sessionToken = mediaController.getSessionToken();
                    sessionToken.getClass();
                    if (!map.containsKey(sessionToken)) {
                        l00 l00Var = new l00(m00Var, mediaController);
                        map2.put(sessionToken, l00Var);
                        mediaController.registerCallback(l00Var);
                    }
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            MediaSession.Token token = (MediaSession.Token) entry.getKey();
            l00 l00Var2 = (l00) entry.getValue();
            if (!map2.containsKey(token)) {
                try {
                    MediaController mediaController2 = l00Var2.a;
                    if (mediaController2 != null) {
                        mediaController2.unregisterCallback(l00Var2);
                    }
                } catch (Exception e) {
                    nm4.n("VolumeStyles", "", e, e);
                }
            }
        }
        map.clear();
        map.putAll(map2);
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            l00 l00Var3 = (l00) ((Map.Entry) it2.next()).getValue();
            m00 m00Var2 = l00Var3.b;
            MediaController mediaController3 = l00Var3.a;
            PlaybackState playbackState = null;
            if (mediaController3 == null && um1.d((MediaController) m00Var2.g, mediaController3)) {
                m00.a(m00Var2, null);
            } else if (mediaController3 != null) {
                MediaController.PlaybackInfo playbackInfo2 = mediaController3.getPlaybackInfo();
                playbackInfo2.getClass();
                l00Var3.onAudioInfoChanged(playbackInfo2);
            }
            if (mediaController3 != null) {
                playbackState = mediaController3.getPlaybackState();
            }
            l00Var3.onPlaybackStateChanged(playbackState);
        }
    }
}
