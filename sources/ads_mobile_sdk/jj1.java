package ads_mobile_sdk;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jj1 extends defpackage.ge0 {
    public lj1 a;
    public Activity b;
    public Window c;
    public ViewGroup d;
    public ur e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ lj1 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj1(lj1 lj1Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.l = lj1Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return lj1.a(this.l, (Map) null, this);
    }
}
