package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.google.android.material.chip.Chip;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y20 extends ey0 {
    public final /* synthetic */ Chip q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(Chip chip, Chip chip2) {
        super(chip2);
        this.q = chip;
    }

    @Override // defpackage.ey0
    public final int n(float f, float f2) {
        Rect rect = Chip.x;
        Chip chip = this.q;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
    }

    @Override // defpackage.ey0
    public final void o(ArrayList arrayList) {
        a30 a30Var;
        arrayList.add(0);
        Rect rect = Chip.x;
        Chip chip = this.q;
        if (!chip.d() || (a30Var = chip.e) == null || !a30Var.U || chip.h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // defpackage.ey0
    public final boolean s(int i, int i2, Bundle bundle) {
        boolean z = false;
        if (i2 == 16) {
            Chip chip = this.q;
            if (i == 0) {
                return chip.performClick();
            }
            if (i == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                if (chip.t) {
                    chip.s.x(1, 1);
                }
            }
        }
        return z;
    }

    @Override // defpackage.ey0
    public final void t(v3 v3Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v3Var.a;
        Chip chip = this.q;
        a30 a30Var = chip.e;
        accessibilityNodeInfo.setCheckable(a30Var != null && a30Var.a0);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        v3Var.j(chip.getAccessibilityClassName());
        v3Var.n(chip.getText());
    }

    @Override // defpackage.ey0
    public final void u(int i, v3 v3Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = v3Var.a;
        if (i != 1) {
            accessibilityNodeInfo.setContentDescription("");
            v3Var.i(Chip.x);
            return;
        }
        Chip chip = this.q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            accessibilityNodeInfo.setContentDescription(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        v3Var.i(chip.getCloseIconTouchBoundsInt());
        v3Var.b(p3.e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
        v3Var.j(Button.class.getName());
    }

    @Override // defpackage.ey0
    public final void v(int i, boolean z) {
        Chip chip = this.q;
        if (i == 1) {
            chip.n = z;
        }
        a30 a30Var = chip.e;
        boolean z2 = chip.n;
        boolean zC0 = false;
        if (a30Var.V != null) {
            zC0 = a30Var.c0(z2 ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : a30.P0);
        }
        if (zC0) {
            chip.refreshDrawableState();
        }
    }
}
