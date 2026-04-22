package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ng1 extends fx3 {
    public final /* synthetic */ int e;
    public final /* synthetic */ tg1 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng1(String str, tg1 tg1Var, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = tg1Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.fx3
    public final long a() {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                tg1 tg1Var = this.f;
                try {
                    tg1Var.w.n(this.g, this.h, true);
                    break;
                } catch (IOException e) {
                    tg1Var.b(2, 2, e);
                }
                return -1L;
            case 1:
                tx txVar = this.f.k;
                int i3 = this.h;
                txVar.getClass();
                if (i3 == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.y.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                tg1 tg1Var2 = this.f;
                try {
                    i = this.g;
                    i2 = this.h;
                } catch (IOException e2) {
                    tg1Var2.b(2, 2, e2);
                }
                if (i2 == 0) {
                    throw null;
                }
                tg1Var2.w.p(i, i2);
                return -1L;
        }
    }
}
