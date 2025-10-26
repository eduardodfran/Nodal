package com.example.nodal.ui.home;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

/**
 * Custom view to draw tree structure lines
 * Draws ├─, │, └─ style connectors
 */
public class TreeLineView extends View {
    
    private Paint linePaint;
    private int depth = 0;
    private boolean isLastChild = false;
    private boolean[] ancestorIsLast; // Track which ancestors are last children
    
    private static final int INDENT_SIZE_DP = 32;
    private static final int LINE_THICKNESS_DP = 2;
    
    public TreeLineView(Context context) {
        super(context);
        init();
    }
    
    public TreeLineView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        linePaint = new Paint();
        linePaint.setColor(0x40000000); // 25% black for subtle lines
        linePaint.setStrokeWidth(dpToPx(LINE_THICKNESS_DP));
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setAntiAlias(true);
    }
    
    public void setTreeInfo(int depth, boolean isLastChild, boolean[] ancestorIsLast) {
        this.depth = depth;
        this.isLastChild = isLastChild;
        this.ancestorIsLast = ancestorIsLast;
        invalidate();
    }
    
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (depth == 0) {
            return; // No lines for root items
        }
        
        float indentSize = dpToPx(INDENT_SIZE_DP);
        float lineThickness = dpToPx(LINE_THICKNESS_DP);
        float height = getHeight();
        float centerY = height / 2;
        
        // Draw vertical lines for all ancestor levels
        for (int i = 0; i < depth - 1; i++) {
            float x = (i + 0.5f) * indentSize;
            
            // Only draw vertical line if ancestor is not the last child
            if (ancestorIsLast != null && i < ancestorIsLast.length && !ancestorIsLast[i]) {
                // Draw full vertical line (│)
                canvas.drawLine(x, 0, x, height, linePaint);
            }
        }
        
        // Draw connector for current item
        float currentX = (depth - 0.5f) * indentSize;
        
        if (isLastChild) {
            // Draw └─ (L-shape for last child)
            // Vertical line from top to middle
            canvas.drawLine(currentX, 0, currentX, centerY, linePaint);
            // Horizontal line from middle to right
            canvas.drawLine(currentX, centerY, currentX + indentSize / 2, centerY, linePaint);
        } else {
            // Draw ├─ (T-shape for middle children)
            // Vertical line full height
            canvas.drawLine(currentX, 0, currentX, height, linePaint);
            // Horizontal line from middle to right
            canvas.drawLine(currentX, centerY, currentX + indentSize / 2, centerY, linePaint);
        }
    }
    
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = (int) (depth * dpToPx(INDENT_SIZE_DP));
        setMeasuredDimension(width, MeasureSpec.getSize(heightMeasureSpec));
    }
    
    private float dpToPx(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }
}
