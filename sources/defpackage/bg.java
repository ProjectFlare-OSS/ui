package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends Animatable2.AnimationCallback {
    public final /* synthetic */ a52 a;

    public bg(a52 a52Var) {
        this.a = a52Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.a.b.o;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        c52 c52Var = this.a.b;
        ColorStateList colorStateList = c52Var.o;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(c52Var.s, colorStateList.getDefaultColor()));
        }
    }
}
