package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u5 extends nl1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ l80 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ yi1 k;

    public /* synthetic */ u5(l80 l80Var, String str, yi1 yi1Var, int i) {
        this.h = i;
        this.i = l80Var;
        this.j = str;
        this.k = yi1Var;
    }

    public final void U(Object obj) {
        int i = this.h;
        yi1 yi1Var = this.k;
        String str = this.j;
        l80 l80Var = this.i;
        switch (i) {
            case 0:
                LinkedHashMap linkedHashMap = l80Var.b;
                ArrayList arrayList = l80Var.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    ms1.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", yi1Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    l80Var.b(iIntValue, yi1Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = l80Var.d;
                Object obj3 = l80Var.b.get(str);
                if (obj3 == null) {
                    ms1.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", yi1Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    l80Var.b(iIntValue2, yi1Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }
}
