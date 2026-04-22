package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c71 implements LayoutInflater.Factory2 {
    public final m71 a;

    public c71(m71 m71Var) {
        this.a = m71Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        w71 w71VarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        m71 m71Var = this.a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, m71Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r03.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = w61.class.isAssignableFrom(h71.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    w61 w61VarB = resourceId != -1 ? m71Var.B(resourceId) : null;
                    if (w61VarB == null && string != null) {
                        w61VarB = m71Var.C(string);
                    }
                    if (w61VarB == null && id != -1) {
                        w61VarB = m71Var.B(id);
                    }
                    if (w61VarB == null) {
                        h71 h71VarE = m71Var.E();
                        context.getClassLoader();
                        w61VarB = h71VarE.a(attributeValue);
                        w61VarB.m = true;
                        w61VarB.v = resourceId != 0 ? resourceId : id;
                        w61VarB.w = id;
                        w61VarB.x = string;
                        w61VarB.n = true;
                        w61VarB.r = m71Var;
                        y61 y61Var = m71Var.t;
                        w61VarB.s = y61Var;
                        z61 z61Var = y61Var.g;
                        w61VarB.C = true;
                        if ((y61Var == null ? null : y61Var.f) != null) {
                            w61VarB.C = true;
                        }
                        w71VarF = m71Var.a(w61VarB);
                        if (m71.H(2)) {
                            Log.v("FragmentManager", "Fragment " + w61VarB + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (w61VarB.n) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        w61VarB.n = true;
                        w61VarB.r = m71Var;
                        y61 y61Var2 = m71Var.t;
                        w61VarB.s = y61Var2;
                        z61 z61Var2 = y61Var2.g;
                        w61VarB.C = true;
                        if ((y61Var2 == null ? null : y61Var2.f) != null) {
                            w61VarB.C = true;
                        }
                        w71VarF = m71Var.f(w61VarB);
                        if (m71.H(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + w61VarB + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    x71 x71Var = y71.a;
                    y71.b(new s71(w61VarB, "Attempting to use <fragment> tag to add fragment " + w61VarB + " to container " + viewGroup));
                    y71.a(w61VarB).getClass();
                    w61VarB.D = viewGroup;
                    w71VarF.k();
                    w71VarF.j();
                    View view2 = w61VarB.E;
                    if (view2 == null) {
                        xw.p(s82.q("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (w61VarB.E.getTag() == null) {
                        w61VarB.E.setTag(string);
                    }
                    w61VarB.E.addOnAttachStateChangeListener(new b71(this, w71VarF));
                    return w61VarB.E;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
