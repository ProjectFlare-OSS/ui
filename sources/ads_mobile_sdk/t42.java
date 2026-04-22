package ads_mobile_sdk;

import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t42 implements yi4 {
    public final yi4 a;
    public String b;

    public t42(h1 h1Var, yi4 yi4Var) {
        h1Var.getClass();
        yi4Var.getClass();
        this.a = yi4Var;
        tz0 tz0Var = h1Var.H;
        this.b = tz0Var != null ? tz0Var.d : null;
    }

    @Override // defpackage.yi4
    public final yi4 a() {
        return this.a.a();
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return this.a.b();
    }

    @Override // defpackage.yi4
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.yi4
    public final String d() {
        return this.b;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        return this.a.a(bs0Var, map, ee0Var);
    }

    @Override // defpackage.yi4
    public final void a(String str) {
        str.getClass();
        this.b = str;
    }
}
