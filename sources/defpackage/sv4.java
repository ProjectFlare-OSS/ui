package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.tj1;
import ads_mobile_sdk.wj1;
import ads_mobile_sdk.yh1;
import ads_mobile_sdk.zh1;
import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sv4 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ sv4(wj1 wj1Var, String str, String str2, String str3, Activity activity, bs0 bs0Var) {
        this.e = wj1Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.f = activity;
        this.g = bs0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                tj1.a((wj1) this.e, this.b, this.c, this.d, (Activity) this.f, (bs0) this.g, dialogInterface, i);
                break;
            default:
                yh1.a(this.b, this.c, this.d, (Long) this.e, (Long) this.f, (zh1) this.g, dialogInterface, i);
                break;
        }
    }

    public /* synthetic */ sv4(String str, String str2, String str3, Long l, Long l2, zh1 zh1Var) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = l;
        this.f = l2;
        this.g = zh1Var;
    }
}
