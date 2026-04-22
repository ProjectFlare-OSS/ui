package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k92 {
    public final xg0 a;
    public final s15 b;
    public final HashMap c;

    public k92(Context context, s15 s15Var) {
        xg0 xg0Var = new xg0(29, context);
        this.c = new HashMap();
        this.a = xg0Var;
        this.b = s15Var;
    }

    public final synchronized s24 a(String str) {
        if (this.c.containsKey(str)) {
            return (s24) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryE = this.a.E(str);
        if (cctBackendFactoryE == null) {
            return null;
        }
        s15 s15Var = this.b;
        s24 s24VarCreate = cctBackendFactoryE.create(new bo((Context) s15Var.b, (j40) s15Var.c, (j40) s15Var.d, str));
        this.c.put(str, s24VarCreate);
        return s24VarCreate;
    }
}
