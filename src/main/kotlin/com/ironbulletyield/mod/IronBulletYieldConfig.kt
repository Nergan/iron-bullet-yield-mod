package com.ironbulletyield.mod

import net.neoforged.neoforge.common.ModConfigSpec

object IronBulletYieldConfig {
    lateinit var ironBulletCount: ModConfigSpec.IntValue
        private set
    val spec: ModConfigSpec

    init {
        val builder = ModConfigSpec.Builder()
        builder.comment(
            "How many bullets an iron ingot above blackpowder crafts.",
            "The copper recipe is left alone.",
        )
        builder.push("bullets")
        ironBulletCount = builder
            .comment("Result count of irons_artifice:bullet_from_iron.")
            .defineInRange("iron_bullet_count", 64, 1, 64)
        builder.pop()
        spec = builder.build()
    }
}
