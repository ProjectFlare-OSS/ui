package ads_mobile_sdk;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;
import defpackage.dv3;
import defpackage.mk5;
import defpackage.sv4;
import defpackage.wx4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yh1 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Long i;
    public final /* synthetic */ Long j;
    public final /* synthetic */ zh1 k;
    public final /* synthetic */ bs0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh1(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, Long l2, zh1 zh1Var, bs0 bs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = activity;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = l;
        this.j = l2;
        this.k = zh1Var;
        this.l = bs0Var;
    }

    public static final void a(String str, String str2, String str3, Long l, Long l2, zh1 zh1Var, DialogInterface dialogInterface, int i) {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.getClass();
        data.putExtra("title", str);
        data.putExtra("eventLocation", str2);
        data.putExtra("description", str3);
        if (l != null) {
            data.putExtra("beginTime", l.longValue());
        }
        if (l2 != null) {
            data.putExtra("endTime", l2.longValue());
        }
        data.setFlags(268435456);
        zh1Var.c.a(data);
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new yh1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((yh1) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a, R.style.Theme.Material.Dialog.Alert);
        builder.setTitle(this.b);
        builder.setMessage(this.c);
        builder.setPositiveButton(this.d, new sv4(this.f, this.g, this.h, this.i, this.j, this.k));
        builder.setNegativeButton(this.e, new defpackage.l(10, this.k, this.l));
        builder.create().show();
        return y44.a;
    }

    public static final void a(zh1 zh1Var, bs0 bs0Var, DialogInterface dialogInterface, int i) {
        mk5.T(zh1Var.d, null, new xh1(zh1Var, bs0Var, "Operation denied by user.", null), 3);
    }
}
