package ads_mobile_sdk;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.mk5;
import defpackage.qs3;
import defpackage.yx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bo1 {
    public static final ImageView.ScaleType i = ImageView.ScaleType.CENTER_INSIDE;
    public final defpackage.kf0 a;
    public final defpackage.kf0 b;
    public final cl1 c;
    public final cm0 d;
    public final c71 e;
    public final bn1 f;
    public final defpackage.rr g;
    public final defpackage.fq1 h;

    public bo1(defpackage.kf0 kf0Var, defpackage.kf0 kf0Var2, cl1 cl1Var, cm0 cm0Var, c71 c71Var, bn1 bn1Var, defpackage.rr rrVar, defpackage.fq1 fq1Var) {
        kf0Var.getClass();
        kf0Var2.getClass();
        cl1Var.getClass();
        cm0Var.getClass();
        c71Var.getClass();
        bn1Var.getClass();
        rrVar.getClass();
        fq1Var.getClass();
        this.a = kf0Var;
        this.b = kf0Var2;
        this.c = cl1Var;
        this.d = cm0Var;
        this.e = c71Var;
        this.f = bn1Var;
        this.g = rrVar;
        this.h = fq1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(ads_mobile_sdk.bo1 r17, defpackage.yx4 r18) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.bo1.a(ads_mobile_sdk.bo1, yx4):void");
    }

    public final void a(yx4 yx4Var) {
        yx4Var.getClass();
        xn1 xn1Var = (xn1) yx4Var;
        View viewB = xn1Var.b("3010");
        ViewGroup viewGroup = viewB instanceof ViewGroup ? (ViewGroup) viewB : null;
        mk5.T(this.b, null, new zn1(this, viewGroup, null), 3);
        if (viewGroup == null) {
            return;
        }
        if (a(viewGroup)) {
            bs0 bs0Var = this.c.j;
            if (bs0Var == null) {
                return;
            }
            bs0Var.s = new qs3(10, xn1Var);
            return;
        }
        viewGroup.removeAllViews();
        FrameLayout frameLayoutC = xn1Var.c();
        if (frameLayoutC == null) {
            return;
        }
        Context context = frameLayoutC.getContext();
        context.getClass();
        Drawable drawableE = this.e.e();
        if (drawableE == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawableE);
        ImageView.ScaleType scaleTypeE = xn1Var.e();
        if (scaleTypeE == null) {
            scaleTypeE = i;
        }
        imageView.setScaleType(scaleTypeE);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(imageView);
    }

    public static final void a(yx4 yx4Var, MotionEvent motionEvent) {
        yx4Var.getClass();
        motionEvent.getClass();
        ((xn1) yx4Var).onTouch(null, motionEvent);
    }

    public final boolean a(ViewGroup viewGroup) {
        bs0 bs0Var;
        dc3 dc3VarE;
        viewGroup.getClass();
        View view = this.c.k;
        int i2 = 0;
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        ViewParent parent = view.getParent();
        cc3 cc3Var = null;
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        cm0 cm0Var = this.d;
        cm0Var.getClass();
        if (!((Boolean) cm0Var.a("gads:native:disable_video_rect_for_fixed_size:enabled", Boolean.TRUE, vl.b)).booleanValue()) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null && layoutParams.width == -2) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height == -2) {
            return true;
        }
        bs0 bs0Var2 = this.c.j;
        if (bs0Var2 != null && (dc3VarE = bs0Var2.e()) != null) {
            cc3Var = dc3VarE.a;
        }
        if (cc3Var != cc3.VIDEO_RECT || (bs0Var = this.c.j) == null) {
            return true;
        }
        bs0Var.a(new dc3(cc3.DEFAULT, i2, i2, 14));
        return true;
    }
}
