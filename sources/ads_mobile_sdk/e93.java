package ads_mobile_sdk;

import android.util.DisplayMetrics;
import android.view.View;
import defpackage.bn4;
import defpackage.cw4;
import defpackage.dk4;
import defpackage.hw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e93 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;
    public final cw4 d;
    public final cw4 e;

    public e93(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3, cw4 cw4Var4, cw4 cw4Var5) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
        this.d = cw4Var4;
        this.e = cw4Var5;
    }

    @Override // defpackage.nv4
    public final Object get() {
        return new d93((dk4) this.a.get(), (bn4) this.b.get(), (DisplayMetrics) this.c.get(), (View) this.d.get(), (n33) this.e.get());
    }
}
