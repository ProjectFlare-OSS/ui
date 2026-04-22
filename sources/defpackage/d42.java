package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d42 extends y75 {
    public final j52 d;
    public final Rect e;

    /* JADX WARN: Illegal instructions before constructor call */
    public d42(Context context) {
        TypedValue typedValueZ = k85.z(context, R.attr.materialAlertDialogTheme);
        int i = typedValueZ == null ? 0 : typedValueZ.data;
        Context contextS = qg0.S(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        contextS = i != 0 ? new de0(contextS, i) : contextS;
        TypedValue typedValueZ2 = k85.z(context, R.attr.materialAlertDialogTheme);
        super(contextS, typedValueZ2 == null ? 0 : typedValueZ2.data);
        ContextThemeWrapper contextThemeWrapper = ((wa) this.c).a;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        jw.g(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = zz2.n;
        jw.i(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        int layoutDirection = contextThemeWrapper.getResources().getConfiguration().getLayoutDirection();
        this.e = new Rect(layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize2, layoutDirection != 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize4);
        int iR = n95.r(R.attr.colorSurface, contextThemeWrapper, d42.class.getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color = typedArrayObtainStyledAttributes2.getColor(4, iR);
        typedArrayObtainStyledAttributes2.recycle();
        j52 j52Var = new j52(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        j52Var.o(contextThemeWrapper);
        j52Var.s(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(((wa) this.c).a.getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                j52Var.setShapeAppearanceModel(j52Var.b.a.a(dimension));
            }
        }
        this.d = j52Var;
    }

    @Override // defpackage.y75
    public final ab d() {
        ab abVarD = super.d();
        Window window = abVarD.getWindow();
        View decorView = window.getDecorView();
        j52 j52Var = this.d;
        if (j52Var != null) {
            j52Var.r(decorView.getElevation());
        }
        Rect rect = this.e;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) j52Var, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new el1(abVarD, rect));
        return abVarD;
    }

    @Override // defpackage.y75
    public final void m(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.m(null, null);
    }

    public final void r(int i) {
        wa waVar = (wa) this.c;
        waVar.f = waVar.a.getText(i);
    }

    public final void s(CharSequence[] charSequenceArr, boolean[] zArr, jl jlVar) {
        super.l(charSequenceArr, zArr, jlVar);
    }

    public final void t(int i, DialogInterface.OnClickListener onClickListener) {
        wa waVar = (wa) this.c;
        waVar.i = waVar.a.getText(i);
        waVar.j = onClickListener;
    }

    public final void u(int i, DialogInterface.OnClickListener onClickListener) {
        wa waVar = (wa) this.c;
        waVar.k = waVar.a.getText(i);
        waVar.l = onClickListener;
    }

    public final void v(int i, DialogInterface.OnClickListener onClickListener) {
        wa waVar = (wa) this.c;
        waVar.g = waVar.a.getText(i);
        waVar.h = onClickListener;
    }

    public final void w(n nVar) {
        super.m("Play Store", nVar);
    }

    public final void x(CharSequence[] charSequenceArr, int i, n nVar) {
        super.n(charSequenceArr, i, nVar);
    }

    public final void y(int i) {
        wa waVar = (wa) this.c;
        waVar.d = waVar.a.getText(i);
    }
}
