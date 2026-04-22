package com.tombayley.volumepanel.service.ui.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.volumepanel.R;
import defpackage.pl0;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class IosOverlayContentView extends ConstraintLayout {
    public IosOverlayProgressView q;
    public AppCompatTextView r;
    public AppCompatImageView s;

    public /* synthetic */ IosOverlayContentView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final IosOverlayProgressView getProgressView() {
        IosOverlayProgressView iosOverlayProgressView = this.q;
        if (iosOverlayProgressView != null) {
            return iosOverlayProgressView;
        }
        um1.w("progressView");
        throw null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.progress_view);
        viewFindViewById.getClass();
        setProgressView((IosOverlayProgressView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.title);
        viewFindViewById2.getClass();
        this.r = (AppCompatTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.image);
        viewFindViewById3.getClass();
        this.s = (AppCompatImageView) viewFindViewById3;
    }

    public final void setImage(int i) {
        AppCompatImageView appCompatImageView = this.s;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        } else {
            um1.w("image");
            throw null;
        }
    }

    public final void setImageColor(int i) {
        AppCompatImageView appCompatImageView = this.s;
        if (appCompatImageView != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(i));
        } else {
            um1.w("image");
            throw null;
        }
    }

    public final void setProgressView(IosOverlayProgressView iosOverlayProgressView) {
        iosOverlayProgressView.getClass();
        this.q = iosOverlayProgressView;
    }

    public final void setTitleColor(int i) {
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(i);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final void setTitleText(String str) {
        str.getClass();
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        } else {
            um1.w("title");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IosOverlayContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IosOverlayContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IosOverlayContentView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
