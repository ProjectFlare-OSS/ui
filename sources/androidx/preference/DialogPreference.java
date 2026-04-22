package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import com.tombayley.volumepanel.R;
import defpackage.db2;
import defpackage.gv2;
import defpackage.jd0;
import defpackage.jy1;
import defpackage.lu0;
import defpackage.s03;
import defpackage.t83;
import defpackage.to0;
import defpackage.w61;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public final CharSequence M;
    public final String N;
    public final Drawable O;
    public final String P;
    public final String Q;
    public final int R;

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s03.c, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(9);
        string = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        this.M = string;
        if (string == null) {
            this.M = this.g;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(8);
        this.N = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.O = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        String string3 = typedArrayObtainStyledAttributes.getString(11);
        this.P = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(10);
        this.Q = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        this.R = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void v() {
        to0 db2Var;
        gv2 gv2Var = (gv2) this.b.i;
        if (gv2Var != null) {
            for (w61 w61Var = gv2Var; w61Var != null; w61Var = w61Var.u) {
            }
            if (gv2Var.t().C("androidx.preference.PreferenceFragment.DIALOG") != null) {
                return;
            }
            boolean z = this instanceof EditTextPreference;
            String str = this.k;
            if (z) {
                db2Var = new lu0();
                Bundle bundle = new Bundle(1);
                bundle.putString("key", str);
                db2Var.a0(bundle);
            } else if (this instanceof ListPreference) {
                db2Var = new jy1();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("key", str);
                db2Var.a0(bundle2);
            } else {
                if (!(this instanceof MultiSelectListPreference)) {
                    jd0.e(getClass().getSimpleName(), ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.", "Cannot display dialog for an unknown Preference type: ");
                    return;
                }
                db2Var = new db2();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString("key", str);
                db2Var.a0(bundle3);
            }
            db2Var.b0(gv2Var);
            db2Var.g0(gv2Var.t(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t83.o(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
