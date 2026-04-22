package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yn3 extends c33 {
    public boolean a = false;
    public final /* synthetic */ ib4 b;

    public yn3(ib4 ib4Var) {
        this.b = ib4Var;
    }

    @Override // defpackage.c33
    public final void a(int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.g();
        }
    }

    @Override // defpackage.c33
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
