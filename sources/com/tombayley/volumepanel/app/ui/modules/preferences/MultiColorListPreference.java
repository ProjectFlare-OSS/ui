package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.preference.Preference;
import com.google.android.flexbox.FlexboxLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import defpackage.d55;
import defpackage.ei4;
import defpackage.nm4;
import defpackage.ov2;
import defpackage.sa2;
import defpackage.so1;
import defpackage.um1;
import defpackage.vv;
import defpackage.x42;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class MultiColorListPreference extends Preference {
    public FlexboxLayout M;
    public FrameLayout N;
    public View O;
    public ArrayList P;
    public Integer Q;
    public int R;
    public Integer S;
    public sa2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        context.getClass();
        this.P = new ArrayList();
        this.R = 99;
        M();
    }

    public final x42 L() {
        Context context = this.a;
        int iF = nm4.f(context, 36, context);
        x42 x42Var = new x42(context);
        x42Var.setCardElevation(0.0f);
        x42Var.setRadius(iF / 2.0f);
        Context context2 = x42Var.getContext();
        context2.getClass();
        TypedValue typedValue = new TypedValue();
        context2.getTheme().resolveAttribute(R.attr.colorVerySoft, typedValue, true);
        x42Var.setStrokeColor(typedValue.data);
        Context context3 = x42Var.getContext();
        context3.getClass();
        x42Var.setStrokeWidth(d55.o(context3, 1));
        Context context4 = x42Var.getContext();
        Context context5 = x42Var.getContext();
        context5.getClass();
        TypedValue typedValue2 = new TypedValue();
        context5.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue2, true);
        x42Var.setForeground(context4.getDrawable(typedValue2.resourceId));
        x42Var.post(new so1(iF, 2, x42Var));
        return x42Var;
    }

    public final void M() {
        this.D = R.layout.preference_multi_color_picker;
        this.S = Integer.valueOf(this.k.hashCode());
    }

    public final void N(ArrayList arrayList, boolean z) {
        this.P = arrayList;
        if (z) {
            SharedPreferences sharedPreferencesN = n();
            sharedPreferencesN.getClass();
            String str = this.k;
            str.getClass();
            um1.u(sharedPreferencesN, str, arrayList);
        }
        P();
    }

    public final void O(View view) {
        this.O = view;
        FrameLayout frameLayout = this.N;
        if (frameLayout == null) {
            return;
        }
        if (frameLayout == null) {
            um1.w("widgetHolder");
            throw null;
        }
        frameLayout.setVisibility(view == null ? 8 : 0);
        FrameLayout frameLayout2 = this.N;
        if (frameLayout2 == null) {
            um1.w("widgetHolder");
            throw null;
        }
        frameLayout2.removeAllViews();
        if (view == null) {
            return;
        }
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(view);
        }
        FrameLayout frameLayout3 = this.N;
        if (frameLayout3 != null) {
            frameLayout3.addView(view);
        } else {
            um1.w("widgetHolder");
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void P() {
        FlexboxLayout flexboxLayout;
        FlexboxLayout flexboxLayout2 = this.M;
        if (flexboxLayout2 != null) {
            flexboxLayout2.removeAllViews();
        }
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        final int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            final int iIntValue = ((Number) obj).intValue();
            if (i < this.R) {
                x42 x42VarL = L();
                x42VarL.setOnClickListener(new View.OnClickListener() { // from class: qa2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MultiColorListPreference multiColorListPreference = this.a;
                        sa2 sa2Var = multiColorListPreference.T;
                        if (sa2Var == null || sa2Var.c()) {
                            multiColorListPreference.Q = Integer.valueOf(i);
                            n60 n60VarL0 = o60.l0();
                            n60VarL0.b = 0;
                            n60VarL0.f = true;
                            Integer num = multiColorListPreference.S;
                            num.getClass();
                            n60VarL0.e = num.intValue();
                            n60VarL0.d = iIntValue;
                            Context context = multiColorListPreference.a;
                            context.getClass();
                            n60VarL0.a().g0(((z61) context).m(), "color-picker-dialog");
                        }
                    }
                });
                x42VarL.setOnLongClickListener(new View.OnLongClickListener() { // from class: ra2
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        MultiColorListPreference multiColorListPreference = this.a;
                        sa2 sa2Var = multiColorListPreference.T;
                        if (sa2Var != null && !sa2Var.c()) {
                            return false;
                        }
                        multiColorListPreference.Q = null;
                        int i4 = 3;
                        so1 so1Var = new so1(i, i4, multiColorListPreference);
                        d42 d42Var = new d42(multiColorListPreference.a);
                        d42Var.v(android.R.string.yes, new n(i4, so1Var));
                        d42Var.t(android.R.string.cancel, null);
                        d42Var.y(R.string.delete_color_confirm);
                        d42Var.o();
                        return true;
                    }
                });
                x42VarL.setCardBackgroundColor(iIntValue);
                FlexboxLayout flexboxLayout3 = this.M;
                if (flexboxLayout3 != null) {
                    flexboxLayout3.addView(x42VarL);
                }
            }
            i = i3;
        }
        if (this.P.size() >= this.R || (flexboxLayout = this.M) == null) {
            return;
        }
        x42 x42VarL2 = L();
        x42VarL2.setHapticFeedbackEnabled(true);
        x42VarL2.setBackgroundColor(0);
        x42VarL2.setOnClickListener(new vv(7, this));
        Context context = this.a;
        int iF = nm4.f(context, 8, context);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setImageResource(R.drawable.ic_add);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorTextSecondary, typedValue, true);
        imageView.setImageTintList(ColorStateList.valueOf(typedValue.data));
        imageView.setPadding(iF, iF, iF, iF);
        x42VarL2.addView(imageView);
        flexboxLayout.addView(x42VarL2);
    }

    public final void h(int i, int i2) {
        Integer num = this.S;
        num.getClass();
        if (num.intValue() != i2) {
            return;
        }
        Integer num2 = this.Q;
        ArrayList arrayList = this.P;
        if (num2 == null) {
            arrayList.add(Integer.valueOf(i));
        } else {
            arrayList.set(num2.intValue(), Integer.valueOf(i));
        }
        SharedPreferences sharedPreferencesN = n();
        sharedPreferencesN.getClass();
        String str = this.k;
        str.getClass();
        um1.u(sharedPreferencesN, str, this.P);
        P();
    }

    @Override // androidx.preference.Preference
    public void u(ov2 ov2Var) {
        super.u(ov2Var);
        View view = ov2Var.a;
        view.getClass();
        ViewGroup viewGroup = (ViewGroup) view;
        this.M = (FlexboxLayout) viewGroup.findViewById(R.id.color_area);
        View viewFindViewById = viewGroup.findViewById(R.id.widget_holder);
        viewFindViewById.getClass();
        this.N = (FrameLayout) viewFindViewById;
        P();
        O(this.O);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.P = new ArrayList();
        this.R = 99;
        M();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.P = new ArrayList();
        this.R = 99;
        M();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorListPreference(Context context) {
        super(context, null);
        context.getClass();
        this.P = new ArrayList();
        this.R = 99;
        M();
    }
}
