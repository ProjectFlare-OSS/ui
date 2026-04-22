package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z35 implements zx5 {
    public final /* synthetic */ int a;
    public final ml1 b;

    public /* synthetic */ z35(ml1 ml1Var, int i) {
        this.a = i;
        this.b = ml1Var;
    }

    @Override // defpackage.ay5
    public final Object g() {
        int i = this.a;
        ml1 ml1Var = this.b;
        switch (i) {
            case 0:
                return new y35((Application) ml1Var.a);
            default:
                return new z75((Application) ml1Var.a);
        }
    }
}
