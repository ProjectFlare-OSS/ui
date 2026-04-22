package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o15 extends c15 {
    public final /* synthetic */ int b;
    public final /* synthetic */ q15 c;

    public /* synthetic */ o15(int i, q15 q15Var) {
        this.b = i;
        this.c = q15Var;
    }

    @Override // defpackage.c15
    public void I(Status status) {
        switch (this.b) {
            case 0:
                ((p15) this.c).Y(status);
                break;
            default:
                super.I(status);
                break;
        }
    }

    @Override // defpackage.c15
    public void J(Status status) {
        switch (this.b) {
            case 1:
                ((p15) this.c).Y(status);
                break;
            default:
                super.J(status);
                break;
        }
    }
}
