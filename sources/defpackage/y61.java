package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y61 extends z34 implements za4, bw1, qc3, r71 {
    public final z61 f;
    public final z61 g;
    public final Handler h;
    public final n71 i;
    public final /* synthetic */ z61 j;

    public y61(z61 z61Var) {
        this.j = z61Var;
        Handler handler = new Handler();
        this.i = new n71();
        this.f = z61Var;
        this.g = z61Var;
        this.h = handler;
    }

    @Override // defpackage.z34
    public final View G(int i) {
        return this.j.findViewById(i);
    }

    @Override // defpackage.z34
    public final boolean H() {
        Window window = this.j.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.r71
    public final void a() {
    }

    @Override // defpackage.bw1
    public final tv1 getLifecycle() {
        return this.j.v;
    }

    @Override // defpackage.qc3
    public final oc3 getSavedStateRegistry() {
        return (oc3) this.j.d.c;
    }

    @Override // defpackage.za4
    public final ya4 getViewModelStore() {
        return this.j.getViewModelStore();
    }
}
