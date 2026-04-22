package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fz1 extends hz1 {
    public final String c;
    public final int d;

    public fz1(iz1 iz1Var, ez1 ez1Var, String str, int i) {
        super(iz1Var, ez1Var);
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.hz1
    public final void b(Intent intent, qy qyVar) {
        if (!um1.d(this.c, intent.getAction())) {
            super.b(intent, qyVar);
            return;
        }
        if (intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0) != this.d) {
            qyVar.q(this.a, 2);
        }
        qyVar.c();
    }
}
