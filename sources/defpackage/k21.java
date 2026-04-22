package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k21 {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public int l;
    public int m;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = Integer.MIN_VALUE;
    public final ArrayList n = new ArrayList();

    public final int a() {
        return this.h - this.i;
    }

    public final void b(View view, int i, int i2, int i3, int i4) {
        j21 j21Var = (j21) view.getLayoutParams();
        this.a = Math.min(this.a, (view.getLeft() - j21Var.s()) - i);
        this.b = Math.min(this.b, (view.getTop() - j21Var.t()) - i2);
        this.c = Math.max(this.c, j21Var.y() + view.getRight() + i3);
        this.d = Math.max(this.d, j21Var.r() + view.getBottom() + i4);
    }
}
