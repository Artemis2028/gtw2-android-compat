package com.apollodevelopments.GNW.nations;

import com.apollodevelopments.GNW.AiOff;
import com.apollodevelopments.GNW.sim.*;
import java.io.PrintWriter;
import java.util.*;
import org.junit.Test;

/** Scratch measurement (not committed): prints deployment numbers for the spec. */
public class ZzSpecMeasureTest {
    @Test(timeout = 600000)
    public void measure() throws Exception {
        PrintWriter out = new PrintWriter("/workspace/gtw-rename/spec/measure.txt");
        for (Side a : Side.values()) {
            for (Side b : new Side[]{Side.USA, Side.RUSSIA}) {
                if (a == b) continue;
                for (int defcon : new int[]{0, 3}) {
                    for (Difficulty lvl : Difficulty.values()) {
                        WorldRegions.get().reset(); AlliancePicker.reset(); AiOff.reset();
                        Difficulty.setInProgress(lvl);
                        WorldRegions.get().install(LaunchSetupTest.parseWorld());
                        Match m = Match.create(a, b, defcon);
                        if (defcon > 0) new AlliancePicker().assignAllies(defcon, m.player());
                        RoundSetup.deploy(m, RoundSetup.gridFromWorld());
                        for (Player p : m.sides) {
                            int cities = 0, pop = 0;
                            Map<String, Integer> w = new TreeMap<String, Integer>();
                            for (MapUnit u : p.units) {
                                if (u instanceof City) { cities++; pop += ((City) u).population; }
                                else if (u instanceof Launcher) {
                                    Launcher l = (Launcher) u;
                                    String k = l.kind + "" + l.yield + "x" + l.ammo;
                                    w.merge(k, 1, Integer::sum);
                                }
                            }
                            List<String> regs = new ArrayList<String>();
                            for (Region r : p.regions()) regs.add(r.name);
                            out.println(a + "v" + b + " d" + defcon + " " + lvl + " " + (p.human ? "H" : "AI") + " " + p.side
                                    + " regions=" + regs + " popSlots=" + p.arsenal.populationCount + " siloSlots=" + p.arsenal.siloCount
                                    + " subSlots=" + p.arsenal.submarineCount + " maxPts=" + p.arsenal.maxPoints
                                    + " budget=" + p.launchBudget + " cities=" + cities + " pop=" + pop + " pPop=" + p.population
                                    + " remW=" + p.remainingWeapons + " units=" + w);
                        }
                    }
                }
            }
        }
        out.close();
    }
}
