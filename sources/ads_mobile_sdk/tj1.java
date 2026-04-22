package ads_mobile_sdk;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import defpackage.dv3;
import defpackage.mk5;
import defpackage.sv4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tj1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ wj1 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ bs0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj1(Activity activity, String str, String str2, String str3, String str4, wj1 wj1Var, String str5, String str6, String str7, bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = activity;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = wj1Var;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = bs0Var;
    }

    public static final void a(wj1 wj1Var, String str, String str2, String str3, Activity activity, bs0 bs0Var, DialogInterface dialogInterface, int i) {
        mk5.T(wj1Var.d, null, new vj1(wj1Var, str, bs0Var, str2, str3, activity, null), 3);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new tj1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((tj1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        new AlertDialog.Builder(this.a, R.style.Theme.Material.Dialog.Alert).setTitle(this.b).setMessage(this.c).setPositiveButton(this.d, new sv4(this.f, this.g, this.h, this.i, this.a, this.j)).setNegativeButton(this.e, new defpackage.l(9, this.f, this.j)).create().show();
        return y44.a;
    }

    public static final void a(wj1 wj1Var, bs0 bs0Var, DialogInterface dialogInterface, int i) {
        defpackage.e43 e43Var = wj1.i;
        wj1Var.a("User canceled the download.", bs0Var, false);
    }
}
