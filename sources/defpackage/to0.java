package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class to0 extends w61 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler V;
    public boolean e0;
    public Dialog g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final cd W = new cd(7, this);
    public final po0 X = new po0(this);
    public final qo0 Y = new qo0(this);
    public int Z = 0;
    public int a0 = 0;
    public boolean b0 = true;
    public boolean c0 = true;
    public int d0 = -1;
    public final ro0 f0 = new ro0(this);
    public boolean k0 = false;

    @Override // defpackage.w61
    public final void C() {
        this.C = true;
    }

    @Override // defpackage.w61
    public final void E(Context context) {
        Object obj;
        super.E(context);
        wb2 wb2Var = this.P;
        wb2Var.getClass();
        wb2.a("observeForever");
        ro0 ro0Var = this.f0;
        ty1 ty1Var = new ty1(wb2Var, ro0Var);
        zb3 zb3Var = wb2Var.b;
        wb3 wb3VarA = zb3Var.a(ro0Var);
        if (wb3VarA != null) {
            obj = wb3VarA.b;
        } else {
            wb3 wb3Var = new wb3(ro0Var, ty1Var);
            zb3Var.d++;
            wb3 wb3Var2 = zb3Var.b;
            if (wb3Var2 == null) {
                zb3Var.a = wb3Var;
                zb3Var.b = wb3Var;
            } else {
                wb3Var2.c = wb3Var;
                wb3Var.d = wb3Var2;
                zb3Var.b = wb3Var;
            }
            obj = null;
        }
        vy1 vy1Var = (vy1) obj;
        if (vy1Var instanceof uy1) {
            xw.l("Cannot add the same observer with different lifecycles");
            return;
        }
        if (vy1Var == null) {
            ty1Var.a(true);
        }
        if (this.j0) {
            return;
        }
        this.i0 = false;
    }

    @Override // defpackage.w61
    public void F(Bundle bundle) {
        super.F(bundle);
        this.V = new Handler();
        this.c0 = this.w == 0;
        if (bundle != null) {
            this.Z = bundle.getInt("android:style", 0);
            this.a0 = bundle.getInt("android:theme", 0);
            this.b0 = bundle.getBoolean("android:cancelable", true);
            this.c0 = bundle.getBoolean("android:showsDialog", this.c0);
            this.d0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.w61
    public final void I() {
        this.C = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            this.h0 = true;
            dialog.setOnDismissListener(null);
            this.g0.dismiss();
            if (!this.i0) {
                onDismiss(this.g0);
            }
            this.g0 = null;
            this.k0 = false;
        }
    }

    @Override // defpackage.w61
    public final void J() {
        this.C = true;
        if (!this.j0 && !this.i0) {
            this.i0 = true;
        }
        this.P.i(this.f0);
    }

    @Override // defpackage.w61
    public final LayoutInflater K(Bundle bundle) {
        LayoutInflater layoutInflaterK = super.K(bundle);
        boolean z = this.c0;
        if (z && !this.e0) {
            if (z && !this.k0) {
                try {
                    this.e0 = true;
                    Dialog dialogE0 = e0(bundle);
                    this.g0 = dialogE0;
                    if (this.c0) {
                        f0(dialogE0, this.Z);
                        Context contextQ = q();
                        if (contextQ != null) {
                            this.g0.setOwnerActivity((Activity) contextQ);
                        }
                        this.g0.setCancelable(this.b0);
                        this.g0.setOnCancelListener(this.X);
                        this.g0.setOnDismissListener(this.Y);
                        this.k0 = true;
                    } else {
                        this.g0 = null;
                    }
                    this.e0 = false;
                } catch (Throwable th) {
                    this.e0 = false;
                    throw th;
                }
            }
            if (m71.H(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.g0;
            if (dialog != null) {
                return layoutInflaterK.cloneInContext(dialog.getContext());
            }
        } else if (m71.H(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.c0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterK;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterK;
    }

    @Override // defpackage.w61
    public void P(Bundle bundle) {
        Dialog dialog = this.g0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.Z;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.a0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.b0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.c0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.d0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.w61
    public void Q() {
        this.C = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            this.h0 = false;
            dialog.show();
            View decorView = this.g0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.w61
    public final void R() {
        this.C = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.w61
    public final void T(Bundle bundle) {
        Bundle bundle2;
        this.C = true;
        if (this.g0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.g0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.w61
    public final void U(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.U(layoutInflater, viewGroup, bundle);
        if (this.E != null || this.g0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.g0.onRestoreInstanceState(bundle2);
    }

    public final void c0(boolean z, boolean z2) {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        this.j0 = false;
        Dialog dialog = this.g0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.g0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.V.getLooper()) {
                    onDismiss(this.g0);
                } else {
                    this.V.post(this.W);
                }
            }
        }
        this.h0 = true;
        if (this.d0 >= 0) {
            m71 m71VarT = t();
            int i = this.d0;
            if (i < 0) {
                xw.l(pk4.k(i, "Bad id: "));
                return;
            } else {
                m71VarT.w(new l71(m71VarT, i), z);
                this.d0 = -1;
                return;
            }
        }
        rp rpVar = new rp(t());
        rpVar.p = true;
        rpVar.i(this);
        if (z) {
            rpVar.d(true);
        } else {
            rpVar.d(false);
        }
    }

    public int d0() {
        return this.a0;
    }

    public Dialog e0(Bundle bundle) {
        if (m71.H(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new r80(W(), d0());
    }

    public void f0(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void g0(m71 m71Var, String str) {
        this.i0 = false;
        this.j0 = true;
        m71Var.getClass();
        rp rpVar = new rp(m71Var);
        rpVar.p = true;
        rpVar.f(0, this, str, 1);
        rpVar.d(false);
    }

    @Override // defpackage.w61
    public final z34 l() {
        return new so0(this, new t61(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.h0) {
            return;
        }
        if (m71.H(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        c0(true, true);
    }
}
