package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.Status;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xv extends i93 {
    public final ps3 l0;
    public final String m0;
    public final jg n0;

    public xv(ps3 ps3Var, String str) {
        this.l0 = ps3Var;
        this.m0 = str;
        this.n0 = as4.l(this, x33.a(ws3.class), new wv(this, 0), new wv(this, 1));
    }

    @Override // defpackage.w61
    public final void D(int i, int i2, Intent intent) {
        xb1 xb1Var;
        GoogleSignInAccount googleSignInAccount;
        super.D(i, i2, intent);
        if (i == 1) {
            ve veVar = r15.a;
            GoogleSignInAccount googleSignInAccount2 = null;
            Status status = Status.l;
            if (intent == null) {
                xb1Var = new xb1(null, status);
            } else {
                Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
                GoogleSignInAccount googleSignInAccount3 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                if (googleSignInAccount3 == null) {
                    if (status2 != null) {
                        status = status2;
                    }
                    xb1Var = new xb1(null, status);
                } else {
                    xb1Var = new xb1(googleSignInAccount3, Status.j);
                }
            }
            Status status3 = xb1Var.a;
            try {
                googleSignInAccount2 = (GoogleSignInAccount) ((status3.f > 0 || (googleSignInAccount = xb1Var.b) == null) ? wx4.z(jw.n(status3)) : wx4.A(googleSignInAccount)).l();
            } catch (Exception unused) {
            }
            if (googleSignInAccount2 != null) {
                ps3 ps3Var = this.l0;
                ps3Var.getClass();
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) ps3Var.b;
                styleCreatorActivity.A().f().j(googleSignInAccount2);
                h0();
                styleCreatorActivity.E(googleSignInAccount2, new o4(18, styleCreatorActivity, (String) ps3Var.c));
            }
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        if (bundle == null) {
            return (LinearLayout) jo2.i(layoutInflater.inflate(R.layout.style_creator_sheet_sign_in_, viewGroup, false)).c;
        }
        h0();
        return null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        jo2 jo2VarI = jo2.i(view);
        ((AppCompatTextView) jo2VarI.d).setText(this.m0);
        ((SignInButton) jo2VarI.b).setOnClickListener(new vv(0, this));
    }

    public xv() {
        this(null, null);
        if (z()) {
            h0();
        }
    }
}
