package com.apollodevelopments.GNW.c;

final class SettingsVolumeClick extends com.badlogic.gdx.f.a.Cg {
    final /* synthetic */ com.badlogic.gdx.f.a.a.Cc a;

    SettingsVolumeClick(com.badlogic.gdx.f.a.a.Cc cc) {
        this.a = cc;
    }

    @Override // com.badlogic.gdx.f.a.Cg
    public final boolean a() {
        com.apollodevelopments.GNW.settings.GameSettings gs = com.apollodevelopments.GNW.settings.GameSettings.get();
        gs.cycleVolume();
        gs.saveVolume();
        this.a.a(gs.volumeLabel());
        return true;
    }
}
