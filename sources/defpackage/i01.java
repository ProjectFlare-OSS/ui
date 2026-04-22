package defpackage;

import ads_mobile_sdk.ar0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i01 implements hg3 {
    public final /* synthetic */ int a;
    public final q81 b;
    public final Object c;

    public i01(r50 r50Var, ar0 ar0Var) {
        this.a = 0;
        ar0Var.getClass();
        this.c = r50Var;
        this.b = ar0Var;
    }

    @Override // defpackage.hg3
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new h01(this);
            case 1:
                return new na1(this);
            default:
                return new y14(this);
        }
    }

    public /* synthetic */ i01(Object obj, q81 q81Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = q81Var;
    }
}
