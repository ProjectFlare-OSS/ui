package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import com.tombayley.volumepanel.R;
import defpackage.ov2;
import defpackage.t83;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, t83.o(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    public final boolean I() {
        return !super.p();
    }

    @Override // androidx.preference.Preference
    public final boolean p() {
        return false;
    }

    @Override // androidx.preference.Preference
    public final void u(ov2 ov2Var) {
        super.u(ov2Var);
        if (Build.VERSION.SDK_INT >= 28) {
            ov2Var.a.setAccessibilityHeading(true);
        }
    }
}
