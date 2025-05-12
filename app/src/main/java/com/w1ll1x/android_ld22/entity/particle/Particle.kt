package com.w1ll1x.android_ld22.entity.particle

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.entity.Mob

class Particle : Entity() {

    override fun tick() {
    }

    override fun blocks(mob: Mob): Boolean {
        return false
    }
}
