package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rd5 extends k25 {
    public final /* synthetic */ ir g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd5(ir irVar, int i, Bundle bundle) {
        super(irVar, i, bundle);
        this.g = irVar;
    }

    @Override // defpackage.k25
    public final boolean a() {
        this.g.zzc.a(pb0.k);
        return true;
    }

    @Override // defpackage.k25
    public final void b(pb0 pb0Var) {
        ir irVar = this.g;
        if (irVar.enableLocalFallback() && irVar.zzg()) {
            irVar.zzf(16);
        } else {
            irVar.zzc.a(pb0Var);
            irVar.onConnectionFailed(pb0Var);
        }
    }
}
