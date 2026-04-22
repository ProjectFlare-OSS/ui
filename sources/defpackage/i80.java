package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i80 implements li2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n80 b;

    public /* synthetic */ i80(n80 n80Var, int i) {
        this.a = i;
        this.b = n80Var;
    }

    @Override // defpackage.li2
    public final void a(n80 n80Var) {
        int i = this.a;
        n80 n80Var2 = this.b;
        switch (i) {
            case 0:
                n80Var.getClass();
                Bundle bundleA = ((oc3) n80Var2.d.c).a("android:support:activity-result");
                if (bundleA != null) {
                    l80 l80Var = n80Var2.i;
                    LinkedHashMap linkedHashMap = l80Var.b;
                    LinkedHashMap linkedHashMap2 = l80Var.a;
                    Bundle bundle = l80Var.g;
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            l80Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            String str = stringArrayList.get(i2);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    z34.f(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i2);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i2);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            l80Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                y61 y61Var = (y61) ((z61) n80Var2).u.b;
                y61Var.i.b(y61Var, y61Var, null);
                break;
        }
    }
}
