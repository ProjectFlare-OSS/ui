package defpackage;

import android.animation.Animator;
import android.widget.TextView;
import com.tombayley.switchbutton.SwitchButton;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yp implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yp(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                animator.getClass();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 1:
                animator.getClass();
                TextView textView = (TextView) obj;
                sg0.d(textView);
                sg0.b(textView, animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                animator.getClass();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 1:
                animator.getClass();
                TextView textView = (TextView) obj;
                sg0.b(textView, animator);
                sg0.d(textView);
                break;
            default:
                SwitchButton switchButton = (SwitchButton) obj;
                int i2 = switchButton.B;
                if (i2 == 1) {
                    switchButton.B = 2;
                    rv3 rv3Var = switchButton.y;
                    rv3Var.c = 0;
                    rv3Var.d = switchButton.d;
                    switchButton.postInvalidate();
                    break;
                } else if (i2 == 3) {
                    switchButton.B = 0;
                    switchButton.postInvalidate();
                    break;
                } else if (i2 == 4) {
                    switchButton.B = 0;
                    switchButton.postInvalidate();
                    switchButton.a();
                    break;
                } else if (i2 == 5) {
                    switchButton.E = !switchButton.E;
                    switchButton.B = 0;
                    switchButton.postInvalidate();
                    switchButton.a();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                animator.getClass();
                break;
            case 1:
                animator.getClass();
                TextView textView = (TextView) this.b;
                WeakHashMap weakHashMap = ey2.b;
                if (!weakHashMap.containsKey(textView)) {
                    weakHashMap.put(textView, ei4.u(animator));
                } else {
                    List list = (List) weakHashMap.get(textView);
                    if (list != null) {
                        list.add(animator);
                    }
                }
                break;
        }
    }
}
