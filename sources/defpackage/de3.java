package defpackage;

import android.media.projection.MediaProjection;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class de3 extends MediaProjection.Callback {
    public final /* synthetic */ q7 a;

    public de3(q7 q7Var) {
        this.a = q7Var;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        this.a.m();
    }
}
