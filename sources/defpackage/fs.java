package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fs implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ks b;

    public /* synthetic */ fs(ks ksVar, int i) {
        this.a = i;
        this.b = ksVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect;
        int i = this.a;
        ks ksVar = this.b;
        switch (i) {
            case 0:
                js jsVar = ksVar.i;
                if (jsVar != null) {
                    WindowManager windowManager = (WindowManager) ksVar.h.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        rect = windowManager.getCurrentWindowMetrics().getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int iHeight = rect.height();
                    int[] iArr = new int[2];
                    jsVar.getLocationInWindow(iArr);
                    int height = (iHeight - (jsVar.getHeight() + iArr[1])) + ((int) jsVar.getTranslationY());
                    int i2 = ksVar.p;
                    if (height < i2) {
                        ViewGroup.LayoutParams layoutParams = jsVar.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(ks.z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            int i3 = ksVar.p;
                            ksVar.q = i3;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i3 - height) + marginLayoutParams.bottomMargin;
                            jsVar.requestLayout();
                        }
                    } else {
                        ksVar.q = i2;
                    }
                }
                break;
            case 1:
                ksVar.b();
                break;
            default:
                js jsVar2 = ksVar.i;
                if (jsVar2 != null) {
                    if (jsVar2.getParent() != null) {
                        jsVar2.setVisibility(0);
                    }
                    if (jsVar2.getAnimationMode() != 1) {
                        int height2 = jsVar2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = jsVar2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        jsVar2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(ksVar.e);
                        valueAnimator.setDuration(ksVar.c);
                        valueAnimator.addListener(new cs(ksVar, 1));
                        valueAnimator.addUpdateListener(new ds(ksVar, 2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(ksVar.d);
                        valueAnimatorOfFloat.addUpdateListener(new ds(ksVar, 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(ksVar.f);
                        valueAnimatorOfFloat2.addUpdateListener(new ds(ksVar, 1));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(ksVar.a);
                        animatorSet.addListener(new cs(ksVar, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
