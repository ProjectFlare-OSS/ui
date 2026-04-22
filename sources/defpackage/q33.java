package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class q33 extends d3 {
    public final RecyclerView d;
    public final p33 e;

    public q33(RecyclerView recyclerView) {
        this.d = recyclerView;
        d3 d3VarJ = j();
        if (d3VarJ == null || !(d3VarJ instanceof p33)) {
            this.e = new p33(this);
        } else {
            this.e = (p33) d3VarJ;
        }
    }

    @Override // defpackage.d3
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.d.Q()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().f0(accessibilityEvent);
        }
    }

    @Override // defpackage.d3
    public final void d(View view, v3 v3Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, v3Var.a);
        RecyclerView recyclerView = this.d;
        if (recyclerView.Q() || recyclerView.getLayoutManager() == null) {
            return;
        }
        a layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        layoutManager.g0(recyclerView2.c, recyclerView2.i0, v3Var);
    }

    @Override // defpackage.d3
    public final boolean g(View view, int i, Bundle bundle) {
        if (super.g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView.Q() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().u0(i, bundle);
    }

    public d3 j() {
        return this.e;
    }
}
