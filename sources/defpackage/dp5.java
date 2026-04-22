package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dp5 implements zx5 {
    public final /* synthetic */ int a;
    public final ml1 b;
    public final yx5 c;

    public /* synthetic */ dp5(ml1 ml1Var, yx5 yx5Var, int i) {
        this.a = i;
        this.b = ml1Var;
        this.c = yx5Var;
    }

    public ol5 a() {
        return new ol5((Application) this.b.a, (j45) this.c.g(), false);
    }

    @Override // defpackage.ay5
    public final Object g() {
        switch (this.a) {
            case 0:
                return new qn5((Application) this.b.a, (y35) this.c.g());
            default:
                return a();
        }
    }
}
