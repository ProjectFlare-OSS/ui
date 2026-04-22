package defpackage;

import ads_mobile_sdk.dy2;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class il4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ dy2 b;

    public /* synthetic */ il4(dy2 dy2Var, int i) {
        this.a = i;
        this.b = dy2Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        dy2 dy2Var = this.b;
        switch (i) {
            case 0:
                return dy2Var.d();
            default:
                return dy2Var.e();
        }
    }
}
