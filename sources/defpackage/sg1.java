package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sg1 extends fx3 {
    public final /* synthetic */ tg1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg1(String str, tg1 tg1Var, int i, long j) {
        super(str, true);
        this.e = tg1Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.fx3
    public final long a() {
        tg1 tg1Var = this.e;
        try {
            tg1Var.w.q(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            tg1Var.b(2, 2, e);
            return -1L;
        }
    }
}
