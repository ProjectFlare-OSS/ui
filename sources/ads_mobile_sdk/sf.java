package ads_mobile_sdk;

import android.content.Context;
import defpackage.cw0;
import defpackage.sj4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sf extends ax2 {
    public final Context d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(Context context) {
        super(iq0.CUI_NAME_SDKINIT_INIT_APP_PERMISSIONS);
        context.getClass();
        this.d = context;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.APP_PERMISSIONS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [cw0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        ?? arrayList;
        sj4 sj4Var = dr0.f;
        Context context = this.d;
        context.getClass();
        String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
        if (strArr != null) {
            List listP0 = defpackage.bm.p0(strArr);
            arrayList = new ArrayList();
            for (Object obj : listP0) {
                String str = (String) obj;
                sj4 sj4Var2 = dr0.f;
                str.getClass();
                if (sj4.e(context, str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = cw0.a;
        }
        return new op0(new rf(arrayList));
    }
}
