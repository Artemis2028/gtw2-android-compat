package com.apollodevelopments.GNW.screens;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.badlogic.gdx.math.Vector3;
import com.apollodevelopments.GNW.map.WorldMap;
import com.apollodevelopments.GNW.nations.Nations;
import com.apollodevelopments.GNW.nations.Side;

import org.junit.Test;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;

public class NationPreviewLayoutTest {

    @Test
    public void nationFontPrefersHalfButtonHeightButShrinksToFitSouthAmerica() {
        int target = Math.round(NationPreviewLayout.BUTTON_HEIGHT
                * NationPreviewLayout.NATION_FONT_HEIGHT_RATIO);
        assertEquals(77, target);
        assertEquals(target, NationPreviewLayout.nationFontUiSize(
                NationPreviewLayout.BUTTON_WIDTH, NationPreviewLayout.BUTTON_HEIGHT,
                500f, target));
        int shrunk = NationPreviewLayout.nationFontUiSize(
                NationPreviewLayout.BUTTON_WIDTH, NationPreviewLayout.BUTTON_HEIGHT,
                700f, target);
        assertTrue("should shrink when SOUTH AMERICA overflows", shrunk < target);
        assertTrue(shrunk >= 24);
        float maxW = NationPreviewLayout.BUTTON_WIDTH - NationPreviewLayout.NATION_FONT_WIDTH_PAD;
        assertTrue(700f * shrunk / (float) target <= maxW + 0.01f);
    }

    @Test
    public void cellsMatchPickOrderTopRowFirst() {
        float[] cells = NationPreviewLayout.cells(0f, 100f, 1920f, 400f);
        assertEquals(Nations.PICK_ORDER.length * 4, cells.length);
        // USA top-left
        assertEquals(0f, cells[0], 0.01f);
        assertEquals(300f, cells[1], 0.01f);
        assertEquals(640f, cells[2], 0.01f);
        assertEquals(200f, cells[3], 0.01f);
        // SOUTH AMERICA bottom-right
        int sa = 5 * 4;
        assertEquals(1280f, cells[sa], 0.01f);
        assertEquals(100f, cells[sa + 1], 0.01f);
    }

    @Test
    public void fittedCornersStayInsideTheCell() {
        float[] fit = NationPreviewLayout.fit(0f, 0f, 400f, 800f, 10f, 20f, 200f, 160f, 20f);
        float[] xs = {0f, 400f, 0f, 400f};
        float[] zs = {0f, 0f, 800f, 800f};
        for (int i = 0; i < 4; i++) {
            float x = NationPreviewLayout.screenX(xs[i], fit);
            float y = NationPreviewLayout.screenY(zs[i], fit);
            assertTrue("x " + x, x >= 10f - 0.05f && x <= 210f + 0.05f);
            assertTrue("y " + y, y >= 20f - 0.05f && y <= 180f + 0.05f);
        }
    }

    @Test
    public void everyHomeSilhouetteFitsItsPickCell() throws Exception {
        WorldMap map = loadMap();
        float[] cells = NationPreviewLayout.cells(0f, 400f, 1920f, 500f);
        for (int i = 0; i < Nations.PICK_ORDER.length; i++) {
            Side side = Nations.PICK_ORDER[i];
            float cellW = cells[i * 4 + 2];
            float cellH = cells[i * 4 + 3];
            List<List<Vector3>> rings = NationPreviewLayout.previewRings(
                    NationPreviewLayout.homeRings(map, side),
                    cellW, cellH, NationPreviewLayout.CELL_PAD);
            assertTrue(side + " has no home rings", !rings.isEmpty());
            float[] box = NationPreviewLayout.bounds(rings);
            assertNotNull(side + " bounds", box);
            float cellX = cells[i * 4];
            float cellY = cells[i * 4 + 1];
            float[] fit = NationPreviewLayout.fit(box[0], box[1], box[2], box[3],
                    cellX, cellY, cellW, cellH, NationPreviewLayout.CELL_PAD);
            assertTrue(side + " scale", fit[0] > 0f);
            int points = 0;
            for (int r = 0; r < rings.size(); r++) {
                List<Vector3> ring = rings.get(r);
                for (int p = 0; p < ring.size(); p++) {
                    Vector3 v = ring.get(p);
                    float x = NationPreviewLayout.screenX(v.x, fit);
                    float y = NationPreviewLayout.screenY(v.z, fit);
                    assertTrue(side + " clipped x=" + x + " y=" + y,
                            x >= cellX - 0.5f && x <= cellX + cellW + 0.5f
                                    && y >= cellY - 0.5f && y <= cellY + cellH + 0.5f);
                    points++;
                }
            }
            assertTrue(side + " empty", points > 0);
        }
    }

    @Test
    public void russiaPreviewDropsDatelineScrapAndUsaKeepsAlaska() throws Exception {
        WorldMap map = loadMap();
        float cellW = 640f;
        float cellH = 250f;
        List<List<Vector3>> russiaAll = NationPreviewLayout.homeRings(map, Side.RUSSIA);
        List<List<Vector3>> russia = NationPreviewLayout.previewRings(
                russiaAll, cellW, cellH, NationPreviewLayout.CELL_PAD);
        assertTrue("russia should keep the mainland", russia.size() >= 1);
        assertTrue("russia should drop the wrapped Chukotka scrap",
                russia.size() < russiaAll.size());
        float[] box = NationPreviewLayout.bounds(russia);
        assertTrue("russia preview should not span the whole world",
                box[2] - box[0] < 2000f);

        List<List<Vector3>> usaAll = NationPreviewLayout.homeRings(map, Side.USA);
        List<List<Vector3>> usa = NationPreviewLayout.previewRings(
                usaAll, cellW, cellH, NationPreviewLayout.CELL_PAD);
        assertEquals("USA preview should keep alaska", usaAll.size(), usa.size());
    }

    private static WorldMap loadMap() throws Exception {
        String[] candidates = {
                "../../src/android/src/main/assets/world.svg",
                "../src/android/src/main/assets/world.svg",
                "src/android/src/main/assets/world.svg",
                "../android/src/main/assets/world.svg"
        };
        File file = null;
        for (int i = 0; i < candidates.length; i++) {
            File f = new File(candidates[i]);
            if (f.isFile()) {
                file = f;
                break;
            }
        }
        if (file == null) {
            throw new AssertionError("world.svg not found");
        }
        FileInputStream in = new FileInputStream(file);
        try {
            return WorldMap.load(in);
        } finally {
            in.close();
        }
    }
}
