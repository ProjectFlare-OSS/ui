package com.tombayley.volumepanel.service.ui.panels.extensions;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tombayley.volumepanel.R;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceTabLayoutTab extends LinearLayout {
    public AppCompatImageView a;
    public TextView b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayoutTab(Context context) {
        super(context);
        context.getClass();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.icon);
        viewFindViewById.getClass();
        this.a = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        viewFindViewById2.getClass();
        this.b = (TextView) viewFindViewById2;
    }

    public final void setColor(int i) {
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView == null) {
            um1.w("icon");
            throw null;
        }
        appCompatImageView.setImageTintList(ColorStateList.valueOf(i));
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            um1.w("title");
            throw null;
        }
    }

    public final void setIcon(int i) {
        if (this.c == i) {
            return;
        }
        this.c = i;
        AppCompatImageView appCompatImageView = this.a;
        if (appCompatImageView == null) {
            um1.w("icon");
            throw null;
        }
        appCompatImageView.setVisibility(i == 0 ? 8 : 0);
        AppCompatImageView appCompatImageView2 = this.a;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(i);
        } else {
            um1.w("icon");
            throw null;
        }
    }

    public final void setTitle(CharSequence charSequence) {
        TextView textView = this.b;
        if (textView == null) {
            um1.w("title");
            throw null;
        }
        textView.setVisibility(charSequence == null ? 8 : 0);
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        } else {
            um1.w("title");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayoutTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabLayoutTab(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }
}
