package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oz extends d55 {
    public final Typeface i;
    public final nz j;
    public boolean k;

    public oz(nz nzVar, Typeface typeface) {
        this.i = typeface;
        this.j = nzVar;
    }

    @Override // defpackage.d55
    public final void A(Typeface typeface, boolean z) {
        if (this.k) {
            return;
        }
        this.j.d(typeface);
    }

    @Override // defpackage.d55
    public final void z(int i) {
        if (this.k) {
            return;
        }
        this.j.d(this.i);
    }
}
