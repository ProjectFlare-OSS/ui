package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.text.SpannableString;
import android.widget.TextView;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wx implements Animator.AnimatorListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ SpannableString b;
    public final /* synthetic */ ObjectAnimator c;

    public wx(TextView textView, SpannableString spannableString, ObjectAnimator objectAnimator) {
        this.a = textView;
        this.b = spannableString;
        this.c = objectAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        SpannableString spannableString = this.b;
        TextView textView = this.a;
        textView.setText(spannableString);
        sg0.d(textView);
        sg0.b(textView, animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        SpannableString spannableString = this.b;
        TextView textView = this.a;
        textView.setText(spannableString);
        this.c.start();
        sg0.b(textView, animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        WeakHashMap weakHashMap = ey2.b;
        TextView textView = this.a;
        if (!weakHashMap.containsKey(textView)) {
            weakHashMap.put(textView, ei4.u(animator));
            return;
        }
        List list = (List) weakHashMap.get(textView);
        if (list != null) {
            list.add(animator);
        }
    }
}
