package com.tombayley.volumepanel.app.ui.modules.preferences;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButtonToggleGroup;
import defpackage.ki4;
import defpackage.st3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleButtonDirectionPreference extends ToggleButtonPreference {
    public st3 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonDirectionPreference(Context context) {
        super(context);
        context.getClass();
        this.W = st3.c;
    }

    @Override // com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonPreference
    public final void M() {
        super.M();
        O(this.W);
    }

    public final void O(st3 st3Var) {
        st3Var.getClass();
        this.W = st3Var;
        if (this.M == null) {
            return;
        }
        int iOrdinal = st3Var.ordinal();
        if (iOrdinal == 0) {
            MaterialButtonToggleGroup materialButtonToggleGroup = this.M;
            materialButtonToggleGroup.getClass();
            materialButtonToggleGroup.getChildAt(0).setVisibility(8);
            MaterialButtonToggleGroup materialButtonToggleGroup2 = this.M;
            materialButtonToggleGroup2.getClass();
            materialButtonToggleGroup2.getChildAt(1).setVisibility(8);
            MaterialButtonToggleGroup materialButtonToggleGroup3 = this.M;
            materialButtonToggleGroup3.getClass();
            materialButtonToggleGroup3.getChildAt(2).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup4 = this.M;
            materialButtonToggleGroup4.getClass();
            materialButtonToggleGroup4.getChildAt(3).setVisibility(0);
            return;
        }
        if (iOrdinal == 1) {
            MaterialButtonToggleGroup materialButtonToggleGroup5 = this.M;
            materialButtonToggleGroup5.getClass();
            materialButtonToggleGroup5.getChildAt(0).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup6 = this.M;
            materialButtonToggleGroup6.getClass();
            materialButtonToggleGroup6.getChildAt(1).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup7 = this.M;
            materialButtonToggleGroup7.getClass();
            materialButtonToggleGroup7.getChildAt(2).setVisibility(8);
            MaterialButtonToggleGroup materialButtonToggleGroup8 = this.M;
            materialButtonToggleGroup8.getClass();
            materialButtonToggleGroup8.getChildAt(3).setVisibility(8);
            return;
        }
        if (iOrdinal == 2) {
            MaterialButtonToggleGroup materialButtonToggleGroup9 = this.M;
            materialButtonToggleGroup9.getClass();
            materialButtonToggleGroup9.getChildAt(0).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup10 = this.M;
            materialButtonToggleGroup10.getClass();
            materialButtonToggleGroup10.getChildAt(1).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup11 = this.M;
            materialButtonToggleGroup11.getClass();
            materialButtonToggleGroup11.getChildAt(2).setVisibility(0);
            MaterialButtonToggleGroup materialButtonToggleGroup12 = this.M;
            materialButtonToggleGroup12.getClass();
            materialButtonToggleGroup12.getChildAt(3).setVisibility(0);
            return;
        }
        if (iOrdinal != 3) {
            ki4.a();
            return;
        }
        MaterialButtonToggleGroup materialButtonToggleGroup13 = this.M;
        materialButtonToggleGroup13.getClass();
        materialButtonToggleGroup13.getChildAt(0).setVisibility(8);
        MaterialButtonToggleGroup materialButtonToggleGroup14 = this.M;
        materialButtonToggleGroup14.getClass();
        materialButtonToggleGroup14.getChildAt(1).setVisibility(8);
        MaterialButtonToggleGroup materialButtonToggleGroup15 = this.M;
        materialButtonToggleGroup15.getClass();
        materialButtonToggleGroup15.getChildAt(2).setVisibility(8);
        MaterialButtonToggleGroup materialButtonToggleGroup16 = this.M;
        materialButtonToggleGroup16.getClass();
        materialButtonToggleGroup16.getChildAt(3).setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonDirectionPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.W = st3.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonDirectionPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.W = st3.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonDirectionPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        context.getClass();
        this.W = st3.c;
    }
}
