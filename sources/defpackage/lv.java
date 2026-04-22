package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lv extends iv {
    public final /* synthetic */ nv a;

    public lv(nv nvVar) {
        this.a = nvVar;
    }

    @Override // defpackage.iv
    public final void b(View view) {
    }

    @Override // defpackage.iv
    public final void c(View view, int i) {
        if (i == 5) {
            this.a.cancel();
        }
    }
}
