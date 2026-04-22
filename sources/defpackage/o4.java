package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tombayley.outputchooser.OpOutputChooserLayout;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.permissions.AdbPermissionActivity;
import com.tombayley.volumepanel.app.ui.premium.PremiumActivity;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActionPickerActivity;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActivityListActivity;
import com.tombayley.volumepanel.app.ui.shortcutpicker.AppPickerActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.views.ColorPickerView;
import com.tombayley.volumepanel.app.ui.views.CopyTextButton;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.extensions.ServiceTabLayout;
import com.tombayley.volumepanel.service.ui.panels.extensions.ServiceTabLayoutTab;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o4 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o4(pw2 pw2Var, qw2 qw2Var, int i) {
        this.a = 15;
        this.b = pw2Var;
        this.c = qw2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 5;
        int i2 = 14;
        int i3 = 0;
        z = false;
        boolean z = false;
        int i4 = 1;
        switch (this.a) {
            case 0:
                p4 p4Var = (p4) this.b;
                q4 q4Var = (q4) this.c;
                ActionPickerActivity actionPickerActivity = (ActionPickerActivity) p4Var.e.b;
                int i5 = q4Var.a;
                if (q4Var.e) {
                    f5 f5Var = actionPickerActivity.C;
                    if (f5Var == null) {
                        um1.w("viewModel");
                        throw null;
                    }
                    if (!f5Var.b.b.a) {
                        int i6 = tq.B;
                        z34.P(actionPickerActivity, new Intent(actionPickerActivity, (Class<?>) PremiumActivity.class), 4321, 1);
                        return;
                    }
                }
                if (i5 == 4) {
                    int i7 = tq.B;
                    Intent intentPutExtra = new Intent(actionPickerActivity, (Class<?>) AppPickerActivity.class).putExtra("extra_type", 1);
                    intentPutExtra.getClass();
                    z34.P(actionPickerActivity, intentPutExtra, 1, 2);
                    return;
                }
                if (i5 == 5) {
                    int i8 = tq.B;
                    Intent intentPutExtra2 = new Intent(actionPickerActivity, (Class<?>) AppPickerActivity.class).putExtra("extra_type", 2);
                    intentPutExtra2.getClass();
                    z34.P(actionPickerActivity, intentPutExtra2, 2, 2);
                    return;
                }
                if (i5 == 20) {
                    int i9 = tq.B;
                    z34.P(actionPickerActivity, new Intent(actionPickerActivity, (Class<?>) ActivityListActivity.class), 3, 2);
                    return;
                }
                if (i5 != 22 || t83.t(actionPickerActivity)) {
                    actionPickerActivity.setResult(-1, new Intent("result_action").putExtra("extra_list_data_item", i5).putExtra("extra_payload", actionPickerActivity.E));
                    actionPickerActivity.finish();
                    return;
                }
                d5 d5Var = new d5(i3, actionPickerActivity);
                f52 f52Var = new f52(actionPickerActivity);
                f52Var.e(actionPickerActivity.getString(R.string.live_captions));
                f52Var.b(actionPickerActivity.getString(R.string.live_caption_shortcut_add_confirm));
                f52Var.d = true;
                f52Var.d(actionPickerActivity.getString(android.R.string.yes), R.drawable.ic_check, new g7(16, d5Var));
                f52Var.c(actionPickerActivity.getString(android.R.string.cancel), R.drawable.ic_close, new ms1(i2));
                f52Var.a().v();
                return;
            case 1:
                s15 s15Var = (s15) this.b;
                String str = ((mk) this.c).a;
                s15Var.getClass();
                z61 z61Var = (z61) s15Var.b;
                SharedPreferences sharedPreferences = z61Var.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (bs3.U(str)) {
                    editorEdit.remove("app_language_code").apply();
                } else {
                    editorEdit.putString("app_language_code", str).apply();
                }
                z61Var.recreate();
                if (MyAccessibilityService.A) {
                    t83.L(z61Var);
                    t83.J(z61Var);
                }
                ((ab) s15Var.d).dismiss();
                return;
            case 2:
                b93 b93Var = (b93) this.b;
                y yVar = (y) this.c;
                b93Var.getClass();
                AppPickerActivity appPickerActivity = (AppPickerActivity) b93Var.b;
                int i10 = AppPickerActivity.G;
                appPickerActivity.setResult(-1, new Intent("result_app").putExtra("extra_app_package", yVar.a));
                appPickerActivity.finish();
                return;
            case 3:
                ab abVar = (ab) this.b;
                ly2 ly2Var = (ly2) this.c;
                abVar.dismiss();
                Activity activity = (Activity) ly2Var.b;
                View viewInflate = LayoutInflater.from(activity).inflate(R.layout.dialog_backup, (ViewGroup) null, false);
                int i11 = R.id.input;
                TextInputEditText textInputEditText = (TextInputEditText) jg0.l(viewInflate, R.id.input);
                if (textInputEditText != null) {
                    i11 = R.id.input_layout;
                    if (((TextInputLayout) jg0.l(viewInflate, R.id.input_layout)) != null) {
                        i11 = R.id.spinner;
                        Spinner spinner = (Spinner) jg0.l(viewInflate, R.id.spinner);
                        if (spinner != null) {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            xg0 xg0Var = new xg0(linearLayout, textInputEditText, spinner, 6);
                            String string = activity.getString(R.string.device_storage);
                            string.getClass();
                            Drawable drawable = activity.getDrawable(R.drawable.ic_local_storage);
                            drawable.getClass();
                            lp3 lp3Var = new lp3(string, drawable);
                            String string2 = activity.getString(R.string.share);
                            string2.getClass();
                            Drawable drawable2 = activity.getDrawable(R.drawable.ic_share);
                            drawable2.getClass();
                            spinner.setAdapter((SpinnerAdapter) new nj2(ei4.e(lp3Var, new lp3(string2, drawable2))));
                            spinner.setSelection(0);
                            d42 d42Var = new d42(activity);
                            wa waVar = (wa) d42Var.c;
                            waVar.d = activity.getString(R.string.backup);
                            waVar.t = linearLayout;
                            waVar.m = true;
                            d42Var.v(android.R.string.ok, new l(i4, xg0Var, ly2Var));
                            d42Var.t(android.R.string.cancel, null);
                            d42Var.d().show();
                            return;
                        }
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
                return;
            case 4:
                jg0.B((Activity) ((ly2) this.b).b, (File) this.c);
                return;
            case 5:
                o33 o33Var = (o33) this.b;
                bu buVar = (bu) this.c;
                AppCompatCheckBox appCompatCheckBox = ((cu) o33Var).w;
                boolean z2 = !appCompatCheckBox.isChecked();
                appCompatCheckBox.setChecked(z2);
                buVar.d = z2;
                return;
            case 6:
                x43 x43Var = (x43) this.b;
                zv zvVar = (zv) this.c;
                ArrayList arrayList = new ArrayList();
                if (((Chip) x43Var.g).isChecked()) {
                    arrayList.add("preset");
                }
                if (((Chip) x43Var.i).isChecked()) {
                    arrayList.add("user_style");
                }
                if (((Chip) x43Var.h).isChecked()) {
                    arrayList.add("user_favorite");
                }
                if (((Chip) x43Var.e).isChecked()) {
                    arrayList.add("gradient");
                }
                if (((Chip) x43Var.k).isChecked()) {
                    arrayList.add("wave");
                }
                if (((Chip) x43Var.d).isChecked()) {
                    arrayList.add("fire");
                }
                if (((Chip) x43Var.j).isChecked()) {
                    arrayList.add("vertical");
                }
                if (((Chip) x43Var.f).isChecked()) {
                    arrayList.add("horizontal");
                }
                gj2 gj2Var = zvVar.l0;
                gj2Var.getClass();
                ft3 ft3Var = (ft3) gj2Var.a;
                ft3Var.c0().o.d(arrayList);
                ft3Var.d0();
                ft3Var.c0().m(ft3Var.W());
                zvVar.h0();
                return;
            case 7:
                b93 b93Var2 = (b93) this.b;
                o20 o20Var = (o20) this.c;
                ed2 ed2Var = new ed2(o20Var.a, o20Var.b);
                b93Var2.getClass();
                ActivityListActivity activityListActivity = (ActivityListActivity) b93Var2.b;
                activityListActivity.setResult(-1, new Intent("result_activity").putExtra("extra_activity_info", ed2Var));
                activityListActivity.finish();
                return;
            case 8:
                ColorPickerView colorPickerView = (ColorPickerView) this.b;
                Context context = (Context) this.c;
                int i12 = ColorPickerView.s;
                n60 n60VarL0 = o60.l0();
                n60VarL0.d = colorPickerView.r.getColor();
                n60VarL0.a().g0(((StyleCreatorActivity) context).m(), "color-picker-dialog");
                return;
            case 9:
                se0 se0Var = (se0) this.b;
                AppCompatTextView appCompatTextView = ((CopyTextButton) this.c).g;
                if (appCompatTextView == null) {
                    um1.w("textView");
                    throw null;
                }
                String string3 = appCompatTextView.getText().toString();
                string3.getClass();
                AdbPermissionActivity adbPermissionActivity = (AdbPermissionActivity) ((te2) se0Var).b;
                Object systemService = adbPermissionActivity.getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("copy", string3));
                l35 l35Var = adbPermissionActivity.C;
                if (l35Var != null) {
                    wn3.f((CoordinatorLayout) l35Var.h, adbPermissionActivity.getString(R.string.text_copied), -1).g();
                    return;
                } else {
                    um1.w("binding");
                    throw null;
                }
            case 10:
                CustomShortcutView customShortcutView = (CustomShortcutView) this.b;
                wk3 wk3Var = (wk3) this.c;
                oh0 oh0Var = customShortcutView.d;
                if (oh0Var == null || wk3Var == null) {
                    return;
                }
                wk3Var.a(oh0Var);
                return;
            case 11:
                qi1 qi1Var = (qi1) this.b;
                si1 si1Var = (si1) this.c;
                xg0 xg0Var2 = qi1Var.e;
                xg0Var2.getClass();
                s15 s15Var2 = (s15) xg0Var2.b;
                ut3 ut3Var = si1Var.d;
                switch (s15Var2.a) {
                    case 18:
                        String[] strArr = (String[]) s15Var2.b;
                        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) s15Var2.c;
                        fj0 fj0Var = (fj0) s15Var2.d;
                        int length = strArr.length;
                        while (i3 < length) {
                            dj0 dj0Var = new dj0(fj0Var, strArr[i3], ut3Var, styleCreatorActivity, 0);
                            int i13 = StyleCreatorActivity.P;
                            styleCreatorActivity.w(dj0Var, true);
                            i3++;
                        }
                        break;
                    default:
                        StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) s15Var2.b;
                        dj0 dj0Var2 = new dj0((fj0) s15Var2.c, (IconPreference) s15Var2.d, ut3Var, styleCreatorActivity2, 1);
                        int i14 = StyleCreatorActivity.P;
                        styleCreatorActivity2.w(dj0Var2, true);
                        break;
                }
                ((ab) xg0Var2.c).dismiss();
                return;
            case 12:
                OpOutputChooserLayout opOutputChooserLayout = (OpOutputChooserLayout) this.b;
                pj2 pj2Var = (pj2) this.c;
                oj2 mCallback = opOutputChooserLayout.getMCallback();
                if (mCallback != null) {
                    ((mj2) mCallback).e(pj2Var);
                    return;
                }
                return;
            case 13:
                gq2 gq2Var = (gq2) this.b;
                fq2 fq2Var = (fq2) this.c;
                if (gq2Var.z.getLayoutParams().height != 0) {
                    gq2Var.s(fq2Var, true);
                    return;
                } else {
                    gq2Var.t(fq2Var, true);
                    return;
                }
            case 14:
                f62 f62Var = (f62) this.b;
                ab abVar2 = (ab) this.c;
                f62Var.run();
                abVar2.dismiss();
                return;
            case 15:
                pw2 pw2Var = (pw2) this.b;
                qw2 qw2Var = (qw2) this.c;
                s42 s42Var = pw2Var.e;
                s42Var.getClass();
                Object obj = qw2Var.b;
                obj.getClass();
                yy3 yy3Var = (yy3) obj;
                ut3 ut3Var2 = yy3Var.a;
                it3 it3Var = (it3) s42Var.b;
                b93 b93Var3 = it3Var.W;
                if (b93Var3 == null) {
                    um1.w("panelPreview");
                    throw null;
                }
                vo2 vo2VarL = b93Var3.l();
                Object[] objArr = (vo2VarL != null ? vo2VarL.getStyle() : null) != ut3Var2;
                if (objArr != false && !it3Var.b0) {
                    z61 z61VarV = it3Var.V();
                    it3Var.b0 = true;
                    SharedPreferences sharedPreferences2 = z61VarV.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                    sharedPreferences2.getClass();
                    sharedPreferences2.edit().putBoolean("allow_style_creator", true).apply();
                }
                if (yy3Var.f && !((uf1) it3Var.V.getValue()).d()) {
                    z = true;
                }
                if (z) {
                    int iOrdinal = ut3Var2.ordinal();
                    int i15 = (iOrdinal == 14 || iOrdinal == 26) ? R.string.style_rgb_selected_premium_desc : R.string.style_selected_premium_desc;
                    d42 d42Var2 = new d42(it3Var.W());
                    d42Var2.y(R.string.style_selected_premium_title);
                    d42Var2.r(i15);
                    d42Var2.v(R.string.unlock, new n(8, it3Var));
                    d42Var2.u(R.string.try_style, null);
                    d42Var2.o();
                }
                b93 b93Var4 = it3Var.W;
                if (b93Var4 == null) {
                    um1.w("panelPreview");
                    throw null;
                }
                b93Var4.u(ut3Var2, z);
                pw2 pw2Var2 = it3Var.Y;
                if (pw2Var2 == null) {
                    um1.w("adapter");
                    throw null;
                }
                it3Var.f0(pw2Var2.d, true);
                if (objArr == true) {
                    MainActivity mainActivity = (MainActivity) it3Var.V();
                    q70 q70Var = VolumeApp.b;
                    Application application = mainActivity.getApplication();
                    application.getClass();
                    if (((k11) ei4.n(application).d.d).a("show_in_app_review_style_change") && MyAccessibilityService.A) {
                        jg0.p(mainActivity);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ServiceTabLayout serviceTabLayout = (ServiceTabLayout) this.b;
                ServiceTabLayoutTab serviceTabLayoutTab = (ServiceTabLayoutTab) this.c;
                serviceTabLayout.d = serviceTabLayoutTab;
                ah3 ah3Var = serviceTabLayout.g;
                if (ah3Var != null) {
                    ViewGroup viewGroup = serviceTabLayout.c;
                    if (viewGroup == null) {
                        um1.w("tabArea");
                        throw null;
                    }
                    int iIndexOfChild = viewGroup.indexOfChild(serviceTabLayoutTab);
                    wo2 wo2Var = (wo2) ((io2) ah3Var).b;
                    o44 o44Var = wo2Var.getTypes().get(iIndexOfChild);
                    if (wo2Var.T == o44Var) {
                        rn2 panelActions = wo2Var.getPanelActions();
                        if (panelActions != null) {
                            ((vm2) panelActions).w(wo2Var.T);
                        }
                    } else {
                        wo2Var.T = o44Var;
                    }
                    MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                    if (myAccessibilityService != null) {
                        o44 o44Var2 = wo2Var.T;
                        o44Var2.getClass();
                        myAccessibilityService.d = o44Var2;
                    }
                    Integer num = (Integer) wo2Var.U.get(wo2Var.T);
                    int iIntValue = num != null ? num.intValue() : 0;
                    wo2Var.getKnob().setSliderProgressSilent(iIntValue);
                    wo2Var.H(wo2Var.getTypes().indexOf(wo2Var.T), wo2Var.T, iIntValue, true);
                }
                serviceTabLayout.setPrimaryColor(serviceTabLayout.e);
                serviceTabLayout.setSecondaryColor(serviceTabLayout.f);
                return;
            case 17:
                wn3 wn3Var = (wn3) this.b;
                ((View.OnClickListener) this.c).onClick(view);
                wn3Var.a(1);
                return;
            case 18:
                ((StyleCreatorActivity) this.b).H((String) this.c);
                return;
            default:
                z61 z61Var2 = (z61) this.b;
                String strV = ((it3) this.c).v(R.string.super_status_bar_app_desc);
                strV.getClass();
                f62 f62Var2 = new f62(24, z61Var2);
                View viewInflate2 = z61Var2.getLayoutInflater().inflate(R.layout.dialog_play_store_app, (ViewGroup) null, false);
                int i16 = R.id.image;
                AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate2, R.id.image);
                if (appCompatImageView != null) {
                    i16 = R.id.message;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate2, R.id.message);
                    if (appCompatTextView2 != null) {
                        LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                        appCompatTextView2.setText(strV);
                        appCompatImageView.setImageResource(R.drawable.super_status_bar_feature);
                        d42 d42Var3 = new d42(z61Var2);
                        wa waVar2 = (wa) d42Var3.c;
                        waVar2.d = "Super Status Bar";
                        waVar2.t = linearLayout2;
                        waVar2.m = true;
                        d42Var3.w(new n(i, f62Var2));
                        d42Var3.t(android.R.string.cancel, new k(11));
                        ab abVarD = d42Var3.d();
                        linearLayout2.setOnClickListener(new o4(i2, f62Var2, abVarD));
                        abVarD.show();
                        return;
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i16)));
                return;
        }
    }

    public /* synthetic */ o4(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
