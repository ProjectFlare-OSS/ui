package ads_mobile_sdk;

import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m52 implements yi4 {
    public final h1 a;
    public final yi4 b;

    public m52(h1 h1Var, yi4 yi4Var) {
        h1Var.getClass();
        yi4Var.getClass();
        this.a = h1Var;
        this.b = yi4Var;
    }

    @Override // defpackage.yi4
    public final void a(String str) {
        str.getClass();
        this.b.a(str);
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return this.b.b();
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return this.b.c();
    }

    @Override // defpackage.yi4
    public final String d() {
        tz0 tz0Var = this.a.H;
        if (tz0Var != null) {
            return tz0Var.d;
        }
        return null;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        return this.b.a(bs0Var, map, ee0Var);
    }

    @Override // defpackage.yi4
    public final yi4 a() {
        return this.b.a();
    }
}
