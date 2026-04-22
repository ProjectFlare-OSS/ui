package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cs5 extends vd5 {
    public i43 d;
    public boolean e;
    public final c65 f;
    public final zr5 g;
    public final ol5 h;

    public cs5(ji5 ji5Var) {
        super(ji5Var);
        this.e = true;
        this.f = new c65(5, this);
        this.g = new zr5(this);
        this.h = new ol5(this);
    }

    @Override // defpackage.vd5
    public final boolean s() {
        return false;
    }

    public final void t() {
        p();
        if (this.d == null) {
            this.d = new i43(Looper.getMainLooper(), 3);
        }
    }
}
