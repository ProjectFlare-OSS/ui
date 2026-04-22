package defpackage;

import ads_mobile_sdk.b92;
import ads_mobile_sdk.lx2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq4 implements dm {
    public final /* synthetic */ int a;
    public final /* synthetic */ lx2 b;
    public final /* synthetic */ b92 c;

    public /* synthetic */ tq4(lx2 lx2Var, b92 b92Var, int i) {
        this.a = i;
        this.b = lx2Var;
        this.c = b92Var;
    }

    @Override // defpackage.dm
    public final my1 apply(Object obj) {
        int i = this.a;
        b92 b92Var = this.c;
        lx2 lx2Var = this.b;
        switch (i) {
            case 0:
                return lx2Var.a(b92Var, (Void) obj);
            default:
                return lx2Var.a(b92Var, (List) obj);
        }
    }
}
