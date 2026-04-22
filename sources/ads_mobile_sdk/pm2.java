package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.hw4;
import defpackage.ns4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public pm2(cw4 cw4Var, cw4 cw4Var2, e41 e41Var) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = e41Var;
    }

    @Override // defpackage.nv4
    public final Object get() {
        ns4 ns4Var = ((j5) this.c.get()).w() ? (ns4) jf0.a(this.a).get() : (ns4) jf0.a(this.b).get();
        defpackage.cf1.h(ns4Var);
        return ns4Var;
    }
}
