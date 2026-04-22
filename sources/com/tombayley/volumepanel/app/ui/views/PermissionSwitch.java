package com.tombayley.volumepanel.app.ui.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cdflynn.android.library.checkview.CheckView;
import com.tombayley.volumepanel.R;
import defpackage.bz0;
import defpackage.d55;
import defpackage.h;
import defpackage.pl0;
import defpackage.qw;
import defpackage.um1;
import defpackage.xv3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PermissionSwitch extends ConstraintLayout {
    public static final /* synthetic */ int w = 0;
    public ImageView q;
    public TextView r;
    public TextView s;
    public xv3 t;
    public FrameLayout u;
    public h v;

    public /* synthetic */ PermissionSwitch(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.permission_icon);
        viewFindViewById.getClass();
        this.q = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.permission_title);
        viewFindViewById2.getClass();
        this.r = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.permission_summary);
        viewFindViewById3.getClass();
        this.s = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.permission_switchx);
        viewFindViewById4.getClass();
        this.t = (xv3) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.state_container);
        viewFindViewById5.getClass();
        this.u = (FrameLayout) viewFindViewById5;
    }

    public final void setAccentColor(int i) {
        ImageView imageView = this.q;
        if (imageView == null) {
            um1.w("icon");
            throw null;
        }
        imageView.setImageTintList(ColorStateList.valueOf(i));
        TextView textView = this.r;
        if (textView == null) {
            um1.w("title");
            throw null;
        }
        textView.setTextColor(i);
        TextView textView2 = this.s;
        if (textView2 != null) {
            textView2.setTextColor(i);
        } else {
            um1.w("summary");
            throw null;
        }
    }

    public final void setCheckChangedRunnable(Runnable runnable) {
        runnable.getClass();
        h hVar = new h(17, runnable);
        this.v = hVar;
        xv3 xv3Var = this.t;
        if (xv3Var != null) {
            xv3Var.setOnCheckedChangeListener(hVar);
        } else {
            um1.w("switchx");
            throw null;
        }
    }

    public final void setIcon(int i) {
        ImageView imageView = this.q;
        if (imageView != null) {
            imageView.setImageResource(i);
        } else {
            um1.w("icon");
            throw null;
        }
    }

    public final void setStateContainerView(CheckView checkView) {
        checkView.getClass();
        Context context = getContext();
        context.getClass();
        int iO = d55.o(context, 40);
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            um1.w("stateContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout2 = this.u;
        if (frameLayout2 == null) {
            um1.w("stateContainer");
            throw null;
        }
        frameLayout2.addView(checkView);
        ViewGroup.LayoutParams layoutParams = checkView.getLayoutParams();
        layoutParams.width = iO;
        layoutParams.height = iO;
        checkView.requestLayout();
        checkView.t = true;
        checkView.q.removeAllUpdateListeners();
        checkView.q.setDuration(300L).setInterpolator(checkView.a);
        checkView.q.addUpdateListener(checkView.u);
        checkView.r.removeAllUpdateListeners();
        checkView.r.setDuration(300L).setInterpolator(checkView.a);
        checkView.r.addUpdateListener(checkView.v);
        checkView.s.removeAllUpdateListeners();
        checkView.s.setDuration(250L).setStartDelay(280L);
        checkView.s.setInterpolator(new bz0(1));
        checkView.s.addUpdateListener(checkView.w);
        checkView.q.start();
        checkView.r.start();
        checkView.s.start();
    }

    public final void setSummary(int i) {
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(i);
        } else {
            um1.w("summary");
            throw null;
        }
    }

    public final void setSwitchChecked(boolean z) {
        xv3 xv3Var = this.t;
        if (xv3Var == null) {
            um1.w("switchx");
            throw null;
        }
        xv3Var.setOnCheckedChangeListener(new qw(13));
        xv3 xv3Var2 = this.t;
        if (xv3Var2 == null) {
            um1.w("switchx");
            throw null;
        }
        xv3Var2.b(z);
        xv3 xv3Var3 = this.t;
        if (xv3Var3 == null) {
            um1.w("switchx");
            throw null;
        }
        h hVar = this.v;
        hVar.getClass();
        xv3Var3.setOnCheckedChangeListener(hVar);
    }

    public final void setTitle(int i) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(i);
        } else {
            um1.w("title");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionSwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionSwitch(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
