package com.myappbuilder.ui.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

public class LineNumberEditText extends AppCompatEditText {
    private final Rect rect = new Rect();
    private final Paint paint = new Paint();

    public LineNumberEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#64748B"));
        paint.setTextSize(34f);
        paint.setAntiAlias(true);
        setPadding(95, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int baseline = getBaseline();
        for (int i = 0; i < getLineCount(); i++) {
            canvas.drawText(String.valueOf(i + 1), rect.left + 16, baseline, paint);
            baseline += getLineHeight();
        }
        super.onDraw(canvas);
    }
}
