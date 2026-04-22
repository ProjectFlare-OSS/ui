package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vh2 extends FrameLayout {
    public defpackage.k6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh2(Context context, defpackage.k6 k6Var) {
        super(context);
        k6Var.getClass();
        context.getClass();
        this.a = k6Var;
        setMinimumHeight(defpackage.qg0.a(context, k6Var.b));
        setMinimumWidth(defpackage.qg0.a(context, this.a.a));
    }

    public final void a(defpackage.k6 k6Var) {
        k6Var.getClass();
        this.a = k6Var;
        Context context = getContext();
        context.getClass();
        float f = k6Var.b;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        setMinimumHeight((int) TypedValue.applyDimension(1, f, displayMetrics));
        Context context2 = getContext();
        context2.getClass();
        float f2 = k6Var.a;
        DisplayMetrics displayMetrics2 = context2.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        setMinimumWidth((int) TypedValue.applyDimension(1, f2, displayMetrics2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iApplyDimension;
        int iApplyDimension2;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            Context context = getContext();
            defpackage.k6 k6Var = this.a;
            context.getClass();
            k6Var.getClass();
            int i3 = k6Var.a;
            if (i3 == -4 || i3 == -3) {
                iApplyDimension = -1;
            } else {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                displayMetrics.getClass();
                iApplyDimension = (int) TypedValue.applyDimension(1, i3, displayMetrics);
            }
            defpackage.k6 k6Var2 = this.a;
            k6Var2.getClass();
            int i4 = k6Var2.b;
            if (i4 == -4 || i4 == -3) {
                iApplyDimension2 = -1;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                displayMetrics2.getClass();
                iApplyDimension2 = (int) TypedValue.applyDimension(1, i4, displayMetrics2);
            }
        } else {
            measureChild(childAt, i, i2);
            iApplyDimension = childAt.getMeasuredWidth();
            iApplyDimension2 = childAt.getMeasuredHeight();
        }
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (iApplyDimension < suggestedMinimumWidth) {
            iApplyDimension = suggestedMinimumWidth;
        }
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (iApplyDimension2 < suggestedMinimumHeight) {
            iApplyDimension2 = suggestedMinimumHeight;
        }
        setMeasuredDimension(View.resolveSize(iApplyDimension, i), View.resolveSize(iApplyDimension2, i2));
    }
}
