package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qg1 extends fx3 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ tg1 f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg1(String str, tg1 tg1Var, int i, List list, boolean z) {
        super(str, true);
        this.f = tg1Var;
        this.g = i;
    }

    @Override // defpackage.fx3
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.k.getClass();
                try {
                    this.f.w.p(this.g, 9);
                    synchronized (this.f) {
                        this.f.y.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.k.getClass();
                try {
                    this.f.w.p(this.g, 9);
                    synchronized (this.f) {
                        this.f.y.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg1(String str, tg1 tg1Var, int i, List list) {
        super(str, true);
        this.f = tg1Var;
        this.g = i;
    }
}
