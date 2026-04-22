package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import defpackage.cd;
import defpackage.gv2;
import defpackage.h71;
import defpackage.i4;
import defpackage.jv2;
import defpackage.lv2;
import defpackage.m71;
import defpackage.ov2;
import defpackage.pk4;
import defpackage.rp;
import defpackage.rx;
import defpackage.s03;
import defpackage.s94;
import defpackage.t83;
import defpackage.w61;
import defpackage.xu2;
import defpackage.xw;
import defpackage.yu2;
import defpackage.zu2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public int E;
    public jv2 F;
    public ArrayList G;
    public PreferenceGroup H;
    public boolean I;
    public yu2 J;
    public zu2 K;
    public final i4 L;
    public final Context a;
    public lv2 b;
    public long c;
    public boolean d;
    public xu2 e;
    public int f;
    public CharSequence g;
    public CharSequence h;
    public int i;
    public Drawable j;
    public final String k;
    public Intent l;
    public final String m;
    public Bundle n;
    public boolean o;
    public final boolean p;
    public boolean q;
    public final String r;
    public final Object s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f = Integer.MAX_VALUE;
        this.o = true;
        this.p = true;
        this.q = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.z = true;
        this.C = true;
        this.D = R.layout.preference;
        this.L = new i4(3, this);
        this.a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.g, i, i2);
        this.i = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.k = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.g = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.h = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.m = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.D = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.E = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.o = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.p = z;
        this.q = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.r = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.w = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z));
        this.x = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.s = x(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.s = x(typedArrayObtainStyledAttributes, 11);
        }
        this.C = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.y = zHasValue;
        if (zHasValue) {
            this.z = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.A = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.v = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.B = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void F(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                F(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public void A(Object obj) {
    }

    public void B(View view) {
        w61 w61Var;
        String str;
        if (p() && this.p) {
            v();
            xu2 xu2Var = this.e;
            if (xu2Var != null) {
                xu2Var.d(this);
                return;
            }
            lv2 lv2Var = this.b;
            if (lv2Var == null || (w61Var = (gv2) lv2Var.h) == null || (str = this.m) == null) {
                Intent intent = this.l;
                if (intent != null) {
                    this.a.startActivity(intent);
                    return;
                }
                return;
            }
            for (w61 w61Var2 = w61Var; w61Var2 != null; w61Var2 = w61Var2.u) {
            }
            Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
            m71 m71VarT = w61Var.t();
            if (this.n == null) {
                this.n = new Bundle();
            }
            Bundle bundle = this.n;
            h71 h71VarE = m71VarT.E();
            w61Var.V().getClassLoader();
            w61 w61VarA = h71VarE.a(str);
            w61VarA.a0(bundle);
            w61VarA.b0(w61Var);
            rp rpVar = new rp(m71VarT);
            int id = ((View) w61Var.Y().getParent()).getId();
            if (id == 0) {
                xw.l("Must use non-zero containerViewId");
                return;
            }
            rpVar.f(id, w61VarA, null, 2);
            if (!rpVar.h) {
                xw.p("This FragmentTransaction is not allowed to be added to the back stack.");
                return;
            }
            rpVar.g = true;
            rpVar.i = null;
            rpVar.d(false);
        }
    }

    public final void C(boolean z) {
        if (J() && z != k(!z)) {
            SharedPreferences.Editor editorC = this.b.c();
            editorC.putBoolean(this.k, z);
            if (this.b.a) {
                return;
            }
            editorC.apply();
        }
    }

    public final boolean D(int i) {
        if (!J()) {
            return false;
        }
        if (i != l(~i)) {
            SharedPreferences.Editor editorC = this.b.c();
            editorC.putInt(this.k, i);
            if (!this.b.a) {
                editorC.apply();
            }
        }
        return true;
    }

    public final void E(String str) {
        if (J() && !TextUtils.equals(str, m(null))) {
            SharedPreferences.Editor editorC = this.b.c();
            editorC.putString(this.k, str);
            if (this.b.a) {
                return;
            }
            editorC.apply();
        }
    }

    public void G(CharSequence charSequence) {
        if (this.K != null) {
            xw.p("Preference already has a SummaryProvider set.");
        } else {
            if (TextUtils.equals(this.h, charSequence)) {
                return;
            }
            this.h = charSequence;
            q();
        }
    }

    public final void H(boolean z) {
        if (this.v != z) {
            this.v = z;
            jv2 jv2Var = this.F;
            if (jv2Var != null) {
                Handler handler = jv2Var.h;
                cd cdVar = jv2Var.i;
                handler.removeCallbacks(cdVar);
                handler.post(cdVar);
            }
        }
    }

    public boolean I() {
        return !p();
    }

    public final boolean J() {
        return (this.b == null || !this.q || TextUtils.isEmpty(this.k)) ? false : true;
    }

    public final void K() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.r;
        if (str != null) {
            lv2 lv2Var = this.b;
            Preference preferenceL = null;
            if (lv2Var != null && (preferenceScreen = (PreferenceScreen) lv2Var.g) != null) {
                preferenceL = preferenceScreen.L(str);
            }
            if (preferenceL == null || (arrayList = preferenceL.G) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i = this.f;
        int i2 = preference2.f;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.g;
        CharSequence charSequence2 = preference2.g;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.g.toString());
    }

    public void f(Bundle bundle) {
        Parcelable parcelable;
        String str = this.k;
        if (TextUtils.isEmpty(str) || (parcelable = bundle.getParcelable(str)) == null) {
            return;
        }
        this.I = false;
        y(parcelable);
        if (this.I) {
            return;
        }
        xw.p("Derived class did not call super.onRestoreInstanceState()");
    }

    public void i(Bundle bundle) {
        String str = this.k;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.I = false;
        Parcelable parcelableZ = z();
        if (!this.I) {
            xw.p("Derived class did not call super.onSaveInstanceState()");
        } else if (parcelableZ != null) {
            bundle.putParcelable(str, parcelableZ);
        }
    }

    public long j() {
        return this.c;
    }

    public final boolean k(boolean z) {
        return !J() ? z : this.b.d().getBoolean(this.k, z);
    }

    public final int l(int i) {
        return !J() ? i : this.b.d().getInt(this.k, i);
    }

    public final String m(String str) {
        return !J() ? str : this.b.d().getString(this.k, str);
    }

    public final SharedPreferences n() {
        lv2 lv2Var = this.b;
        if (lv2Var != null) {
            return lv2Var.d();
        }
        return null;
    }

    public CharSequence o() {
        zu2 zu2Var = this.K;
        return zu2Var != null ? zu2Var.d(this) : this.h;
    }

    public boolean p() {
        return this.o && this.t && this.u;
    }

    public void q() {
        int iIndexOf;
        jv2 jv2Var = this.F;
        if (jv2Var == null || (iIndexOf = jv2Var.f.indexOf(this)) == -1) {
            return;
        }
        jv2Var.a.d(iIndexOf, 1, this);
    }

    public void r(boolean z) {
        ArrayList arrayList = this.G;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Preference preference = (Preference) arrayList.get(i);
            if (preference.t == z) {
                preference.t = !z;
                preference.r(preference.I());
                preference.q();
            }
        }
    }

    public void s() {
        PreferenceScreen preferenceScreen;
        String str = this.r;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lv2 lv2Var = this.b;
        Preference preferenceL = null;
        if (lv2Var != null && (preferenceScreen = (PreferenceScreen) lv2Var.g) != null) {
            preferenceL = preferenceScreen.L(str);
        }
        if (preferenceL == null) {
            StringBuilder sbS = pk4.s("Dependency \"", str, "\" not found for preference \"");
            sbS.append(this.k);
            sbS.append("\" (title: \"");
            sbS.append((Object) this.g);
            sbS.append("\"");
            throw new IllegalStateException(sbS.toString());
        }
        if (preferenceL.G == null) {
            preferenceL.G = new ArrayList();
        }
        preferenceL.G.add(this);
        boolean zI = preferenceL.I();
        if (this.t == zI) {
            this.t = !zI;
            r(I());
            q();
        }
    }

    public final void t(lv2 lv2Var) {
        long j;
        this.b = lv2Var;
        if (!this.d) {
            synchronized (lv2Var) {
                j = lv2Var.b;
                lv2Var.b = 1 + j;
            }
            this.c = j;
        }
        if (J() && n().contains(this.k)) {
            A(null);
            return;
        }
        Object obj = this.s;
        if (obj != null) {
            A(obj);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.g;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceO = o();
        if (!TextUtils.isEmpty(charSequenceO)) {
            sb.append(charSequenceO);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public void u(ov2 ov2Var) {
        Integer numValueOf;
        View view = ov2Var.a;
        view.setOnClickListener(this.L);
        view.setId(0);
        TextView textView = (TextView) ov2Var.s(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceO = o();
            if (TextUtils.isEmpty(charSequenceO)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceO);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) ov2Var.s(android.R.id.title);
        boolean z = this.p;
        if (textView2 != null) {
            CharSequence charSequence = this.g;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.y) {
                    textView2.setSingleLine(this.z);
                }
                if (!z && p() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) ov2Var.s(android.R.id.icon);
        boolean z2 = this.A;
        if (imageView != null) {
            int i = this.i;
            if (i != 0 || this.j != null) {
                if (this.j == null) {
                    this.j = rx.y(this.a, i);
                }
                Drawable drawable = this.j;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.j != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z2 ? 4 : 8);
            }
        }
        View viewS = ov2Var.s(R.id.icon_frame);
        if (viewS == null) {
            viewS = ov2Var.s(android.R.id.icon_frame);
        }
        if (viewS != null) {
            if (this.j != null) {
                viewS.setVisibility(0);
            } else {
                viewS.setVisibility(z2 ? 4 : 8);
            }
        }
        if (this.C) {
            F(view, p());
        } else {
            F(view, true);
        }
        view.setFocusable(z);
        view.setClickable(z);
        ov2Var.x = this.w;
        ov2Var.y = this.x;
        boolean z3 = this.B;
        if (z3 && this.J == null) {
            this.J = new yu2(this);
        }
        view.setOnCreateContextMenuListener(z3 ? this.J : null);
        view.setLongClickable(z3);
        if (!z3 || z) {
            return;
        }
        WeakHashMap weakHashMap = s94.a;
        view.setBackground(null);
    }

    public void v() {
    }

    public void w() {
        K();
    }

    public Object x(TypedArray typedArray, int i) {
        return null;
    }

    public void y(Parcelable parcelable) {
        this.I = true;
        if (parcelable == AbsSavedState.EMPTY_STATE || parcelable == null) {
            return;
        }
        xw.l("Wrong state class -- expecting Preference State");
    }

    public Parcelable z() {
        this.I = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t83.o(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle), 0);
    }
}
