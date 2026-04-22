package defpackage;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gq2 extends o33 {
    public ConstraintLayout u;
    public ImageView v;
    public ImageView w;
    public TextView x;
    public TextView y;
    public RecyclerView z;

    public final void s(fq2 fq2Var, boolean z) {
        this.v.setImageResource(R.drawable.ic_arrow_down);
        fq2Var.e = false;
        RecyclerView recyclerView = this.z;
        if (!z) {
            recyclerView.getLayoutParams().height = 0;
            recyclerView.requestLayout();
        } else {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(recyclerView.getMeasuredHeight(), 0);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new tb(11, this));
            valueAnimatorOfInt.start();
        }
    }

    public final void t(fq2 fq2Var, boolean z) {
        RecyclerView recyclerView = this.z;
        recyclerView.measure(-1, -2);
        this.v.setImageResource(R.drawable.ic_arrow_up);
        fq2Var.e = true;
        if (!z) {
            recyclerView.getLayoutParams().height = recyclerView.getMeasuredHeight();
            recyclerView.requestLayout();
        } else {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, recyclerView.getMeasuredHeight());
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new tb(11, this));
            valueAnimatorOfInt.start();
        }
    }
}
