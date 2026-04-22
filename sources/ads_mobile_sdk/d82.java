package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.ki4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d82 {
    public static final ce1 c = new ce1("PrewarmService");
    public static final Intent d = new Intent("com.google.android.play.core.prewarm.BIND_PREWARM_SERVICE").setPackage("com.android.vending");
    public final jo2 a;
    public final String b;

    public d82(Context context) {
        if (s32.a(context)) {
            this.a = new jo2(context.getApplicationContext(), c, d, new ki4());
        } else {
            this.a = null;
        }
        this.b = context.getPackageName();
    }

    public static ArrayList a(u52 u52Var) {
        ArrayList arrayList = new ArrayList();
        u52Var.getClass();
        ArrayList arrayList2 = new ArrayList(u52Var.a);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Bundle bundle = new Bundle();
            bundle.putString("url", (String) obj);
            arrayList.add(bundle);
        }
        return arrayList;
    }
}
