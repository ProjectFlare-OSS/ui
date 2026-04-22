package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xd4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ de4 a;
    public final /* synthetic */ ue4 b;
    public final /* synthetic */ ue4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public xd4(de4 de4Var, ue4 ue4Var, ue4 ue4Var2, int i, View view) {
        this.a = de4Var;
        this.b = ue4Var;
        this.c = ue4Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        de4 de4Var = this.a;
        ce4 ce4Var = de4Var.a;
        ce4Var.e(animatedFraction);
        float fC = ce4Var.c();
        PathInterpolator pathInterpolator = zd4.e;
        int i = Build.VERSION.SDK_INT;
        ue4 ue4Var = this.b;
        je4 ie4Var = i >= 34 ? new ie4(ue4Var) : i >= 31 ? new he4(ue4Var) : i >= 30 ? new ge4(ue4Var) : i >= 29 ? new fe4(ue4Var) : new ee4(ue4Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            re4 re4Var = ue4Var.a;
            if (i3 == 0) {
                ie4Var.c(i2, re4Var.f(i2));
            } else {
                fl1 fl1VarF = re4Var.f(i2);
                fl1 fl1VarF2 = this.c.a.f(i2);
                float f = 1.0f - fC;
                ie4Var.c(i2, ue4.e(fl1VarF, (int) (((double) ((fl1VarF.a - fl1VarF2.a) * f)) + 0.5d), (int) (((double) ((fl1VarF.b - fl1VarF2.b) * f)) + 0.5d), (int) (((double) ((fl1VarF.c - fl1VarF2.c) * f)) + 0.5d), (int) (((double) ((fl1VarF.d - fl1VarF2.d) * f)) + 0.5d)));
            }
        }
        zd4.h(this.e, ie4Var.b(), Collections.singletonList(de4Var));
    }
}
