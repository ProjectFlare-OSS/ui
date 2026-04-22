package ads_mobile_sdk;

import android.app.Activity;
import java.io.Closeable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nb0 extends defpackage.ge0 {
    public Object a;
    public Closeable b;
    public Closeable c;
    public Activity d;
    public ArrayList e;
    public int f;
    public int g;
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ cc0 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb0(cc0 cc0Var, defpackage.ee0 ee0Var) {
        super(ee0Var);
        this.j = cc0Var;
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.e(this);
    }
}
