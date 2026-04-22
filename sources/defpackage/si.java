package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class si extends r80 implements xh {
    public qi e;
    public final ri f;

    /* JADX WARN: Type inference failed for: r2v2, types: [ri] */
    public si(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.f = new lr1() { // from class: ri
            @Override // defpackage.lr1
            public final boolean d(KeyEvent keyEvent) {
                return this.a.e(keyEvent);
            }
        };
        ei eiVarD = d();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((qi) eiVarD).S = i;
        eiVarD.d();
    }

    @Override // defpackage.r80, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        qi qiVar = (qi) d();
        qiVar.v();
        ((ViewGroup) qiVar.z.findViewById(android.R.id.content)).addView(view, layoutParams);
        qiVar.m.a(qiVar.l.getCallback());
    }

    public final ei d() {
        if (this.e == null) {
            di diVar = ei.a;
            this.e = new qi(getContext(), getWindow(), this, this);
        }
        return this.e;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return ow.m(this.f, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        qi qiVar = (qi) d();
        qiVar.v();
        return qiVar.l.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        qi qiVar = (qi) d();
        if (qiVar.n != null) {
            qiVar.z();
            qiVar.n.getClass();
            qiVar.A(0);
        }
    }

    @Override // defpackage.r80, android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().a();
        super.onCreate(bundle);
        d().d();
    }

    @Override // defpackage.r80, android.app.Dialog
    public final void onStop() {
        super.onStop();
        qi qiVar = (qi) d();
        qiVar.z();
        ud4 ud4Var = qiVar.n;
        if (ud4Var != null) {
            ud4Var.t = false;
            nb4 nb4Var = ud4Var.s;
            if (nb4Var != null) {
                nb4Var.a();
            }
        }
    }

    @Override // defpackage.r80, android.app.Dialog
    public void setContentView(int i) {
        c();
        d().h(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        d().k(getContext().getString(i));
    }

    @Override // defpackage.r80, android.app.Dialog
    public void setContentView(View view) {
        c();
        d().i(view);
    }

    @Override // defpackage.r80, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        d().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().k(charSequence);
    }
}
