package defpackage;

import ads_mobile_sdk.vq2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ix4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vq2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ String g;

    public /* synthetic */ ix4(vq2 vq2Var, HashMap map, Context context, View view, Activity activity, String str, int i) {
        this.a = i;
        this.b = vq2Var;
        this.c = map;
        this.d = context;
        this.e = view;
        this.f = activity;
        this.g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b(this.c, this.d, this.e, this.f, this.g);
                break;
            default:
                this.b.a(this.c, this.d, this.e, this.f, this.g);
                break;
        }
    }
}
