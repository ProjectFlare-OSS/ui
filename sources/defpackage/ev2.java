package defpackage;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.preference.DialogPreference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ev2 extends to0 implements DialogInterface.OnClickListener {
    public DialogPreference l0;
    public CharSequence m0;
    public CharSequence n0;
    public CharSequence o0;
    public CharSequence p0;
    public int q0;
    public BitmapDrawable r0;
    public int s0;

    @Override // defpackage.to0, defpackage.w61
    public void F(Bundle bundle) {
        super.F(bundle);
        w61 w61VarW = w(true);
        if (!(w61VarW instanceof gv2)) {
            xw.p("Target fragment must implement TargetFragment interface");
            return;
        }
        gv2 gv2Var = (gv2) w61VarW;
        Bundle bundle2 = this.f;
        if (bundle2 == null) {
            zz0.h(this, " does not have any arguments.", "Fragment ");
            return;
        }
        String string = bundle2.getString("key");
        if (bundle != null) {
            this.m0 = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.n0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.o0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.p0 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.q0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.r0 = new BitmapDrawable(u(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) gv2Var.c0(string);
        this.l0 = dialogPreference;
        this.m0 = dialogPreference.M;
        this.n0 = dialogPreference.P;
        this.o0 = dialogPreference.Q;
        this.p0 = dialogPreference.N;
        this.q0 = dialogPreference.R;
        Drawable drawable = dialogPreference.O;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.r0 = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.r0 = new BitmapDrawable(u(), bitmapCreateBitmap);
    }

    @Override // defpackage.to0, defpackage.w61
    public void P(Bundle bundle) {
        super.P(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.m0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.n0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.o0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.p0);
        bundle.putInt("PreferenceDialogFragment.layout", this.q0);
        BitmapDrawable bitmapDrawable = this.r0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // defpackage.to0
    public final Dialog e0(Bundle bundle) {
        this.s0 = -2;
        y75 y75Var = new y75(W(), 1, (byte) 0);
        CharSequence charSequence = this.m0;
        wa waVar = (wa) y75Var.c;
        waVar.d = charSequence;
        waVar.c = this.r0;
        y75Var.m(this.n0, this);
        waVar.i = this.o0;
        waVar.j = this;
        W();
        int i = this.q0;
        View viewInflate = i != 0 ? r().inflate(i, (ViewGroup) null) : null;
        if (viewInflate != null) {
            i0(viewInflate);
            waVar.t = viewInflate;
        } else {
            waVar.f = this.p0;
        }
        k0(y75Var);
        ab abVarD = y75Var.d();
        if (this instanceof lu0) {
            Window window = abVarD.getWindow();
            if (Build.VERSION.SDK_INT >= 30) {
                dv2.a(window);
                return abVarD;
            }
            lu0 lu0Var = (lu0) this;
            lu0Var.w0 = SystemClock.currentThreadTimeMillis();
            lu0Var.l0();
        }
        return abVarD;
    }

    public final DialogPreference h0() {
        if (this.l0 == null) {
            Bundle bundle = this.f;
            if (bundle == null) {
                zz0.h(this, " does not have any arguments.", "Fragment ");
                return null;
            }
            this.l0 = (DialogPreference) ((gv2) w(true)).c0(bundle.getString("key"));
        }
        return this.l0;
    }

    public void i0(View view) {
        int i;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.p0;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    public abstract void j0(boolean z);

    public void k0(y75 y75Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.s0 = i;
    }

    @Override // defpackage.to0, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        j0(this.s0 == -1);
    }
}
