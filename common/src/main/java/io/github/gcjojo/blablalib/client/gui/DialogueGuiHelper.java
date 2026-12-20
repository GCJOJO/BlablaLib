package io.github.gcjojo.blablalib.client.gui;

import io.github.gcjojo.blablalib.dialogues.actions.DialogueChoice;
import io.github.gcjojo.liblib.client.gui.elements.GuiBoxContainer;
import io.github.gcjojo.liblib.client.gui.elements.GuiButton;
import io.github.gcjojo.liblib.client.gui.elements.GuiRichText;
import io.github.gcjojo.liblib.client.gui.elements.GuiScrollbarContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.Vec2;

import java.util.List;
import java.util.function.Consumer;

public class DialogueGuiHelper {
    private DialogueGuiHelper() {}

    public static Font getFont() {
        return Minecraft.getInstance().font;
    }

    public static void playSound(SoundEvent sound) {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(sound, 1.0f));
    }

    public static GuiRichText createRichText(DialogueScreen screen, Component text) {
        return new GuiRichText(screen, text);
    }

    public static GuiBoxContainer createChoiceButtons(DialogueScreen screen, List<DialogueChoice.Option> options,
                                                      int buttonWidth, int buttonHeight,
                                                      Consumer<DialogueChoice.Option> onClick) {
        GuiBoxContainer container = new GuiScrollbarContainer(screen, buttonWidth + 2,
                (buttonHeight + 8) * options.size(), GuiBoxContainer.BoxDirection.Vertical);
        container.setChildrenMargin(8);

        int buttonIndex = 0;
        for (DialogueChoice.Option option : options) {
            GuiButton button = new GuiButton(screen, Component.translatable(option.name()), () -> onClick.accept(option));
            button.setWidth(buttonWidth);
            button.setHeight(buttonHeight);
            button.setDrawOffset(new Vec2(button.getWidth() * 0.5f,
                    buttonIndex * (button.getHeight() + 4) + button.getHeight() * 0.5f));
            container.addChild(button);
            buttonIndex++;
        }
        return container;
    }
}
