package ads_mobile_sdk;

import android.net.Uri;
import defpackage.is3;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class er0 {
    public static final Set a = defpackage.bm.q0(new String[]{".mp4", ".webm", ".mkv", ".3gp", ".m4v", ".ts", ".flv", ".ogv", ".avi", ".mov", ".qt", ".wmv", ".mp3", ".aac", ".wav", ".flac", ".ogg", ".m4a", ".mid", ".xmf", ".mxmf", ".rtttl", ".rtx", ".ota", ".imy"});

    public static final boolean a(Uri uri) {
        uri.getClass();
        String path = uri.getPath();
        if (path == null) {
            return false;
        }
        Set set = a;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (is3.F(path, (String) it.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }
}
