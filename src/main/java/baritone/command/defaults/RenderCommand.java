/*
 * This file is part of Baritone.
 *
 * Baritone is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Baritone is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Baritone.  If not, see <https://www.gnu.org/licenses/>.
 */

package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidStateException;
import baritone.api.utils.BetterBlockPos;
import net.minecraft.client.renderer.LevelRenderer;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class RenderCommand extends Command {

    public RenderCommand(IBaritone baritone) {
        super(baritone, "render");
    }

    @Override
    public void execute(String label, IArgConsumer args) throws CommandException {
        args.requireMax(0);
        BetterBlockPos origin = ctx.playerFeet();
        int renderDistance = (ctx.minecraft().options.renderDistance().get() + 1) * 16;
        refreshChunks(ctx.minecraft().levelRenderer, origin, renderDistance);
        logDirect("Done");
    }

    private static void refreshChunks(LevelRenderer levelRenderer, BetterBlockPos origin, int renderDistance) throws CommandException {
        try {
            Method resetLevelRenderData = levelRenderer.getClass().getMethod("resetLevelRenderData");
            resetLevelRenderData.invoke(levelRenderer);
            return;
        } catch (NoSuchMethodException ignored) {
        } catch (ReflectiveOperationException e) {
            throw new CommandInvalidStateException("Unable to refresh chunk rendering: " + e.getMessage());
        }

        try {
            Method allChanged = levelRenderer.getClass().getMethod("allChanged");
            allChanged.invoke(levelRenderer);
            return;
        } catch (NoSuchMethodException ignored) {
        } catch (ReflectiveOperationException e) {
            throw new CommandInvalidStateException("Unable to refresh chunk rendering: " + e.getMessage());
        }

        try {
            Method setBlocksDirty = levelRenderer.getClass().getMethod("setBlocksDirty", int.class, int.class, int.class, int.class, int.class, int.class);
            setBlocksDirty.invoke(levelRenderer, origin.x() - renderDistance, origin.y() - renderDistance, origin.z() - renderDistance, origin.x() + renderDistance, origin.y() + renderDistance, origin.z() + renderDistance);
        } catch (ReflectiveOperationException e) {
            throw new CommandInvalidStateException("Unable to refresh chunk rendering: " + e.getMessage());
        }
    }

    @Override
    public Stream<String> tabComplete(String label, IArgConsumer args) {
        return Stream.empty();
    }

    @Override
    public String getShortDesc() {
        return "Fix glitched chunks";
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList(
                "The render command fixes glitched chunk rendering without having to reload all of them.",
                "",
                "Usage:",
                "> render"
        );
    }
}
