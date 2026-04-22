package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c95 implements go5 {
    public final /* synthetic */ gc5 a;

    public c95(gc5 gc5Var) {
        this.a = gc5Var;
    }

    @Override // defpackage.go5
    public final void a(String str, String str2, Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.c(new kb5(gc5Var, null, str, str2, bundle, true, true));
    }

    @Override // defpackage.go5
    public final String b() {
        a85 a85Var = new a85();
        gc5 gc5Var = this.a;
        gc5Var.c(new oa5(gc5Var, a85Var, 3));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    @Override // defpackage.go5
    public final String c() {
        a85 a85Var = new a85();
        gc5 gc5Var = this.a;
        gc5Var.c(new oa5(gc5Var, a85Var, 4));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    @Override // defpackage.go5
    public final void d(Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.c(new x95(gc5Var, bundle));
    }

    @Override // defpackage.go5
    public final void e(String str) {
        gc5 gc5Var = this.a;
        gc5Var.c(new fa5(gc5Var, str, 1));
    }

    @Override // defpackage.go5
    public final void f(String str) {
        gc5 gc5Var = this.a;
        gc5Var.c(new fa5(gc5Var, str, 0));
    }

    @Override // defpackage.go5
    public final long g() {
        return this.a.g();
    }

    @Override // defpackage.go5
    public final void h(String str, String str2, Bundle bundle) {
        gc5 gc5Var = this.a;
        gc5Var.c(new w95(gc5Var, str, str2, bundle));
    }

    @Override // defpackage.go5
    public final List i(String str, String str2) {
        return this.a.f(str, str2);
    }

    @Override // defpackage.go5
    public final int j(String str) {
        return this.a.b(str);
    }

    @Override // defpackage.go5
    public final String k() {
        a85 a85Var = new a85();
        gc5 gc5Var = this.a;
        gc5Var.c(new oa5(gc5Var, a85Var, 1));
        return (String) a85.G(a85Var.F(50L), String.class);
    }

    @Override // defpackage.go5
    public final String l() {
        a85 a85Var = new a85();
        gc5 gc5Var = this.a;
        gc5Var.c(new oa5(gc5Var, a85Var, 0));
        return (String) a85.G(a85Var.F(500L), String.class);
    }

    @Override // defpackage.go5
    public final Map m(String str, String str2, boolean z) {
        return this.a.a(str, str2, z);
    }
}
