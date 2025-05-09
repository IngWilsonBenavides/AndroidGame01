package com.w1ll1x.android_ld22.level

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.tile.Tile
import java.util.Random


class Level(var w: Int, var h: Int) {
    var tiles: ByteArray = ByteArray(w * h)
    var data: ByteArray = ByteArray(w * h)

    var grassColor: Int = 141

    var entities = mutableListOf<Entity>()

    init {
        val random: Random = Random()
        for (i in 0 until w * h) {
            tiles[i] = Tile.grass.id
            if (random.nextInt(20) == 0) {
                tiles[i] = Tile.rock.id
            }
        }
    }

    fun renderBackground(screen: Screen, xScroll: Int, yScroll: Int) {
        val xo = xScroll shr 4
        val yo = yScroll shr 4
        val w = (screen.w + 15) shr 4
        val h = (screen.h + 15) shr 4
        screen.setOffset(xScroll, yScroll)
        for (y in yo..(h + yo)) {
            for (x in xo..(w + xo)) {
                getTile(x, y).render(screen, this, x, y)
            }
        }
        screen.setOffset(0, 0)
    }

    fun renderSprites(screen: Screen, xScroll: Int, yScroll: Int) {
        screen.setOffset(xScroll, yScroll)
        for (i in entities.indices) {
            entities[i].render(screen)
        }
        screen.setOffset(0, 0)
    }

    internal fun getTile(x: Int, y: Int): Tile {
        if (x < 0 || y < 0 || x >= w || y >= h) return Tile.grass
        return Tile.tiles[this.tiles[x + y * w].toInt()]
    }

    fun add(entity: Entity) {
        entities.add(entity);
        entity.init(this);
    }

    fun tick() {
        for (i in entities.indices) {
            entities[i].tick()
        }
    }
}