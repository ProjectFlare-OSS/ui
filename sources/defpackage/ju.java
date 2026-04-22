package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.preference.PreferenceScreen;
import com.tombayley.outputchooser.OpOutputChooserLayout;
import com.tombayley.outputchooser.view.AutoSizingList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ju extends Handler {
    public final /* synthetic */ int a = 3;
    public Object b;

    public ju(ku kuVar, Looper looper) {
        super(looper);
        this.b = new ArrayList();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        mj2 mj2Var;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                message.getClass();
                int i = message.what;
                if (i == 1) {
                    Iterator it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        ((lj2) it.next()).a.g(false);
                    }
                    return;
                }
                if (i == 2) {
                    Iterator it2 = arrayList.iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        ((lj2) it2.next()).a.g(false);
                    }
                    return;
                }
                if (i == 3) {
                    Object obj = message.obj;
                    obj.getClass();
                    arrayList.add((lj2) obj);
                    return;
                } else if (i == 4) {
                    Object obj2 = message.obj;
                    obj2.getClass();
                    arrayList.remove((lj2) obj2);
                    return;
                } else {
                    if (i != 5) {
                        return;
                    }
                    Iterator it3 = arrayList.iterator();
                    it3.getClass();
                    while (it3.hasNext()) {
                        ((lj2) it3.next()).getClass();
                    }
                    return;
                }
            case 1:
                int i2 = message.what;
                int i3 = message.arg1;
                Object obj3 = message.obj;
                Bundle bundlePeekData = message.peekData();
                SparseArray sparseArray = ((g62) this.b).j;
                j43 j43Var = (j43) sparseArray.get(i3);
                if (j43Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i3);
                if (i2 == 3) {
                    j43Var.b((Bundle) obj3);
                    return;
                } else {
                    if (i2 != 4) {
                        return;
                    }
                    j43.a(bundlePeekData != null ? bundlePeekData.getString("error") : null, (Bundle) obj3);
                    return;
                }
            case 2:
                r62 r62Var = (r62) this.b;
                int i4 = message.what;
                if (i4 != 1) {
                    if (i4 != 2) {
                        return;
                    }
                    r62Var.f = false;
                    r62Var.e(r62Var.e);
                    return;
                }
                r62Var.h = false;
                ye2 ye2Var = r62Var.d;
                if (ye2Var != null) {
                    gv gvVar = r62Var.g;
                    za1 za1Var = (za1) ye2Var.b;
                    w62 w62VarD = za1Var.d(r62Var);
                    if (w62VarD != null) {
                        za1Var.k(w62VarD, gvVar);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                message.getClass();
                int i5 = message.what;
                if (i5 == 1) {
                    mj2 mj2Var2 = (mj2) this.b;
                    if (mj2Var2 != null) {
                        Object obj4 = message.obj;
                        obj4.getClass();
                        mj2Var2.g(((Boolean) obj4).booleanValue());
                        return;
                    }
                    return;
                }
                if (i5 != 2) {
                    if (i5 == 3 && (mj2Var = (mj2) this.b) != null) {
                        Object obj5 = message.obj;
                        obj5.getClass();
                        mj2Var.e((pj2) obj5);
                        return;
                    }
                    return;
                }
                Object obj6 = message.obj;
                obj6.getClass();
                qy qyVar = (qy) obj6;
                mj2 mj2Var3 = (mj2) this.b;
                if (mj2Var3 != null) {
                    mj2Var3.f(qyVar);
                }
                mj2 mj2Var4 = (mj2) this.b;
                if (mj2Var4 != null) {
                    mj2Var4.p = null;
                }
                Log.i("OpOutputChooserDialog", "active the select device:".concat(qyVar.j()));
                return;
            case 4:
                message.getClass();
                int i6 = message.what;
                if (i6 == 1) {
                    OpOutputChooserLayout opOutputChooserLayout = (OpOutputChooserLayout) this.b;
                    if (opOutputChooserLayout != null) {
                        Object obj7 = message.obj;
                        obj7.getClass();
                        pj2[] pj2VarArr = (pj2[]) obj7;
                        int length = pj2VarArr.length;
                        View view = opOutputChooserLayout.g;
                        if (view == null) {
                            um1.w("mEmpty");
                            throw null;
                        }
                        view.setVisibility(length == 0 ? 0 : 8);
                        AutoSizingList autoSizingList = opOutputChooserLayout.d;
                        autoSizingList.getClass();
                        autoSizingList.setVisibility(length == 0 ? 8 : 0);
                        opOutputChooserLayout.e = pj2VarArr;
                        opOutputChooserLayout.a.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                if (i6 == 2) {
                    OpOutputChooserLayout opOutputChooserLayout2 = (OpOutputChooserLayout) this.b;
                    if (opOutputChooserLayout2 != null) {
                        Object obj8 = message.obj;
                        obj8.getClass();
                        opOutputChooserLayout2.b = (oj2) obj8;
                        return;
                    }
                    return;
                }
                if (i6 != 3) {
                    return;
                }
                boolean z = message.arg1 != 0;
                OpOutputChooserLayout opOutputChooserLayout3 = (OpOutputChooserLayout) this.b;
                if (opOutputChooserLayout3 == null || opOutputChooserLayout3.f == z) {
                    return;
                }
                opOutputChooserLayout3.f = z;
                AutoSizingList autoSizingList2 = opOutputChooserLayout3.d;
                autoSizingList2.getClass();
                int childCount = autoSizingList2.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    AutoSizingList autoSizingList3 = opOutputChooserLayout3.d;
                    autoSizingList3.getClass();
                    autoSizingList3.getChildAt(i7).setVisibility(opOutputChooserLayout3.f ? 0 : 4);
                }
                return;
            default:
                if (message.what != 1) {
                    return;
                }
                gv2 gv2Var = (gv2) this.b;
                PreferenceScreen preferenceScreen = (PreferenceScreen) gv2Var.W.g;
                if (preferenceScreen != null) {
                    gv2Var.X.setAdapter(new jv2(preferenceScreen));
                    preferenceScreen.s();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ju(Looper looper) {
        super(looper);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(gv2 gv2Var, Looper looper) {
        super(looper);
        this.b = gv2Var;
    }

    public /* synthetic */ ju() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(g62 g62Var) {
        super(Looper.getMainLooper());
        this.b = g62Var;
    }

    public ju(r62 r62Var) {
        this.b = r62Var;
    }
}
