package defpackage;

import ads_mobile_sdk.vn0;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx4 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ q81 b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fx4(nt1 nt1Var, int i) {
        this.a = i;
        this.b = (q81) nt1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        q81 q81Var = this.b;
        switch (i) {
            case 0:
                vn0.h(q81Var, obj);
                break;
            case 1:
                vn0.e(q81Var, obj);
                break;
            case 2:
                vn0.d(q81Var, obj);
                break;
            case 3:
                vn0.f(q81Var, obj);
                break;
            case 4:
                vn0.a(q81Var, obj);
                break;
            case 5:
                vn0.c(q81Var, obj);
                break;
            case 6:
                vn0.g(q81Var, obj);
                break;
            default:
                vn0.b(q81Var, obj);
                break;
        }
    }
}
