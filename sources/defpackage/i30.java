package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i30 extends Drawable {
    public final float a;
    public float c;
    public int e;
    public final Paint b = new Paint(1);
    public final int d = -1;

    public i30(Context context) {
        this.a = context.getResources().getDimension(R.dimen.slider_handle_ring_thickness);
        this.c = context.getResources().getDimension(R.dimen.slider_sticker_slider_vote_average_handle_size) / 2.0f;
        this.e = context.getColor(R.color.colorPrimary);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        float fExactCenterX = getBounds().exactCenterX();
        float fExactCenterY = getBounds().exactCenterY();
        int i = this.e;
        Paint paint = this.b;
        paint.setColor(i);
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.c, paint);
        paint.setColor(this.d);
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.c - this.a, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) (this.c * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (this.c * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
