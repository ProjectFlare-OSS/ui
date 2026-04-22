package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fb4 extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb4(ViewPager2 viewPager2) {
        super(false);
        this.E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean A0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(k33 k33Var, int[] iArr) {
        ViewPager2 viewPager2 = this.E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.Q0(k33Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void g0(f33 f33Var, k33 k33Var, v3 v3Var) {
        super.g0(f33Var, k33Var, v3Var);
        this.E.t.getClass();
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(f33 f33Var, k33 k33Var, View view, v3 v3Var) {
        int iR;
        int iR2;
        ViewPager2 viewPager2 = (ViewPager2) this.E.t.e;
        if (viewPager2.getOrientation() == 1) {
            viewPager2.g.getClass();
            iR = a.R(view);
        } else {
            iR = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            viewPager2.g.getClass();
            iR2 = a.R(view);
        } else {
            iR2 = 0;
        }
        v3Var.k(u3.b(false, iR, 1, iR2, 1));
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean v0(f33 f33Var, k33 k33Var, int i, Bundle bundle) {
        this.E.t.getClass();
        return super.v0(f33Var, k33Var, i, bundle);
    }
}
