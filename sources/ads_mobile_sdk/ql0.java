package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw4;
import defpackage.hw4;
import defpackage.rj2;
import defpackage.wx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ql0 implements hw4 {
    public final cw4 a;
    public final cw4 b;

    public ql0(cw4 cw4Var, cw4 cw4Var2) {
        this.a = cw4Var;
        this.b = cw4Var2;
    }

    @Override // defpackage.nv4
    public final Object get() {
        Context context = (Context) this.a.get();
        kt ktVar = (kt) this.b.get();
        context.getClass();
        ktVar.getClass();
        return defpackage.ju0.a(zm2.a, wx4.e(new defpackage.yx0(ktVar.c).plus(rj2.a()).plus(new l33())), new ol0(context));
    }
}
