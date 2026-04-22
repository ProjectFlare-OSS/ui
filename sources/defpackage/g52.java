package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g52 extends bj {
    public static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList e;
    public boolean f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int iA = n95.A(getContext(), k85.C(this, com.tombayley.volumepanel.R.attr.colorControlActivated));
            int iA2 = n95.A(getContext(), k85.C(this, com.tombayley.volumepanel.R.attr.colorOnSurface));
            int iA3 = n95.A(getContext(), k85.C(this, com.tombayley.volumepanel.R.attr.colorSurface));
            this.e = new ColorStateList(g, new int[]{n95.z(iA3, 1.0f, iA), n95.z(iA3, 0.54f, iA2), n95.z(iA3, 0.38f, iA2), n95.z(iA3, 0.38f, iA2)});
        }
        return this.e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
