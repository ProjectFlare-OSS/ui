package com.tombayley.volumepanel.service.ui.sliders;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bernaferrari.emojislider.EmojiSlider;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalEmoji;
import defpackage.b7;
import defpackage.ii1;
import defpackage.ki4;
import defpackage.ll0;
import defpackage.o44;
import defpackage.om3;
import defpackage.pl0;
import defpackage.um1;
import defpackage.v50;
import defpackage.x60;
import defpackage.z90;
import defpackage.zs3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class StyleHorizontalEmoji extends FrameLayout implements ii1 {
    public o44 a;
    public om3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public EmojiSlider f;
    public ValueAnimator g;

    public /* synthetic */ StyleHorizontalEmoji(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // defpackage.ii1
    public ValueAnimator getCurrentAnimator() {
        return this.g;
    }

    @Override // android.view.View
    public View getRootView() {
        return this;
    }

    public boolean getSliderJumpToTouch() {
        return this.e;
    }

    public om3 getSliderListener() {
        return this.b;
    }

    @Override // defpackage.ii1
    public /* bridge */ float getSliderProgress() {
        return -1.0f;
    }

    public final o44 getType() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        EmojiSlider emojiSlider = (EmojiSlider) viewFindViewById;
        emojiSlider.setStartTrackingListener(new b7(16, this));
        emojiSlider.setPositionListener(new zs3(1, this));
        emojiSlider.setStopTrackingListener(new z90(4, this, emojiSlider));
        viewFindViewById.getClass();
        this.f = (EmojiSlider) viewFindViewById;
    }

    @Override // defpackage.ii1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        EmojiSlider emojiSlider = this.f;
        if (emojiSlider == null) {
            um1.w("emojiSlider");
            throw null;
        }
        emojiSlider.setColorStart(x60.b(v50Var.b, 0.25f, -16777216));
        EmojiSlider emojiSlider2 = this.f;
        if (emojiSlider2 == null) {
            um1.w("emojiSlider");
            throw null;
        }
        emojiSlider2.setColorEnd(x60.b(v50Var.b, 0.35f, -1));
        EmojiSlider emojiSlider3 = this.f;
        if (emojiSlider3 != null) {
            emojiSlider3.requestLayout();
        } else {
            um1.w("emojiSlider");
            throw null;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        EmojiSlider emojiSlider = this.f;
        if (emojiSlider == null) {
            um1.w("emojiSlider");
            throw null;
        }
        emojiSlider.setColorTrack(x60.c(i) > 0.2d ? x60.b(i, 0.2f, -16777216) : x60.b(i, 0.2f, -1));
        EmojiSlider emojiSlider2 = this.f;
        if (emojiSlider2 != null) {
            emojiSlider2.requestLayout();
        } else {
            um1.w("emojiSlider");
            throw null;
        }
    }

    @Override // defpackage.ii1
    public void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.g = valueAnimator;
    }

    @Override // defpackage.ii1
    public /* bridge */ void setPanelBackgroundColor(int i) {
    }

    @Override // defpackage.ii1
    public void setSliderJumpToTouch(boolean z) {
        this.e = z;
    }

    @Override // defpackage.ii1
    public void setSliderListener(om3 om3Var) {
        this.b = om3Var;
    }

    @Override // defpackage.ii1
    public void setSliderProgressSilent(int i) {
        if (this.c) {
            return;
        }
        int iO = ll0.o(i, 0, 100);
        this.d = false;
        EmojiSlider emojiSlider = this.f;
        if (emojiSlider == null) {
            um1.w("emojiSlider");
            throw null;
        }
        emojiSlider.setProgress(iO / 100.0f);
        this.d = true;
    }

    @Override // defpackage.ii1
    public /* bridge */ void setSliderProgressSilentNow(float f) {
    }

    public final void setType(o44 o44Var) {
        String str;
        this.a = o44Var;
        EmojiSlider emojiSlider = this.f;
        if (emojiSlider == null) {
            um1.w("emojiSlider");
            throw null;
        }
        int i = PanelHorizontalEmoji.b0;
        o44Var.getClass();
        switch (o44Var.ordinal()) {
            case 0:
                str = "🎵";
                break;
            case 1:
                str = "🔔";
                break;
            case 2:
                str = "💬";
                break;
            case 3:
                str = "⏰";
                break;
            case 4:
                str = "🔆";
                break;
            case 5:
                str = "☝️";
                break;
            case 6:
                str = "📺";
                break;
            case 7:
            case 8:
                str = "📞";
                break;
            default:
                ki4.a();
                return;
        }
        emojiSlider.setEmoji(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalEmoji(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalEmoji(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.d = true;
        this.e = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleHorizontalEmoji(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
