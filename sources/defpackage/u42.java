package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u42 {
    public final MaterialButton a;
    public ni3 b;
    public xp3 c;
    public g7 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public PorterDuff.Mode k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public j52 o;
    public boolean s;
    public RippleDrawable u;
    public int v;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean t = true;

    public u42(MaterialButton materialButton, ni3 ni3Var) {
        this.a = materialButton;
        this.b = ni3Var;
    }

    public final j52 a(boolean z) {
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (j52) ((LayerDrawable) ((InsetDrawable) this.u.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void b(int i, int i2) {
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.g;
        int i4 = this.h;
        this.h = i2;
        this.g = i;
        if (!this.q) {
            c();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void c() {
        j52 j52Var = new j52(this.b);
        xp3 xp3Var = this.c;
        if (xp3Var != null) {
            j52Var.q(xp3Var);
        }
        g7 g7Var = this.d;
        if (g7Var != null) {
            j52Var.E = g7Var;
        }
        MaterialButton materialButton = this.a;
        j52Var.o(materialButton.getContext());
        j52Var.setTintList(this.l);
        PorterDuff.Mode mode = this.k;
        if (mode != null) {
            j52Var.setTintMode(mode);
        }
        float f = this.j;
        ColorStateList colorStateList = this.m;
        j52Var.z(f);
        j52Var.x(colorStateList);
        j52 j52Var2 = new j52(this.b);
        xp3 xp3Var2 = this.c;
        if (xp3Var2 != null) {
            j52Var2.q(xp3Var2);
        }
        j52Var2.setTint(0);
        float f2 = this.j;
        int iA = this.p ? n95.A(materialButton.getContext(), k85.C(materialButton, R.attr.colorSurface)) : 0;
        j52Var2.z(f2);
        j52Var2.x(ColorStateList.valueOf(iA));
        j52 j52Var3 = new j52(this.b);
        this.o = j52Var3;
        xp3 xp3Var3 = this.c;
        if (xp3Var3 != null) {
            j52Var3.q(xp3Var3);
        }
        this.o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(h83.b(this.n), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{j52Var2, j52Var}), this.e, this.g, this.f, this.h), this.o);
        this.u = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        j52 j52VarA = a(false);
        if (j52VarA != null) {
            j52VarA.r(this.v);
            j52VarA.setState(materialButton.getDrawableState());
        }
    }

    public final void d() {
        pj3 pj3Var;
        j52 j52VarA = a(false);
        if (j52VarA != null) {
            j52VarA.w(this.b);
            xp3 xp3Var = this.c;
            if (xp3Var != null) {
                j52VarA.q(xp3Var);
            }
        }
        j52 j52VarA2 = a(true);
        if (j52VarA2 != null) {
            j52VarA2.w(this.b);
            xp3 xp3Var2 = this.c;
            if (xp3Var2 != null) {
                j52VarA2.q(xp3Var2);
            }
        }
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            pj3Var = null;
        } else {
            int numberOfLayers = this.u.getNumberOfLayers();
            RippleDrawable rippleDrawable2 = this.u;
            pj3Var = numberOfLayers > 2 ? (pj3) rippleDrawable2.getDrawable(2) : (pj3) rippleDrawable2.getDrawable(1);
        }
        if (pj3Var != null) {
            boolean z = pj3Var instanceof j52;
            ni3 ni3Var = this.b;
            if (!z) {
                pj3Var.setShapeAppearanceModel(ni3Var.d());
                return;
            }
            j52 j52Var = (j52) pj3Var;
            j52Var.w(ni3Var);
            xp3 xp3Var3 = this.c;
            if (xp3Var3 != null) {
                j52Var.q(xp3Var3);
            }
        }
    }

    public final void e() {
        int iA = 0;
        j52 j52VarA = a(false);
        j52 j52VarA2 = a(true);
        if (j52VarA != null) {
            float f = this.j;
            ColorStateList colorStateList = this.m;
            j52VarA.z(f);
            j52VarA.x(colorStateList);
            if (j52VarA2 != null) {
                float f2 = this.j;
                if (this.p) {
                    MaterialButton materialButton = this.a;
                    iA = n95.A(materialButton.getContext(), k85.C(materialButton, R.attr.colorSurface));
                }
                j52VarA2.z(f2);
                j52VarA2.x(ColorStateList.valueOf(iA));
            }
        }
    }
}
