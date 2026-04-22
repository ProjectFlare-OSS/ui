package defpackage;

import ads_mobile_sdk.vq2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hx4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vq2 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Activity f;

    public /* synthetic */ hx4(vq2 vq2Var, Context context, String str, View view, Activity activity, int i) {
        this.a = i;
        this.b = vq2Var;
        this.c = context;
        this.d = str;
        this.e = view;
        this.f = activity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Activity activity = this.f;
        View view = this.e;
        String str = this.d;
        Context context = this.c;
        vq2 vq2Var = this.b;
        switch (i) {
            case 0:
                return vq2Var.f(context, str, view, activity);
            default:
                return vq2Var.e(context, str, view, activity);
        }
    }
}
