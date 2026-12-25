@ModOption(
    description = """
        Speeds up drawing items in inventories and other menus by skipping the sides you can't see. This can
        noticeably raise FPS on weaker graphics cards when many items are on screen, for example with a recipe viewer
        open. If items look invisible, flat or wrongly shaded in menus, disable this option.
        """)
@RequiresFeatureLevel(FeatureLevel.BETA)
package org.embeddedt.modernfix.common.mixin.perf.faster_item_rendering;

import org.embeddedt.modernfix.annotation.FeatureLevel;
import org.embeddedt.modernfix.annotation.ModOption;
import org.embeddedt.modernfix.annotation.RequiresFeatureLevel;
