package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z61 extends n80 {
    public boolean w;
    public boolean x;
    public final te2 u = new te2(22, new y61(this));
    public final dw1 v = new dw1(this);
    public boolean y = true;

    public z61() {
        ((oc3) this.d.c).c("android:support:lifecycle", new h80(2, this));
        final int i = 0;
        this.j.add(new ld0(this) { // from class: x61
            public final /* synthetic */ z61 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i2 = i;
                z61 z61Var = this.b;
                switch (i2) {
                    case 0:
                        z61Var.u.u();
                        break;
                    default:
                        z61Var.u.u();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.l.add(new ld0(this) { // from class: x61
            public final /* synthetic */ z61 b;

            {
                this.b = this;
            }

            @Override // defpackage.ld0
            public final void accept(Object obj) {
                int i22 = i2;
                z61 z61Var = this.b;
                switch (i22) {
                    case 0:
                        z61Var.u.u();
                        break;
                    default:
                        z61Var.u.u();
                        break;
                }
            }
        });
        f(new i80(this, 1));
    }

    public static boolean n(m71 m71Var) {
        boolean zN = false;
        for (w61 w61Var : m71Var.c.z()) {
            if (w61Var != null) {
                y61 y61Var = w61Var.s;
                if ((y61Var == null ? null : y61Var.j) != null) {
                    zN |= n(w61Var.p());
                }
                b81 b81Var = w61Var.O;
                sv1 sv1Var = sv1.c;
                sv1 sv1Var2 = sv1.d;
                if (b81Var != null) {
                    b81Var.b();
                    if (b81Var.c.d.compareTo(sv1Var2) >= 0) {
                        dw1 dw1Var = w61Var.O.c;
                        dw1Var.d("setCurrentState");
                        dw1Var.f(sv1Var);
                        zN = true;
                    }
                }
                if (w61Var.N.d.compareTo(sv1Var2) >= 0) {
                    dw1 dw1Var2 = w61Var.N;
                    dw1Var2.d("setCurrentState");
                    dw1Var2.f(sv1Var);
                    zN = true;
                }
            }
        }
        return zN;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z61.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final n71 m() {
        return ((y61) this.u.b).i;
    }

    @Override // defpackage.n80, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.u.u();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.n80, defpackage.m80, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.v.e(rv1.ON_CREATE);
        n71 n71Var = ((y61) this.u.b).i;
        n71Var.E = false;
        n71Var.F = false;
        n71Var.L.g = false;
        n71Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((y61) this.u.b).i.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((y61) this.u.b).i.k();
        this.v.e(rv1.ON_DESTROY);
    }

    @Override // defpackage.n80, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((y61) this.u.b).i.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.x = false;
        ((y61) this.u.b).i.t(5);
        this.v.e(rv1.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.v.e(rv1.ON_RESUME);
        n71 n71Var = ((y61) this.u.b).i;
        n71Var.E = false;
        n71Var.F = false;
        n71Var.L.g = false;
        n71Var.t(7);
    }

    @Override // defpackage.n80, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.u.u();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        te2 te2Var = this.u;
        te2Var.u();
        super.onResume();
        this.x = true;
        ((y61) te2Var.b).i.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        te2 te2Var = this.u;
        te2Var.u();
        y61 y61Var = (y61) te2Var.b;
        super.onStart();
        this.y = false;
        if (!this.w) {
            this.w = true;
            n71 n71Var = y61Var.i;
            n71Var.E = false;
            n71Var.F = false;
            n71Var.L.g = false;
            n71Var.t(4);
        }
        y61Var.i.y(true);
        this.v.e(rv1.ON_START);
        n71 n71Var2 = y61Var.i;
        n71Var2.E = false;
        n71Var2.F = false;
        n71Var2.L.g = false;
        n71Var2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.u.u();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.y = true;
        while (n(m())) {
        }
        n71 n71Var = ((y61) this.u.b).i;
        n71Var.F = true;
        n71Var.L.g = true;
        n71Var.t(4);
        this.v.e(rv1.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((y61) this.u.b).i.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }
}
