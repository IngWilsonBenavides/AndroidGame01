package com.w1ll1x.ld22.gfx

import android.graphics.Bitmap
import android.graphics.Color
import android.util.Log

/**
 * Clase encargada de renderizar el juego
 */
class Renderer(private val width: Int, private val height: Int, private val spriteSheet: Bitmap) {
    companion object {
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1
        private const val BIT_MIRROR_X = 0x01
        private const val BIT_MIRROR_Y = 0x02
    }

    // Buffer para el frame que se está renderizando
    private val frameBuffer: Bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    private val pixelData = IntArray(width * height)

    // Paleta de colores para la renderización
    private val palette = intArrayOf(
        0xFF00FF,  // 0: Magenta (fondo)
        0x00FFFF,  // 1: Cyan
        0xFFFF00,  // 2: Amarillo
        0xFFFFFF   // 3: Blanco (letra F)
    )

    // Datos de tiles
    private val databits = IntArray(MAP_WIDTH * MAP_WIDTH) { BIT_MIRROR_X }

    // Sprite sheet procesado
    private val sheetData: IntArray
    private val sheetWidth: Int
    private val sheetHeight: Int

    init {
        // Procesar los datos de la hoja de sprites
        sheetWidth = spriteSheet.width
        sheetHeight = spriteSheet.height
        sheetData = processSpritesheetData(spriteSheet)

        // Llenar el framebuffer con color magenta inicialmente
        frameBuffer.eraseColor(Color.MAGENTA)
    }

    /**
     * Procesa la hoja de sprites para convertir colores a índices de paleta
     */
    private fun processSpritesheetData(sheet: Bitmap): IntArray {
        val data = IntArray(sheet.width * sheet.height)
        val pixels = IntArray(sheet.width * sheet.height)
        sheet.getPixels(pixels, 0, sheet.width, 0, 0, sheet.width, sheet.height)

        for (i in pixels.indices) {
            val pixel = pixels[i]
            val r = Color.red(pixel)
            val g = Color.green(pixel)
            val b = Color.blue(pixel)

            // Convertir a índice de paleta (0-3)
            data[i] = when {
                r > 200 && g > 200 && b > 200 -> 3  // Blanco (letra F)
                else -> 0  // Negro (fondo)
            }
        }

        // Debug: imprimir los primeros 8x8 píxeles
        val builder = StringBuilder("Sprite data (8x8):\n")
        for (y in 0 until 8) {
            for (x in 0 until 8) {
                builder.append(data[y * sheet.width + x])
                builder.append(" ")
            }
            builder.append("\n")
        }
        Log.d("Renderer", builder.toString())

        return data
    }

    /**
     * Renderiza el frame actual
     */
    fun render() {
        // Limpiar el buffer con color magenta
        pixelData.fill(palette[0])

        // Renderizar tiles
        renderTiles()

        // Actualizar el bitmap
        frameBuffer.setPixels(pixelData, 0, width, 0, 0, width, height)
    }

    /**
     * Renderiza los tiles en el buffer
     */
    private fun renderTiles() {
        for (y in 0 until height) {
            for (x in 0 until width) {
                // Obtener la posición en la hoja de sprites
                val tileX = (x / 8)
                val tileY = (y / 8)
                val tileIndex = (tileX and MAP_WIDTH_MASK) + (tileY and MAP_WIDTH_MASK) * MAP_WIDTH

                // Obtener la posición dentro del tile (0-7)
                val tilePixelX = x % 8
                val tilePixelY = y % 8

                // Aplicar reflejo en X
                val bits = databits[tileIndex]
                val pixelX = if ((bits and BIT_MIRROR_X) > 0) 7 - tilePixelX else tilePixelX

                // Obtener el índice de color del sprite sheet
                val spritePixelIndex = tilePixelY * sheetWidth + pixelX
                val colorIndex = if (spritePixelIndex < sheetData.size) sheetData[spritePixelIndex] else 0

                // Asignar el color al pixel del frame
                pixelData[y * width + x] = palette[colorIndex]
            }
        }
    }

    /**
     * Devuelve el buffer de frame actual
     */
    fun getFrameBuffer(): Bitmap {
        return frameBuffer
    }
}