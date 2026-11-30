package com.gtnewhorizons.neirecipepanel.client.gui;

import codechicken.nei.recipe.GuiRecipeButton;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

/**
 * Adds the "imprint panel" button to NEI's recipe screen. Above the favourite / overlay buttons.
 */
public class GuiRecipeButtonHandler {

    @SubscribeEvent
    public void onUpdateRecipeButtons(GuiRecipeButton.UpdateRecipeButtonsEvent.Post event) {
        event.buttonList.add(new GuiRecipePanelButton(event.handlerRef, 0, 0));
    }
}
