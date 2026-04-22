package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.tombayley.volumepanel.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yd4 implements View.OnApplyWindowInsetsListener {
    public final x40 a;
    public ue4 b;

    public yd4(View view, x40 x40Var) {
        ue4 ue4VarB;
        this.a = x40Var;
        WeakHashMap weakHashMap = s94.a;
        ue4 ue4VarA = k94.a(view);
        if (ue4VarA != null) {
            int i = Build.VERSION.SDK_INT;
            ue4VarB = (i >= 34 ? new ie4(ue4VarA) : i >= 31 ? new he4(ue4VarA) : i >= 30 ? new ge4(ue4VarA) : i >= 29 ? new fe4(ue4VarA) : new ee4(ue4VarA)).b();
        } else {
            ue4VarB = null;
        }
        this.b = ue4VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = ue4.g(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        ue4 ue4VarG = ue4.g(windowInsets, view);
        re4 re4Var = ue4VarG.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = s94.a;
            this.b = k94.a(view);
        }
        if (this.b == null) {
            this.b = ue4VarG;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            x40 x40VarJ = zd4.j(view);
            if (x40VarJ == null || !Objects.equals((ue4) x40VarJ.b, ue4VarG)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                ue4 ue4Var = this.b;
                int i = 1;
                while (i <= 512) {
                    fl1 fl1VarF = re4Var.f(i);
                    fl1 fl1VarF2 = ue4Var.a.f(i);
                    int i2 = fl1VarF.a;
                    int i3 = fl1VarF.d;
                    int i4 = fl1VarF.c;
                    int i5 = fl1VarF.b;
                    int i6 = fl1VarF2.a;
                    int i7 = fl1VarF2.d;
                    int[] iArr4 = iArr2;
                    int i8 = fl1VarF2.c;
                    int i9 = fl1VarF2.b;
                    if (i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7) {
                        iArr = iArr3;
                        z = true;
                    } else {
                        iArr = iArr3;
                        z = false;
                    }
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr4[0] = iArr4[0] | i;
                        } else {
                            iArr[0] = iArr[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr2 = iArr4;
                    iArr3 = iArr;
                }
                int i10 = iArr2[0];
                int i11 = iArr3[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = ue4VarG;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    ue4 ue4Var2 = this.b;
                    de4 de4Var = new de4(i12, (i10 & 8) != 0 ? zd4.e : (i11 & 8) != 0 ? zd4.f : (i10 & 519) != 0 ? zd4.g : (i11 & 519) != 0 ? zd4.h : null, (i12 & 8) != 0 ? 160L : 250L);
                    de4Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(de4Var.a.b());
                    fl1 fl1VarF3 = re4Var.f(i12);
                    fl1 fl1VarF4 = ue4Var2.a.f(i12);
                    int iMin = Math.min(fl1VarF3.a, fl1VarF4.a);
                    int i13 = fl1VarF3.b;
                    int i14 = fl1VarF4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = fl1VarF3.c;
                    int i16 = fl1VarF4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = fl1VarF3.d;
                    int i18 = fl1VarF4.d;
                    ps3 ps3Var = new ps3(13, fl1.c(iMin, iMin2, iMin3, Math.min(i17, i18)), fl1.c(Math.max(fl1VarF3.a, fl1VarF4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
                    zd4.g(view, de4Var, ue4VarG, false);
                    duration.addUpdateListener(new xd4(de4Var, ue4VarG, ue4Var2, i12, view));
                    duration.addListener(new a24(de4Var, view));
                    yi2.a(view, new g00(view, de4Var, ps3Var, duration, 1, false));
                    this.b = ue4VarG;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
