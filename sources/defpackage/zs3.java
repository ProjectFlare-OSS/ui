package defpackage;

import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.service.ui.sliders.StyleHorizontalEmoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zs3 implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zs3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        e33 recycledViewPool;
        om3 sliderListener;
        e33 recycledViewPool2;
        int i = this.a;
        int i2 = 0;
        y44 y44Var = y44.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ft3 ft3Var = (ft3) obj2;
                if (((Boolean) obj).booleanValue()) {
                    jt3 jt3Var = ft3Var.a0;
                    jt3Var.f = true;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : jt3Var.d) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            ei4.A();
                            throw null;
                        }
                        ay1 ay1Var = (ay1) obj3;
                        int i4 = ay1Var.a;
                        if (i4 == 1) {
                            xx1 xx1Var = ay1Var.b;
                            xx1Var.getClass();
                            if (xx1Var.c != xs3.a) {
                                jt3Var.e(i2);
                            }
                        } else if (i4 == 6) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                        i2 = i3;
                    }
                    RecyclerView recyclerView = jt3Var.g;
                    if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
                        recycledViewPool.a();
                    }
                    Iterator it = new w73(arrayList).iterator();
                    while (true) {
                        ListIterator listIterator = (ListIterator) ((v73) it).b;
                        if (listIterator.hasPrevious()) {
                            int iIntValue = ((Number) listIterator.previous()).intValue();
                            jt3Var.d.remove(iIntValue);
                            jt3Var.h(iIntValue);
                        } else {
                            ft3Var.b0.clear();
                            ft3Var.c0.clear();
                        }
                    }
                }
                return y44Var;
            case 1:
                StyleHorizontalEmoji styleHorizontalEmoji = (StyleHorizontalEmoji) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                if (styleHorizontalEmoji.d && styleHorizontalEmoji.c && (sliderListener = styleHorizontalEmoji.getSliderListener()) != null) {
                    sliderListener.b((int) (fFloatValue * 100.0f), styleHorizontalEmoji.c);
                }
                return y44Var;
            case 2:
                it3 it3Var = (it3) obj2;
                if (((Boolean) obj).booleanValue()) {
                    pw2 pw2Var = it3Var.Y;
                    if (pw2Var == null) {
                        um1.w("adapter");
                        throw null;
                    }
                    pw2Var.k = true;
                    ArrayList arrayList2 = new ArrayList();
                    LinkedList linkedList = pw2Var.d;
                    for (Object obj4 : linkedList) {
                        int i5 = i2 + 1;
                        if (i2 < 0) {
                            ei4.A();
                            throw null;
                        }
                        qw2 qw2Var = (qw2) obj4;
                        int i6 = qw2Var.a;
                        if (i6 == 0) {
                            Object obj5 = qw2Var.b;
                            obj5.getClass();
                            if (((yy3) obj5).f) {
                                pw2Var.e(i2);
                            }
                        } else if (i6 == 3 || i6 == 4) {
                            arrayList2.add(Integer.valueOf(i2));
                        }
                        i2 = i5;
                    }
                    RecyclerView recyclerView2 = pw2Var.l;
                    if (recyclerView2 != null && (recycledViewPool2 = recyclerView2.getRecycledViewPool()) != null) {
                        recycledViewPool2.a();
                    }
                    Iterator it2 = new w73(arrayList2).iterator();
                    while (true) {
                        ListIterator listIterator2 = (ListIterator) ((v73) it2).b;
                        if (listIterator2.hasPrevious()) {
                            int iIntValue2 = ((Number) listIterator2.previous()).intValue();
                            linkedList.remove(iIntValue2);
                            pw2Var.h(iIntValue2);
                        }
                    }
                }
                return y44Var;
            case 3:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                vo2Var.setPanelPositionSide((sn2) obj2);
                return y44Var;
            default:
                qt3 qt3Var = (qt3) obj2;
                if (((Boolean) obj).booleanValue()) {
                    PreferenceScreen preferenceScreen = (PreferenceScreen) qt3Var.W.g;
                    preferenceScreen.getClass();
                    ju0.z(preferenceScreen);
                }
                return y44Var;
        }
    }
}
