package com.zeneke;

import android.app.Activity;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/**
 * From Android 15, apps are drawn edge to edge, behind the system bars.
 * Keeps the action bar and the content of a screen clear of those bars.
 */
final class SystemBars {

	private SystemBars() {
	}

	/** Call after setContentView. */
	static void apply(Activity activity) {
		if (Build.VERSION.SDK_INT < 35) {
			return; // The system still keeps the content clear of the bars
		}
		ViewGroup decor = (ViewGroup) activity.getWindow().getDecorView();
		ViewGroup root = (ViewGroup) decor.getChildAt(0);
		// The AppCompat layout that holds the action bar and the content
		View screen = (View) activity.findViewById(android.R.id.content).getParent();

		// The root shows behind the bars, the screen keeps the normal window background
		TypedValue value = new TypedValue();
		if (activity.getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimaryDark, value, true)) {
			root.setBackgroundColor(value.data);
		}
		if (activity.getTheme().resolveAttribute(android.R.attr.windowBackground, value, true)) {
			if (value.resourceId != 0) {
				screen.setBackgroundResource(value.resourceId);
			} else {
				screen.setBackgroundColor(value.data);
			}
		}

		root.setOnApplyWindowInsetsListener((view, insets) -> {
			android.graphics.Insets bars = insets.getInsets(
					WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
			view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
			return WindowInsets.CONSUMED;
		});
	}
}
