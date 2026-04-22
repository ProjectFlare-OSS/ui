package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pg1 extends fx3 {
    public final /* synthetic */ tg1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ex g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg1(String str, tg1 tg1Var, int i, ex exVar, int i2, boolean z) {
        super(str, true);
        this.e = tg1Var;
        this.f = i;
        this.g = exVar;
        this.h = i2;
    }

    @Override // defpackage.fx3
    public final long a() {
        try {
            tx txVar = this.e.k;
            ex exVar = this.g;
            int i = this.h;
            txVar.getClass();
            exVar.skip(i);
            this.e.w.p(this.f, 9);
            synchronized (this.e) {
                this.e.y.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
