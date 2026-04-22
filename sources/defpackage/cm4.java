package defpackage;

import ads_mobile_sdk.f5;
import android.app.Activity;
import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cm4 implements dm {
    public final /* synthetic */ int a;
    public final /* synthetic */ f5 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Activity f;

    public /* synthetic */ cm4(f5 f5Var, Context context, String str, View view, Activity activity, int i) {
        this.a = i;
        this.b = f5Var;
        this.c = context;
        this.d = str;
        this.e = view;
        this.f = activity;
    }

    @Override // defpackage.dm
    public final my1 apply(Object obj) {
        switch (this.a) {
            case 0:
                return this.b.b(this.c, this.d, this.e, this.f, (Void) obj);
            default:
                return this.b.a(this.c, this.d, this.e, this.f, (Void) obj);
        }
    }
}
