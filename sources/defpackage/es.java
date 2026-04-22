package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class es implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i = message.what;
        if (i == 0) {
            ks ksVar = (ks) message.obj;
            js jsVar = ksVar.i;
            if (jsVar.getParent() == null) {
                ViewGroup.LayoutParams layoutParams = jsVar.getLayoutParams();
                if (layoutParams instanceof pe0) {
                    pe0 pe0Var = (pe0) layoutParams;
                    BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                    wa1 wa1Var = baseTransientBottomBar$Behavior.i;
                    wa1Var.getClass();
                    wa1Var.b = ksVar.t;
                    baseTransientBottomBar$Behavior.b = new b93(9, ksVar);
                    pe0Var.b(baseTransientBottomBar$Behavior);
                    pe0Var.g = 80;
                }
                ViewGroup viewGroup = ksVar.g;
                jsVar.k = true;
                viewGroup.addView(jsVar);
                jsVar.k = false;
                ksVar.e();
                jsVar.setVisibility(4);
            }
            if (jsVar.isLaidOut()) {
                ksVar.d();
                return true;
            }
            ksVar.r = true;
            return true;
        }
        if (i != 1) {
            return false;
        }
        ks ksVar2 = (ks) message.obj;
        int i2 = message.arg1;
        js jsVar2 = ksVar2.i;
        AccessibilityManager accessibilityManager = ksVar2.s;
        if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || jsVar2.getVisibility() != 0) {
            ksVar2.b();
            return true;
        }
        if (jsVar2.getAnimationMode() == 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(ksVar2.d);
            valueAnimatorOfFloat.addUpdateListener(new ds(ksVar2, 0));
            valueAnimatorOfFloat.setDuration(ksVar2.b);
            valueAnimatorOfFloat.addListener(new cs(ksVar2, i2, 0));
            valueAnimatorOfFloat.start();
            return true;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        js jsVar3 = ksVar2.i;
        int height = jsVar3.getHeight();
        ViewGroup.LayoutParams layoutParams2 = jsVar3.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        }
        valueAnimator.setIntValues(0, height);
        valueAnimator.setInterpolator(ksVar2.e);
        valueAnimator.setDuration(ksVar2.c);
        valueAnimator.addListener(new cs(ksVar2, i2, 2));
        valueAnimator.addUpdateListener(new ds(ksVar2, 3));
        valueAnimator.start();
        return true;
    }
}
