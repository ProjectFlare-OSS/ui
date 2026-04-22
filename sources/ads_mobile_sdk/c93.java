package ads_mobile_sdk;

import android.view.View;
import android.view.ViewGroup;
import defpackage.do4;
import defpackage.gn4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c93 implements do4 {
    public final int[] a = new int[2];

    @Override // defpackage.do4
    public final void a(View view, JSONObject jSONObject, gn4 gn4Var, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!z) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    ((l43) gn4Var).a(viewGroup.getChildAt(i), this, jSONObject, z2);
                }
                return;
            }
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
            }
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ArrayList arrayList3 = (ArrayList) map.get((Float) obj);
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ((l43) gn4Var).a((View) obj2, this, jSONObject, z2);
                }
            }
        }
    }

    @Override // defpackage.do4
    public final JSONObject a(View view) {
        if (view == null) {
            return gy1.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.a);
        int[] iArr = this.a;
        return gy1.a(iArr[0], iArr[1], width, height);
    }
}
