@ModOption(
    defaultEnabled = false,
    description = """
        Constructs entity models the first time they are seen instead of during launch. Some mods are not compatible
        with this option and will cause EntityRenderer crashes.
        """)
package org.embeddedt.modernfix.common.mixin.perf.dynamic_entity_renderers;

import org.embeddedt.modernfix.annotation.ModOption;
