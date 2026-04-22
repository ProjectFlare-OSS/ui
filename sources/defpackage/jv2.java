package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jv2 extends p23 {
    public final PreferenceGroup d;
    public ArrayList e;
    public ArrayList f;
    public final ArrayList g;
    public final cd i = new cd(21, this);
    public final Handler h = new Handler(Looper.getMainLooper());

    public jv2(PreferenceGroup preferenceGroup) {
        this.d = preferenceGroup;
        preferenceGroup.F = this;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            q(((PreferenceScreen) preferenceGroup).U);
        } else {
            q(true);
        }
        u();
    }

    @Override // defpackage.p23
    public final int a() {
        return this.f.size();
    }

    @Override // defpackage.p23
    public final long b(int i) {
        if (this.b) {
            return t(i).j();
        }
        return -1L;
    }

    @Override // defpackage.p23
    public final int c(int i) {
        iv2 iv2Var = new iv2(t(i));
        ArrayList arrayList = this.g;
        int iIndexOf = arrayList.indexOf(iv2Var);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(iv2Var);
        return size;
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        ov2 ov2Var = (ov2) o33Var;
        Preference preferenceT = t(i);
        ColorStateList colorStateList = ov2Var.v;
        View view = ov2Var.a;
        Drawable background = view.getBackground();
        Drawable drawable = ov2Var.u;
        if (background != drawable) {
            WeakHashMap weakHashMap = s94.a;
            view.setBackground(drawable);
        }
        TextView textView = (TextView) ov2Var.s(R.id.title);
        if (textView != null && colorStateList != null && !textView.getTextColors().equals(colorStateList)) {
            textView.setTextColor(colorStateList);
        }
        preferenceT.u(ov2Var);
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        iv2 iv2Var = (iv2) this.g.get(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, s03.a);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = rx.y(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(iv2Var.a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap weakHashMap = s94.a;
            viewInflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i2 = iv2Var.b;
            if (i2 != 0) {
                layoutInflaterFrom.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new ov2(viewInflate);
    }

    public final ArrayList r(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = preferenceGroup.O.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            CharSequence string = null;
            if (i >= size) {
                int i3 = preferenceGroup.S;
                if (i3 != Integer.MAX_VALUE && i2 > i3) {
                    Context context = preferenceGroup.a;
                    long j = preferenceGroup.c;
                    zx0 zx0Var = new zx0(context, null);
                    zx0Var.D = com.tombayley.volumepanel.R.layout.expand_button;
                    Context context2 = zx0Var.a;
                    Drawable drawableY = rx.y(context2, com.tombayley.volumepanel.R.drawable.ic_arrow_down_24dp);
                    if (zx0Var.j != drawableY) {
                        zx0Var.j = drawableY;
                        zx0Var.i = 0;
                        zx0Var.q();
                    }
                    zx0Var.i = com.tombayley.volumepanel.R.drawable.ic_arrow_down_24dp;
                    String string2 = context2.getString(com.tombayley.volumepanel.R.string.expand_button_title);
                    if (!TextUtils.equals(string2, zx0Var.g)) {
                        zx0Var.g = string2;
                        zx0Var.q();
                    }
                    if (999 != zx0Var.f) {
                        zx0Var.f = 999;
                        jv2 jv2Var = zx0Var.F;
                        if (jv2Var != null) {
                            Handler handler = jv2Var.h;
                            cd cdVar = jv2Var.i;
                            handler.removeCallbacks(cdVar);
                            handler.post(cdVar);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        Preference preference = (Preference) obj;
                        CharSequence charSequence = preference.g;
                        boolean z = preference instanceof PreferenceGroup;
                        if (z && !TextUtils.isEmpty(charSequence)) {
                            arrayList3.add((PreferenceGroup) preference);
                        }
                        if (arrayList3.contains(preference.H)) {
                            if (z) {
                                arrayList3.add((PreferenceGroup) preference);
                            }
                        } else if (!TextUtils.isEmpty(charSequence)) {
                            string = string == null ? charSequence : context2.getString(com.tombayley.volumepanel.R.string.summary_collapsed_preference_list, string, charSequence);
                        }
                    }
                    zx0Var.G(string);
                    zx0Var.M = j + 1000000;
                    zx0Var.e = new l92(17, this, preferenceGroup, false);
                    arrayList.add(zx0Var);
                }
                return arrayList;
            }
            Preference preferenceM = preferenceGroup.M(i);
            if (preferenceM.v) {
                int i5 = preferenceGroup.S;
                if (i5 == Integer.MAX_VALUE || i2 < i5) {
                    arrayList.add(preferenceM);
                } else {
                    arrayList2.add(preferenceM);
                }
                if (preferenceM instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (preferenceGroup.S != Integer.MAX_VALUE && preferenceGroup2.S != Integer.MAX_VALUE) {
                            xw.p("Nesting an expandable group inside of another expandable group is not supported!");
                            return null;
                        }
                        ArrayList arrayListR = r(preferenceGroup2);
                        int size3 = arrayListR.size();
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj2 = arrayListR.get(i6);
                            i6++;
                            Preference preference2 = (Preference) obj2;
                            int i7 = preferenceGroup.S;
                            if (i7 == Integer.MAX_VALUE || i2 < i7) {
                                arrayList.add(preference2);
                            } else {
                                arrayList2.add(preference2);
                            }
                            i2++;
                        }
                    }
                } else {
                    i2++;
                }
            }
            i++;
        }
    }

    public final void s(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.O);
        }
        int size = preferenceGroup.O.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceM = preferenceGroup.M(i);
            arrayList.add(preferenceM);
            iv2 iv2Var = new iv2(preferenceM);
            if (!this.g.contains(iv2Var)) {
                this.g.add(iv2Var);
            }
            if (preferenceM instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    s(arrayList, preferenceGroup2);
                }
            }
            preferenceM.F = this;
        }
    }

    public final Preference t(int i) {
        if (i < 0 || i >= this.f.size()) {
            return null;
        }
        return (Preference) this.f.get(i);
    }

    public final void u() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Preference) obj).F = null;
        }
        ArrayList arrayList2 = new ArrayList(this.e.size());
        this.e = arrayList2;
        PreferenceGroup preferenceGroup = this.d;
        s(arrayList2, preferenceGroup);
        this.f = r(preferenceGroup);
        d();
        ArrayList arrayList3 = this.e;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            ((Preference) obj2).getClass();
        }
    }
}
