package com.tombayley.volumepanel.app.ui.stylecreator.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.like.LikeButton;
import com.tombayley.volumepanel.R;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.ly2;
import defpackage.pl0;
import defpackage.qi2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class FavoriteButton extends LinearLayout {
    public final ly2 a;
    public int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.button_favorite, this);
        int i3 = R.id.heart_btn;
        LikeButton likeButton = (LikeButton) jg0.l(this, R.id.heart_btn);
        if (likeButton != null) {
            i3 = R.id.num_favs_text;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(this, R.id.num_favs_text);
            if (appCompatTextView != null) {
                this.a = new ly2(22, (Object) likeButton, (Object) appCompatTextView, false);
                return;
            }
        }
        ki4.q("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void setFavorited(boolean z) {
        ((LikeButton) this.a.b).setLiked(Boolean.valueOf(z));
    }

    public final void setNumberOfFavorites(int i) {
        this.b = i;
        ((AppCompatTextView) this.a.c).setText(String.valueOf(i));
    }

    public final void setOnFavoriteListener(qi2 qi2Var) {
        qi2Var.getClass();
        ((LikeButton) this.a.b).setOnLikeListener(qi2Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FavoriteButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FavoriteButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FavoriteButton(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ FavoriteButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, pl0 pl0Var) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
