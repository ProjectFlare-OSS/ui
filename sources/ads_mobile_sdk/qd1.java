package ads_mobile_sdk;

import ads_mobile_sdk.qd1;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import defpackage.lw4;
import defpackage.mk5;
import defpackage.yi4;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qd1 implements yi4 {
    public final cm0 a;
    public final tl1 b;
    public final lw4 c;
    public final sn1 d;
    public final defpackage.kf0 e;
    public final js1 f;

    public qd1(cm0 cm0Var, tl1 tl1Var, lw4 lw4Var, sn1 sn1Var, defpackage.kf0 kf0Var, js1 js1Var) {
        cm0Var.getClass();
        tl1Var.getClass();
        lw4Var.getClass();
        sn1Var.getClass();
        kf0Var.getClass();
        js1Var.getClass();
        this.a = cm0Var;
        this.b = tl1Var;
        this.c = lw4Var;
        this.d = sn1Var;
        this.e = kf0Var;
        this.f = js1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        if (r0.a(r2, "sendMessageToNativeJs", r5) == r12) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105 A[Catch: all -> 0x0115, TryCatch #3 {all -> 0x0115, blocks: (B:53:0x00ff, B:55:0x0105, B:58:0x0117), top: B:96:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0117 A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #3 {all -> 0x0115, blocks: (B:53:0x00ff, B:55:0x0105, B:58:0x0117), top: B:96:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r17, java.util.Map r18, defpackage.ee0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qd1.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_LOAD_NATIVE_AD_POLICY_VIOLATIONS;
    }

    public final void a(final FrameLayout frameLayout, final bs0 bs0Var, Map map, final WindowManager windowManager) {
        int i;
        int i2;
        Context context = frameLayout.getContext();
        context.getClass();
        String str = (String) map.get("validator_width");
        cm0 cm0Var = this.a;
        cm0Var.getClass();
        kl klVar = vl.f;
        int iIntValue = ((Number) cm0Var.a("gads:policy_validator_overlay_width:dp", 350, klVar)).intValue();
        if (str != null) {
            try {
                iIntValue = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
            }
        }
        float f = iIntValue;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        int iApplyDimension = (int) TypedValue.applyDimension(1, f, displayMetrics);
        String str2 = (String) map.get("validator_height");
        cm0 cm0Var2 = this.a;
        cm0Var2.getClass();
        int iIntValue2 = ((Number) cm0Var2.a("gads:policy_validator_overlay_height:dp", 140, klVar)).intValue();
        if (str2 != null) {
            try {
                iIntValue2 = Integer.parseInt(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        float f2 = iIntValue2;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, f2, displayMetrics2);
        String str3 = (String) map.get("validator_x");
        int i3 = 0;
        if (str3 == null) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(str3);
            } catch (NumberFormatException unused3) {
                i = 0;
            }
        }
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, i, displayMetrics3);
        String str4 = (String) map.get("validator_y");
        if (str4 != null) {
            try {
                i3 = Integer.parseInt(str4);
            } catch (NumberFormatException unused4) {
            }
        }
        DisplayMetrics displayMetrics4 = context.getResources().getDisplayMetrics();
        displayMetrics4.getClass();
        int iApplyDimension4 = (int) TypedValue.applyDimension(1, i3, displayMetrics4);
        mk5.T(this.e, null, new nd1(bs0Var, iApplyDimension, iApplyDimension2, this, null), 3);
        sn1 sn1Var = this.d;
        sn1Var.getClass();
        final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        cm0 cm0Var3 = sn1Var.b;
        cm0Var3.getClass();
        layoutParams.flags = ((Number) cm0Var3.a("gads:policy_validator_layoutparam:flags", 808, vl.f)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        layoutParams.x = iApplyDimension3;
        layoutParams.y = iApplyDimension4;
        layoutParams.width = iApplyDimension;
        layoutParams.height = iApplyDimension2;
        mk5.T(this.e, null, new od1(windowManager, bs0Var, layoutParams, null), 3);
        final String str5 = (String) map.get("orientation");
        Rect rect = new Rect();
        if (frameLayout.getGlobalVisibleRect(rect)) {
            if (!"1".equals(str5) && !"2".equals(str5)) {
                i2 = rect.top;
            } else {
                i2 = rect.bottom;
            }
            final int i4 = i2 - iApplyDimension4;
            ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: tt4
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    qd1.a(frameLayout, bs0Var, str5, layoutParams, i4, this, windowManager);
                }
            };
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
            js1 js1Var = this.f;
            WeakReference weakReference = new WeakReference(onScrollChangedListener);
            js1Var.getClass();
            js1Var.c = weakReference;
            js1 js1Var2 = this.f;
            WeakReference weakReference2 = new WeakReference(viewTreeObserver);
            js1Var2.getClass();
            js1Var2.b = weakReference2;
        }
    }

    public static final void a(View view, bs0 bs0Var, String str, WindowManager.LayoutParams layoutParams, int i, qd1 qd1Var, WindowManager windowManager) {
        view.getClass();
        bs0Var.getClass();
        layoutParams.getClass();
        qd1Var.getClass();
        windowManager.getClass();
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect) || bs0Var.getWindowToken() == null) {
            return;
        }
        if (!"1".equals(str) && !"2".equals(str)) {
            layoutParams.y = rect.top - i;
        } else {
            layoutParams.y = rect.bottom - i;
        }
        mk5.T(qd1Var.e, null, new pd1(windowManager, bs0Var, layoutParams, null), 3);
    }
}
