package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import defpackage.dk4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e60 {
    public final w50 a;
    public final b60 b;
    public Context c;
    public View d;
    public Activity e;
    public String f;
    public Map g;
    public dk4 h;
    public rw2 i;

    public e60(w50 w50Var, b60 b60Var) {
        this.a = w50Var;
        this.b = b60Var;
    }

    public final f60 a() {
        defpackage.cf1.d(Context.class, this.c);
        defpackage.cf1.d(Map.class, this.g);
        defpackage.cf1.d(dk4.class, this.h);
        defpackage.cf1.d(rw2.class, this.i);
        return new f60(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }
}
