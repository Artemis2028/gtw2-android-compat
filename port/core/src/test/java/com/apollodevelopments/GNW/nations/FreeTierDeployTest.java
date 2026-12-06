package com.apollodevelopments.GNW.nations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.apollodevelopments.GNW.AiOff;
import com.apollodevelopments.GNW.sim.AlliancePicker;
import com.apollodevelopments.GNW.sim.Difficulty;
import com.apollodevelopments.GNW.sim.Match;
import com.apollodevelopments.GNW.sim.RoundSetup;
import com.apollodevelopments.GNW.sim.WorldRegions;
import org.junit.Before;
import org.junit.Test;

/** Free game: the AI gets no automatic allies either, but the round still deploys. */
public class FreeTierDeployTest {

    @Before
    public void fresh() {
        WorldRegions.get().reset();
        AlliancePicker.reset();
        AiOff.reset();
        Difficulty.setInProgress(Difficulty.NORMAL);
    }

    @Test(timeout = 60000)
    public void freeRoundGivesTheAiNoAllies() throws Exception {
        WorldRegions.get().install(LaunchSetupTest.parseWorld());
        Match match = Match.create(Side.USA, Side.RUSSIA, 5);
        int homes = match.opponent().regionCount();
        RoundSetup.deploy(match, RoundSetup.gridFromWorld(), false);
        assertEquals(homes, match.opponent().regionCount());
        assertTrue(match.opponent().arsenal.autoDeployed);
    }

    @Test(timeout = 60000)
    public void fullGameRoundStillAssignsAiAllies() throws Exception {
        WorldRegions.get().install(LaunchSetupTest.parseWorld());
        Match match = Match.create(Side.USA, Side.RUSSIA, 5);
        int homes = match.opponent().regionCount();
        RoundSetup.deploy(match, RoundSetup.gridFromWorld(), true);
        assertTrue(match.opponent().regionCount() > homes);
    }
}
