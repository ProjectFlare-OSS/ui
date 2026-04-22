package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ij implements oj, DialogInterface.OnClickListener {
    public ab a;
    public jj b;
    public CharSequence c;
    public final /* synthetic */ AppCompatSpinner d;

    public ij(AppCompatSpinner appCompatSpinner) {
        this.d = appCompatSpinner;
    }

    @Override // defpackage.oj
    public final boolean a() {
        ab abVar = this.a;
        if (abVar != null) {
            return abVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.oj
    public final int b() {
        return 0;
    }

    @Override // defpackage.oj
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.oj
    public final void dismiss() {
        ab abVar = this.a;
        if (abVar != null) {
            abVar.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.oj
    public final CharSequence e() {
        return this.c;
    }

    @Override // defpackage.oj
    public final Drawable g() {
        return null;
    }

    @Override // defpackage.oj
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // defpackage.oj
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.oj
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.oj
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.oj
    public final void n(int i, int i2) {
        if (this.b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.d;
        y75 y75Var = new y75(appCompatSpinner.getPopupContext(), 1, (byte) 0);
        wa waVar = (wa) y75Var.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            waVar.d = charSequence;
        }
        jj jjVar = this.b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        waVar.r = jjVar;
        waVar.s = this;
        waVar.x = selectedItemPosition;
        waVar.w = true;
        ab abVarD = y75Var.d();
        this.a = abVarD;
        AlertController$RecycleListView alertController$RecycleListView = abVarD.g.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.a.show();
    }

    @Override // defpackage.oj
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AppCompatSpinner appCompatSpinner = this.d;
        appCompatSpinner.setSelection(i);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.oj
    public final void p(ListAdapter listAdapter) {
        this.b = (jj) listAdapter;
    }
}
