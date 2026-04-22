package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.volumepanel.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ la(na naVar, my1 my1Var, int i) {
        this.a = 0;
        this.c = naVar;
        this.d = my1Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        int i = this.a;
        Object obj = this.d;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                na naVar = (na) obj2;
                my1 my1Var = (my1) obj;
                try {
                    if (my1Var.isCancelled()) {
                        naVar.l = null;
                        naVar.cancel(false);
                    } else {
                        naVar.s(i2, my1Var);
                    }
                    naVar.t(null);
                    return;
                } catch (Throwable th) {
                    naVar.t(null);
                    throw th;
                }
            case 1:
                ((zp) obj2).a(i2, (Runnable) obj);
                return;
            case 2:
                l80 l80Var = (l80) obj2;
                Serializable serializable = (Serializable) ((wa1) obj).b;
                String str = (String) l80Var.a.get(Integer.valueOf(i2));
                if (str == null) {
                    return;
                }
                s5 s5Var = (s5) l80Var.e.get(str);
                if ((s5Var != null ? s5Var.a : null) == null) {
                    l80Var.g.remove(str);
                    l80Var.f.put(str, serializable);
                    return;
                } else {
                    o5 o5Var = s5Var.a;
                    if (l80Var.d.remove(str)) {
                        o5Var.e(serializable);
                        return;
                    }
                    return;
                }
            case 3:
                ((l80) obj2).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                return;
            case 4:
                ((zx2) ((m00) obj2).c).l(i2, obj);
                return;
            case 5:
                DropDownList dropDownList = (DropDownList) obj2;
                nr0 nr0Var = (nr0) obj;
                LinearLayout linearLayout = dropDownList.b;
                LinkedHashMap linkedHashMap = dropDownList.h;
                if (linkedHashMap.containsKey(Integer.valueOf(i2)) && (num = (Integer) linkedHashMap.get(Integer.valueOf(i2))) != null) {
                    int iIntValue = num.intValue();
                    linearLayout.removeViewAt(iIntValue);
                    if (linearLayout.getChildCount() != 0) {
                        for (Object obj3 : linkedHashMap.entrySet()) {
                            obj3.getClass();
                            Map.Entry entry = (Map.Entry) obj3;
                            Object value = entry.getValue();
                            value.getClass();
                            int iIntValue2 = ((Number) value).intValue();
                            if (iIntValue2 >= iIntValue) {
                                entry.setValue(Integer.valueOf(iIntValue2 - 1));
                            }
                        }
                    }
                    if (!dropDownList.l) {
                        dropDownList.getPreferences().edit().putBoolean(nr0Var.h, true).apply();
                    }
                    int childCount = linearLayout.getChildCount();
                    TextView textView = dropDownList.d;
                    if (childCount >= 1) {
                        View viewFindViewById = linearLayout.getChildAt(0).findViewById(R.id.title);
                        viewFindViewById.getClass();
                        textView.setText(((TextView) viewFindViewById).getText());
                    } else {
                        textView.setText("");
                        dropDownList.setVisibility(dropDownList.m ? 4 : 8);
                    }
                    dropDownList.e.setText(String.valueOf(childCount));
                    return;
                }
                return;
            default:
                ViewGroup viewGroup = (ViewGroup) obj2;
                View view = (View) obj;
                int measuredWidth = viewGroup.getMeasuredWidth();
                int measuredHeight = viewGroup.getMeasuredHeight();
                if (measuredWidth >= measuredHeight) {
                    measuredWidth = measuredHeight;
                }
                if (measuredWidth <= i2) {
                    i2 = measuredWidth;
                }
                view.getLayoutParams().width = i2;
                view.getLayoutParams().height = i2;
                view.setVisibility(0);
                view.requestLayout();
                return;
        }
    }

    public /* synthetic */ la(Object obj, int i, int i2, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
