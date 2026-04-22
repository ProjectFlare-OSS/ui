package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.premium.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface sl2 {
    default void c(Context context, AttributeSet attributeSet) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l03.e);
        typedArrayObtainStyledAttributes.getClass();
        getOverlayData().a = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    default void d(Activity activity) {
        activity.getClass();
        int i = tq.B;
        z34.P(activity, new Intent(activity, (Class<?>) PremiumActivity.class), 4321, 1);
    }

    default void e() {
        ViewGroup viewGroup = getOverlayData().b;
        viewGroup.getClass();
        if (getOverlayData().a) {
            int dimension = (int) viewGroup.getContext().getResources().getDimension(R.dimen.premium_overlay_max_size);
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(getOverlayLayout(), (ViewGroup) null);
            viewInflate.setId(R.id.premium_overlay_widget);
            viewGroup.addView(viewInflate);
            int iOrdinal = getOverlayData().c.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    ki4.a();
                    return;
                }
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                layoutParams.getClass();
                ((FrameLayout.LayoutParams) layoutParams).gravity = 53;
                viewInflate.setVisibility(4);
                viewInflate.post(new la(viewGroup, dimension, 6, viewInflate));
                viewInflate.requestLayout();
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
            if (layoutParams2 instanceof nc0) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewGroup;
                yc0 yc0Var = new yc0();
                yc0Var.b(constraintLayout);
                yc0Var.c(2, 2);
                yc0Var.c(3, 3);
                yc0Var.a(constraintLayout);
                constraintLayout.setConstraintSet(null);
                constraintLayout.requestLayout();
            } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = viewInflate.getLayoutParams();
                layoutParams3.getClass();
                ((FrameLayout.LayoutParams) layoutParams3).gravity = 53;
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams4 = viewInflate.getLayoutParams();
                layoutParams4.getClass();
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                layoutParams5.addRule(11, -1);
                layoutParams5.addRule(10, -1);
            }
            viewInflate.findViewById(R.id.overlay_badge).getBackground().setTintList(null);
            Context context = viewInflate.getContext();
            context.getClass();
            int iO = d55.o(context, 32);
            viewInflate.getLayoutParams().width = iO;
            viewInflate.getLayoutParams().height = iO;
            viewInflate.requestLayout();
        }
    }

    ql2 getOverlayData();

    default int getOverlayLayout() {
        return R.layout.overlay_corner_premium;
    }

    default void setIsLocked(boolean z) {
        View viewFindViewById;
        getOverlayData().a = z;
        if (getOverlayData().b == null) {
            return;
        }
        if (z) {
            e();
            return;
        }
        ViewGroup viewGroup = getOverlayData().b;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.premium_overlay_widget)) == null) {
            return;
        }
        ViewParent parent = viewFindViewById.getParent();
        parent.getClass();
        ((ViewGroup) parent).removeView(viewFindViewById);
    }
}
