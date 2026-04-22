package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class og1 implements o81 {
    public final wg1 a;
    public final /* synthetic */ tg1 b;

    public og1(tg1 tg1Var, wg1 wg1Var) {
        this.b = tg1Var;
        this.a = wg1Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        tg1 tg1Var = this.b;
        wg1 wg1Var = this.a;
        try {
        } catch (IOException e) {
            tg1Var.b(2, 2, e);
        } catch (Throwable th) {
            tg1Var.b(3, 3, null);
            k74.c(wg1Var);
            throw th;
        }
        if (!wg1Var.b(true, this)) {
            throw new IOException("Required SETTINGS preface not received");
        }
        while (wg1Var.b(false, this)) {
        }
        tg1Var.b(1, 9, null);
        k74.c(wg1Var);
        return y44.a;
    }
}
