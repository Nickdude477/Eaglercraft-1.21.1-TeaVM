package net.lax1dude.eaglercraft.client.gui;

import net.lax1dude.eaglercraft.client.EaglerCraft;

/**
 * Main menu GUI screen
 */
public class GuiMainMenu {
    
    public GuiMainMenu() {
    }
    
    public void render() {
        // TODO: Render main menu
        // - Title: "Eaglercraft 1.26"
        // - Buttons: "Singleplayer", "Multiplayer", "Options", "Quit"
        // - Background: Minecraft panorama or custom background
    }
    
    public void onSingleplayerClicked() {
        // Show world selection screen
    }
    
    public void onMultiplayerClicked() {
        // Show server list screen
    }
    
    public void onOptionsClicked() {
        // Show options screen
    }
    
    public void onQuitClicked() {
        EaglerCraft.getInstance().shutdown();
    }
}
