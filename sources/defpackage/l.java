package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.cc0;
import ads_mobile_sdk.tj1;
import ads_mobile_sdk.wj1;
import ads_mobile_sdk.yh1;
import ads_mobile_sdk.zh1;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.Editable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.views.ColorPickerView;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.a;
        int i3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                z61 z61Var = (z61) obj2;
                r rVar = (r) obj;
                SharedPreferences sharedPreferences = z61Var.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences.getClass();
                sharedPreferences.edit().remove("app_language_code").apply();
                Resources resources = z61Var.getResources();
                Configuration configuration = resources.getConfiguration();
                configuration.setLocale(null);
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                if (Build.VERSION.SDK_INT > 24) {
                    z61Var.createConfigurationContext(configuration);
                    resources.updateConfiguration(configuration, displayMetrics);
                } else {
                    resources.updateConfiguration(configuration, displayMetrics);
                }
                z61Var.recreate();
                if (MyAccessibilityService.A) {
                    t83.L(z61Var);
                    t83.J(z61Var);
                }
                dialogInterface.dismiss();
                break;
            case 1:
                xg0 xg0Var = (xg0) obj2;
                ly2 ly2Var = (ly2) obj;
                boolean z = ((Spinner) xg0Var.c).getSelectedItemPosition() == 1;
                try {
                    Editable text = ((TextInputEditText) xg0Var.b).getText();
                    File fileF = ly2Var.f(text != null ? text.toString() : null);
                    ly2Var.a(fileF);
                    if (z) {
                        jg0.B((Activity) ly2Var.b, fileF);
                    }
                } catch (IOException e) {
                    Log.e("VolumeStyles", "", e);
                    FirebaseCrashlytics.getInstance().recordException(e);
                    ly2Var.A();
                    return;
                }
                break;
            case 2:
                boolean z2 = ((SwitcherXLayout) ((ye2) obj).b).s;
                StyleCreatorActivity styleCreatorActivity = ((wh0) obj2).a;
                b60 b60Var = new b60(3, z2);
                int i4 = StyleCreatorActivity.P;
                styleCreatorActivity.w(b60Var, true);
                dialogInterface.dismiss();
                break;
            case 3:
                xg0 xg0Var2 = (xg0) obj;
                final float scaledProgress = ((AdvancedSeekBarLayout) xg0Var2.b).getScaledProgress();
                final float scaledProgress2 = ((AdvancedSeekBarLayout) xg0Var2.c).getScaledProgress();
                StyleCreatorActivity styleCreatorActivity2 = ((lh0) obj2).a;
                q81 q81Var = new q81() { // from class: xh0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj3) {
                        PanelCustom panelCustom = (PanelCustom) obj3;
                        panelCustom.getClass();
                        panelCustom.getCustomStyleData().L0(scaledProgress);
                        panelCustom.getCustomStyleData().M0(scaledProgress2);
                        for (mi1 mi1Var : panelCustom.getWrappers()) {
                            mi1Var.getClass();
                            panelCustom.h0((WrapperCustom) mi1Var);
                        }
                        return y44.a;
                    }
                };
                int i5 = StyleCreatorActivity.P;
                styleCreatorActivity2.w(q81Var, true);
                dialogInterface.dismiss();
                break;
            case 4:
                o14 o14Var = (o14) obj;
                final int progress = ((AdvancedSeekBarLayout) o14Var.d).getProgress();
                final int progress2 = ((AdvancedSeekBarLayout) o14Var.b).getProgress();
                final int progress3 = ((AdvancedSeekBarLayout) o14Var.c).getProgress();
                final int color = ((ColorPickerView) o14Var.e).getColor();
                StyleCreatorActivity styleCreatorActivity3 = ((vh0) obj2).a;
                q81 q81Var2 = new q81() { // from class: yh0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj3) {
                        PanelCustom panelCustom = (PanelCustom) obj3;
                        panelCustom.getClass();
                        panelCustom.getCustomStyleData().X0(progress);
                        panelCustom.getCustomStyleData().V0(progress2);
                        panelCustom.getCustomStyleData().W0(progress3);
                        panelCustom.getCustomStyleData().U0(color);
                        panelCustom.k0();
                        return y44.a;
                    }
                };
                int i6 = StyleCreatorActivity.P;
                styleCreatorActivity3.w(q81Var2, true);
                dialogInterface.dismiss();
                break;
            case 5:
                float scaledProgress3 = ((AdvancedSeekBarLayout) ((ye2) obj).b).getScaledProgress();
                StyleCreatorActivity styleCreatorActivity4 = ((wh0) obj2).a;
                ub ubVar = new ub(i3, scaledProgress3);
                int i7 = StyleCreatorActivity.P;
                styleCreatorActivity4.w(ubVar, true);
                dialogInterface.dismiss();
                break;
            case 6:
                o14 o14Var2 = (o14) obj;
                final float progress4 = ((AdvancedSeekBarLayout) o14Var2.d).getProgress();
                final int progress5 = ((AdvancedSeekBarLayout) o14Var2.b).getProgress();
                final int progress6 = ((AdvancedSeekBarLayout) o14Var2.c).getProgress();
                final boolean z3 = ((SwitcherXLayout) o14Var2.e).s;
                StyleCreatorActivity styleCreatorActivity5 = ((vh0) obj2).a;
                q81 q81Var3 = new q81() { // from class: uh0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj3) {
                        PanelCustom panelCustom = (PanelCustom) obj3;
                        panelCustom.getClass();
                        panelCustom.getCustomStyleData().S0(progress4);
                        panelCustom.getCustomStyleData().P0(progress5);
                        panelCustom.getCustomStyleData().Q0(progress6);
                        panelCustom.getCustomStyleData().R0(Boolean.valueOf(z3));
                        for (mi1 mi1Var : panelCustom.getWrappers()) {
                            mi1Var.getClass();
                            ((WrapperCustom) mi1Var).q();
                        }
                        return y44.a;
                    }
                };
                int i8 = StyleCreatorActivity.P;
                styleCreatorActivity5.w(q81Var3, true);
                dialogInterface.dismiss();
                break;
            case 7:
                LinkedList linkedList = ((dh4) obj2).d;
                String[] strArrM = a74.m(linkedList, eh4.a);
                String[] strArrM2 = a74.m(linkedList, eh4.b);
                String[] strArrM3 = a74.m(linkedList, eh4.c);
                String[] strArrM4 = a74.m(linkedList, eh4.d);
                String[] strArrM5 = a74.m(linkedList, eh4.e);
                StyleCreatorActivity styleCreatorActivity6 = ((aj0) obj).a;
                final String[] strArr = strArrM;
                final String[] strArr2 = strArrM2;
                final String[] strArr3 = strArrM3;
                final String[] strArr4 = strArrM4;
                final String[] strArr5 = strArrM5;
                strArr.getClass();
                strArr2.getClass();
                strArr3.getClass();
                strArr4.getClass();
                strArr5.getClass();
                q81 q81Var4 = new q81() { // from class: bj0
                    @Override // defpackage.q81
                    public final Object invoke(Object obj3) {
                        PanelCustom panelCustom = (PanelCustom) obj3;
                        panelCustom.getClass();
                        panelCustom.getCustomStyleData().c1(strArr);
                        panelCustom.getCustomStyleData().d1(strArr2);
                        panelCustom.getCustomStyleData().Z0(strArr3);
                        panelCustom.getCustomStyleData().b1(strArr4);
                        panelCustom.getCustomStyleData().a1(strArr5);
                        panelCustom.T(true);
                        return y44.a;
                    }
                };
                int i9 = StyleCreatorActivity.P;
                styleCreatorActivity6.w(q81Var4, true);
                break;
            case 8:
                cc0.a((cc0) obj2, (String) obj, dialogInterface, i);
                break;
            case 9:
                tj1.a((wj1) obj2, (bs0) obj, dialogInterface, i);
                break;
            default:
                yh1.a((zh1) obj2, (bs0) obj, dialogInterface, i);
                break;
        }
    }
}
