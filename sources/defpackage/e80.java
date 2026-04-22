package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e80 implements o81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n80 b;

    public /* synthetic */ e80(n80 n80Var, int i) {
        this.a = i;
        this.b = n80Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.a;
        int i2 = 0;
        n80 n80Var = this.b;
        switch (i) {
            case 0:
                n80Var.reportFullyDrawn();
                return y44.a;
            case 1:
                return new n81(n80Var.f, new e80(n80Var, i2));
            case 2:
                hp0 hp0Var = new hp0();
                n80Var.j().b().c.e(hp0Var);
                return hp0Var;
            case 3:
                return new rc3(n80Var.getApplication(), n80Var, n80Var.getIntent() != null ? n80Var.getIntent().getExtras() : null);
            default:
                ii2 ii2Var = new ii2(new d80(n80Var, 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (um1.d(Looper.myLooper(), Looper.getMainLooper())) {
                        n80Var.a.a(new f80(ii2Var, n80Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new ma(5, n80Var, ii2Var));
                    }
                }
                return ii2Var;
        }
    }
}
