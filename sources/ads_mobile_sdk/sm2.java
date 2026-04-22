package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import defpackage.a74;
import defpackage.do4;
import defpackage.gn4;
import defpackage.vk5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm2 implements do4 {
    public final do4 a;

    public sm2(c93 c93Var) {
        this.a = c93Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.do4
    public final void a(View view, JSONObject jSONObject, gn4 gn4Var, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        s4 s4Var = s4.c;
        if (s4Var != null) {
            Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(s4Var.b);
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionUnmodifiableCollection.size() * 2) + 3);
            Iterator it = collectionUnmodifiableCollection.iterator();
            while (it.hasNext()) {
                View view2 = (View) ((r4) it.next()).c.get();
                if (view2 != null && view2.isAttachedToWindow() && view2.isShown()) {
                    View view3 = view2;
                    while (true) {
                        if (view3 == null) {
                            View rootView = view2.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float z3 = rootView.getZ();
                                int size = arrayList.size();
                                while (size > 0 && ((View) arrayList.get(size - 1)).getZ() > z3) {
                                    size--;
                                }
                                arrayList.add(size, rootView);
                            }
                        } else {
                            if (view3.getAlpha() == 0.0f) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ((l43) gn4Var).a((View) obj, this.a, jSONObject, z2);
        }
    }

    @Override // defpackage.do4
    public final JSONObject a(View view) {
        JSONObject jSONObjectA = gy1.a(0, 0, 0, 0);
        try {
            jSONObjectA.put("noOutputDevice", a74.d(mx1.a() != 1 ? 2 : vk5.f) == 0);
            return jSONObjectA;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with setting output device status", e);
            return jSONObjectA;
        }
    }
}
