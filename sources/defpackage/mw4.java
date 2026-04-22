package defpackage;

import ads_mobile_sdk.us2;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mw4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ us2 b;

    public /* synthetic */ mw4(us2 us2Var, int i) {
        this.a = i;
        this.b = us2Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        us2 us2Var = this.b;
        switch (i) {
            case 0:
                return us2Var.d();
            default:
                return us2Var.a();
        }
    }
}
