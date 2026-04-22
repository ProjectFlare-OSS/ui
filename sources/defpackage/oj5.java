package defpackage;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oj5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aw5 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ dk5 d;

    public /* synthetic */ oj5(dk5 dk5Var, aw5 aw5Var, Bundle bundle, int i) {
        this.a = i;
        this.b = aw5Var;
        this.c = bundle;
        this.d = dk5Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i = this.a;
        Bundle bundle = this.c;
        aw5 aw5Var = this.b;
        dk5 dk5Var = this.d;
        switch (i) {
            case 0:
                dk5Var.a.B();
                break;
            default:
                dk5Var.a.B();
                break;
        }
        return dk5Var.a.c0(bundle, aw5Var);
    }
}
