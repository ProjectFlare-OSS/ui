package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.c72;
import defpackage.n73;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends n73 {
    @Override // defpackage.n73
    public final void a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = c72.a(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
