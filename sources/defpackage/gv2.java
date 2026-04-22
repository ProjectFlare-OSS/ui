package defpackage;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv2 extends w61 {
    public lv2 W;
    public RecyclerView X;
    public boolean Y;
    public boolean Z;
    public final fv2 V = new fv2(this);
    public int a0 = R.layout.preference_list_fragment;
    public final ju b0 = new ju(this, Looper.getMainLooper());
    public final cd c0 = new cd(19, this);

    @Override // defpackage.w61
    public void F(Bundle bundle) {
        super.F(bundle);
        TypedValue typedValue = new TypedValue();
        W().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.PreferenceThemeOverlay;
        }
        W().getTheme().applyStyle(i, false);
        lv2 lv2Var = new lv2(W());
        this.W = lv2Var;
        lv2Var.j = this;
        Bundle bundle2 = this.f;
        d0(bundle2 != null ? bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = W().obtainStyledAttributes(null, s03.h, R.attr.preferenceFragmentCompatStyle, 0);
        this.a0 = typedArrayObtainStyledAttributes.getResourceId(0, this.a0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(W());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.a0, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            xw.p("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!W().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            W();
            recyclerView.setLayoutManager(new LinearLayoutManager(false));
            recyclerView.setAccessibilityDelegateCompat(new mv2(recyclerView));
        }
        this.X = recyclerView;
        fv2 fv2Var = this.V;
        recyclerView.h(fv2Var);
        if (drawable != null) {
            fv2Var.getClass();
            fv2Var.b = drawable.getIntrinsicHeight();
        } else {
            fv2Var.b = 0;
        }
        fv2Var.a = drawable;
        gv2 gv2Var = fv2Var.d;
        RecyclerView recyclerView2 = gv2Var.X;
        if (recyclerView2.q.size() != 0) {
            a aVar = recyclerView2.n;
            if (aVar != null) {
                aVar.m("Cannot invalidate item decorations during a scroll or layout");
            }
            recyclerView2.T();
            recyclerView2.requestLayout();
        }
        if (dimensionPixelSize != -1) {
            fv2Var.b = dimensionPixelSize;
            RecyclerView recyclerView3 = gv2Var.X;
            if (recyclerView3.q.size() != 0) {
                a aVar2 = recyclerView3.n;
                if (aVar2 != null) {
                    aVar2.m("Cannot invalidate item decorations during a scroll or layout");
                }
                recyclerView3.T();
                recyclerView3.requestLayout();
            }
        }
        fv2Var.c = z;
        if (this.X.getParent() == null) {
            viewGroup2.addView(this.X);
        }
        this.b0.post(this.c0);
        return viewInflate;
    }

    @Override // defpackage.w61
    public final void I() {
        cd cdVar = this.c0;
        ju juVar = this.b0;
        juVar.removeCallbacks(cdVar);
        juVar.removeMessages(1);
        if (this.Y) {
            this.X.setAdapter(null);
            PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
            if (preferenceScreen != null) {
                preferenceScreen.w();
            }
        }
        this.X = null;
        this.C = true;
    }

    @Override // defpackage.w61
    public final void P(Bundle bundle) {
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.i(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // defpackage.w61
    public final void Q() {
        this.C = true;
        lv2 lv2Var = this.W;
        lv2Var.h = this;
        lv2Var.i = this;
    }

    @Override // defpackage.w61
    public final void R() {
        this.C = true;
        lv2 lv2Var = this.W;
        lv2Var.h = null;
        lv2Var.i = null;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = (PreferenceScreen) this.W.g) != null) {
            preferenceScreen2.f(bundle2);
        }
        if (this.Y && (preferenceScreen = (PreferenceScreen) this.W.g) != null) {
            this.X.setAdapter(new jv2(preferenceScreen));
            preferenceScreen.s();
        }
        this.Z = true;
    }

    public final Preference c0(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        lv2 lv2Var = this.W;
        if (lv2Var == null || (preferenceScreen = (PreferenceScreen) lv2Var.g) == null) {
            return null;
        }
        return preferenceScreen.L(charSequence);
    }

    public abstract void d0(String str);

    public final void e0(PreferenceScreen preferenceScreen) {
        lv2 lv2Var = this.W;
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) lv2Var.g;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.w();
            }
            lv2Var.g = preferenceScreen;
            this.Y = true;
            if (this.Z) {
                ju juVar = this.b0;
                if (juVar.hasMessages(1)) {
                    return;
                }
                juVar.obtainMessage(1).sendToTarget();
            }
        }
    }

    public final void f0(int i, String str) {
        lv2 lv2Var = this.W;
        if (lv2Var == null) {
            ki4.g("This should be called after super.onCreate.");
            return;
        }
        PreferenceScreen preferenceScreenE = lv2Var.e(W(), i, null);
        PreferenceScreen preferenceScreen = preferenceScreenE;
        if (str != null) {
            Preference preferenceL = preferenceScreenE.L(str);
            boolean z = preferenceL instanceof PreferenceScreen;
            preferenceScreen = preferenceL;
            if (!z) {
                xw.l(s82.q("Preference object with key ", str, " is not a PreferenceScreen"));
                return;
            }
        }
        e0(preferenceScreen);
    }
}
