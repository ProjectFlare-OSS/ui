package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nh2 extends q61 {
    public final /* synthetic */ oh2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh2(oh2 oh2Var, px pxVar) {
        super(pxVar);
        this.b = oh2Var;
    }

    @Override // defpackage.ap3
    public final long J(ex exVar, long j) throws IOException {
        try {
            exVar.getClass();
            return this.a.J(exVar, 8192L);
        } catch (IOException e) {
            this.b.d = e;
            throw e;
        }
    }
}
