package com.tombayley.volumepanel.service.ui.shortcuts;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.views.CustomShortcutView;
import defpackage.pl0;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutItemView extends CardView {
    public CustomShortcutView g;

    public /* synthetic */ ShortcutItemView(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final CustomShortcutView getCustomShortcut() {
        CustomShortcutView customShortcutView = this.g;
        if (customShortcutView != null) {
            return customShortcutView;
        }
        um1.w("customShortcut");
        throw null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.image);
        viewFindViewById.getClass();
        this.g = (CustomShortcutView) viewFindViewById;
    }

    public final void setImageColor(ColorStateList colorStateList) {
        getCustomShortcut().setImageTintList(colorStateList);
    }

    public final void setImageDrawable(Drawable drawable) {
        getCustomShortcut().setImageDrawable(drawable);
    }

    public final void setImagePadding(int i) {
        getCustomShortcut().setPadding(i, i, i, i);
    }

    public final void setImageResource(int i) {
        getCustomShortcut().setImageResource(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShortcutItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShortcutItemView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
