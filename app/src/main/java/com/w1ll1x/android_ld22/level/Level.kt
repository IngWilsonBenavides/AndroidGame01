package com.w1ll1x.android_ld22.level

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.levelgen.NoiseMap
import com.w1ll1x.android_ld22.level.tile.Tile
import java.util.Collections


class Level(var w: Int, var h: Int) {
    var tiles: ByteArray
    var data: ByteArray
    var entitiesInTiles: Array<MutableList<Entity>>

    var grassColor: Int = 141

    var entities = mutableListOf<Entity>()
    private val spriteSorter: Comparator<Entity> = object : Comparator<Entity> {
        override fun compare(e0: Entity, e1: Entity): Int {
            if (e1.y < e0.y) return +1
            if (e1.y > e0.y) return -1
            return 0
        }
    }

    init {
        entitiesInTiles = Array(w * h) { mutableListOf() }
        val maps: Array<ByteArray> = NoiseMap.getMap(w, h)
        tiles = maps[0]
        data = maps[1]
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

    private val rowSprites = mutableListOf<Entity>()
    fun renderSprites(screen: Screen, xScroll: Int, yScroll: Int) {
        val xo = xScroll shr 4
        val yo = yScroll shr 4
        val w = (screen.w + 15) shr 4
        val h = (screen.h + 15) shr 4

        screen.setOffset(xScroll, yScroll)

        for (y in yo..(h + yo)) {
            for (x in xo..(w + xo)) {
                if (x !in 0 until this.w || y !in 0 until this.h) continue
                rowSprites += entitiesInTiles[x + y * this.w]
            }
            if (rowSprites.isNotEmpty()) {
                sortAndRender(screen, rowSprites)
            }
            rowSprites.clear()
        }

        screen.setOffset(0, 0)
    }

    private fun sortAndRender(screen: Screen, list: List<Entity>) {
        Collections.sort(list, spriteSorter)
        for (i in list.indices) {
            list[i].render(screen)
        }
    }

    internal fun getTile(x: Int, y: Int): Tile {
        if (x < 0 || y < 0 || x >= w || y >= h) return Tile.rock
        return Tile.tiles[this.tiles[x + y * w].toInt()]
    }

    fun setTile(x: Int, y: Int, t: Tile, dataVal: Int) {
        if (x < 0 || y < 0 || x >= w || y >= h)
            return
        tiles[x + y * w] = t.id
        data[x + y * w] = dataVal.toByte()
    }

    fun getData(x: Int, y: Int): Int {
        if (x < 0 || y < 0 || x >= w || y >= h)
            return 0
        return data[x + y * w].toInt() and 0xff
    }

    fun setData(x: Int, y: Int, value: Int) {
        if (x < 0 || y < 0 || x >= w || y >= h)
            return
        data[x + y * w] = value.toByte()
    }

    fun add(entity: Entity) {
        entities.add(entity)
        entity.init(this)
        insertEntity(entity.x shr 4, entity.y shr 4, entity)
    }

    private fun insertEntity(x: Int, y: Int, e: Entity) {
        if (x < 0 || y < 0 || x >= w || y >= h) return
        entitiesInTiles[x + y * w].add(e)
    }

    private fun removeEntity(x: Int, y: Int, e: Entity) {
        if (x < 0 || y < 0 || x >= w || y >= h) return
        entitiesInTiles[x + y * w].remove(e)
    }

    fun tick() {
        var i = 0
        while (i < entities.size) {
            val e = entities[i]
            val xto = e.x shr 4
            val yto = e.y shr 4
            e.tick()
            if (e.removed) {
                entities.removeAt(i--)
                removeEntity(xto, yto, e)
            } else {
                val xt = e.x shr 4
                val yt = e.y shr 4

                if (xto != xt || yto != yt) {
                    removeEntity(xto, yto, e)
                    insertEntity(xt, yt, e)
                }
            }
            i++
        }
    }

    fun getEntities(x0: Int, y0: Int, x1: Int, y1: Int): MutableList<Entity> {
        val result = mutableListOf<Entity>()

        val xt0 = (x0 shr 4) - 1
        val yt0 = (y0 shr 4) - 1
        val xt1 = (x1 shr 4) + 1
        val yt1 = (y1 shr 4) + 1

        for (y in yt0..yt1) {
            for (x in xt0..xt1) {
                if (x < 0 || y < 0 || x >= w || y >= h) continue
                val tileEntities = entitiesInTiles[x + y * this.w]
                for (e in tileEntities) {
                    if (e.intersects(x0, y0, x1, y1)) {
                        result.add(e)
                    }
                }
            }
        }

        return result
    }
}