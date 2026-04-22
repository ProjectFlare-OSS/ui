package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p33 extends d3 {
    public final q33 d;
    public final WeakHashMap e = new WeakHashMap();

    public p33(q33 q33Var) {
        this.d = q33Var;
    }

    @Override // defpackage.d3
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        d3 d3Var = (d3) this.e.get(view);
        return d3Var != null ? d3Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.d3
    public final ye2 b(View view) {
        d3 d3Var = (d3) this.e.get(view);
        return d3Var != null ? d3Var.b(view) : super.b(view);
    }

    @Override // defpackage.d3
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            d3Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.d3
    public final void d(View view, v3 v3Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v3Var.a;
        q33 q33Var = this.d;
        RecyclerView recyclerView = q33Var.d;
        RecyclerView recyclerView2 = q33Var.d;
        boolean zQ = recyclerView.Q();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (zQ || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().i0(view, v3Var);
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            d3Var.d(view, v3Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.d3
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            d3Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.d3
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        d3 d3Var = (d3) this.e.get(viewGroup);
        return d3Var != null ? d3Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.d3
    public final boolean g(View view, int i, Bundle bundle) {
        q33 q33Var = this.d;
        RecyclerView recyclerView = q33Var.d;
        RecyclerView recyclerView2 = q33Var.d;
        if (recyclerView.Q() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            if (d3Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        f33 f33Var = recyclerView2.getLayoutManager().b.c;
        return false;
    }

    @Override // defpackage.d3
    public final void h(View view, int i) {
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            d3Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.d3
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        d3 d3Var = (d3) this.e.get(view);
        if (d3Var != null) {
            d3Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
