package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.outputchooser.OpOutputChooserLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelAndroid;
import com.tombayley.volumepanel.service.ui.panels.PanelColorOs6;
import com.tombayley.volumepanel.service.ui.panels.PanelEMUI;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalAndroid;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalEmoji;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalIOSAlt;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalRubber;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalSmartisan;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.panels.PanelRealme;
import com.tombayley.volumepanel.service.ui.panels.PanelVivo;
import com.tombayley.volumepanel.service.ui.panels.PanelWindows10;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vv implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vv(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        Intent intentA;
        int i = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (i) {
            case 0:
                xv xvVar = (xv) obj;
                ub1 ub1Var = ((ws3) xvVar.n0.getValue()).m;
                if (ub1Var == null) {
                    um1.w("googleSignInClient");
                    throw null;
                }
                fh fhVar = ub1Var.d;
                Context context = ub1Var.a;
                int iG = ub1Var.g();
                int i2 = iG - 1;
                if (iG == 0) {
                    throw null;
                }
                if (i2 == 2) {
                    r15.a.d("getFallbackSignInIntent()", new Object[0]);
                    intentA = r15.a(context, (GoogleSignInOptions) fhVar);
                    intentA.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
                } else if (i2 != 3) {
                    r15.a.d("getNoImplementationSignInIntent()", new Object[0]);
                    intentA = r15.a(context, (GoogleSignInOptions) fhVar);
                    intentA.setAction("com.google.android.gms.auth.NO_IMPL");
                } else {
                    intentA = r15.a(context, (GoogleSignInOptions) fhVar);
                }
                xvVar.startActivityForResult(intentA, 1);
                return;
            case 1:
                ((dw) obj).h0();
                return;
            case 2:
                b40 b40Var = (b40) obj;
                EditText editText = b40Var.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                b40Var.p();
                return;
            case 3:
                DropDownList dropDownList = (DropDownList) obj;
                boolean z2 = dropDownList.f;
                ImageView imageView = dropDownList.c;
                LinearLayout linearLayout = dropDownList.b;
                TextView textView = dropDownList.e;
                TextView textView2 = dropDownList.d;
                if (z2) {
                    textView2.setVisibility(0);
                    textView.setVisibility(0);
                    linearLayout.setVisibility(8);
                    imageView.setImageResource(R.drawable.ic_arrow_down);
                } else {
                    textView2.setVisibility(4);
                    textView.setVisibility(4);
                    linearLayout.setVisibility(0);
                    imageView.setImageResource(R.drawable.ic_arrow_up);
                }
                dropDownList.f = !dropDownList.f;
                return;
            case 4:
                int i3 = DropDownList.n;
                ((la) obj).run();
                return;
            case 5:
                ((ds0) obj).t();
                return;
            case 6:
                ((y91) obj).a.onClick(view);
                return;
            case 7:
                MultiColorListPreference multiColorListPreference = (MultiColorListPreference) obj;
                sa2 sa2Var = multiColorListPreference.T;
                if (sa2Var == null || sa2Var.c()) {
                    multiColorListPreference.Q = null;
                    n60 n60VarL0 = o60.l0();
                    n60VarL0.b = 0;
                    n60VarL0.f = true;
                    Integer num = multiColorListPreference.S;
                    num.getClass();
                    n60VarL0.e = num.intValue();
                    Context context2 = multiColorListPreference.a;
                    context2.getClass();
                    n60VarL0.a().g0(((z61) context2).m(), "color-picker-dialog");
                    return;
                }
                return;
            case 8:
                oj2 oj2Var = ((OpOutputChooserLayout) obj).b;
                if (oj2Var != null) {
                    ((mj2) oj2Var).a(false);
                    s42 s42Var = mj2.J;
                    if (s42Var != null) {
                        ((eo2) s42Var.b).i();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i4 = PanelAndroid.W;
                ((PanelAndroid) obj).z();
                return;
            case 10:
                int i5 = PanelColorOs6.o0;
                ((PanelColorOs6) obj).z();
                return;
            case 11:
                int i6 = PanelEMUI.V;
                ((PanelEMUI) obj).z();
                return;
            case 12:
                int i7 = PanelHorizontalAndroid.b0;
                ((PanelHorizontalAndroid) obj).z();
                return;
            case 13:
                int i8 = PanelHorizontalEmoji.b0;
                ((PanelHorizontalEmoji) obj).z();
                return;
            case 14:
                int i9 = PanelHorizontalIOSAlt.e0;
                ((PanelHorizontalIOSAlt) obj).z();
                return;
            case 15:
                int i10 = PanelHorizontalOneUi.f0;
                ((PanelHorizontalOneUi) obj).z();
                return;
            case 16:
                int i11 = PanelHorizontalRubber.b0;
                ((PanelHorizontalRubber) obj).z();
                return;
            case 17:
                int i12 = PanelHorizontalSmartisan.k0;
                ((PanelHorizontalSmartisan) obj).z();
                return;
            case 18:
                int i13 = PanelOneUi.f0;
                ((PanelOneUi) obj).z();
                return;
            case 19:
                int i14 = PanelOneUi3.c0;
                ((PanelOneUi3) obj).z();
                return;
            case 20:
                int i15 = PanelRealme.b0;
                ((PanelRealme) obj).z();
                return;
            case 21:
                ((bp2) obj).z();
                return;
            case 22:
                int i16 = PanelVivo.b0;
                ((PanelVivo) obj).z();
                return;
            case 23:
                int i17 = PanelWindows10.c0;
                ((PanelWindows10) obj).z();
                return;
            case 24:
                wq2 wq2Var = (wq2) obj;
                EditText editText2 = wq2Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = wq2Var.f;
                if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    z = true;
                }
                EditText editText4 = wq2Var.f;
                if (z) {
                    editText4.setTransformationMethod(null);
                } else {
                    editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    wq2Var.f.setSelection(selectionEnd);
                }
                wq2Var.p();
                return;
            case 25:
                int i18 = PermissionActivity.D;
                ((sr2) obj).d.run();
                return;
            case 26:
                int i19 = StyleCreatorActivity.P;
                ((StyleCreatorActivity) obj).finish();
                return;
            case 27:
                ((xv3) obj).b(!r6.f);
                return;
            case 28:
                ((SwitcherXLayout) obj).setChecked(!r6.s);
                return;
            default:
                ((ft3) ((yx1) obj).a.b).d0();
                return;
        }
    }
}
