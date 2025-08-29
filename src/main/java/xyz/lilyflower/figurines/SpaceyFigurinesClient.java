package xyz.lilyflower.figurines;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.impl.launch.FabricLauncher;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.apache.commons.lang3.text.WordUtils;

import java.nio.file.Path;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class SpaceyFigurinesClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            if (stack.getItem() instanceof SpaceyFigurines.FigurineItem figurine) {
                lines.add(Text.literal("Category: ").append(Text.literal(WordUtils.capitalize(figurine.category.name().toLowerCase(Locale.ROOT))).formatted(figurine.category.colour)));
                lines.add(Text.literal("Number: ").append(Text.literal(Integer.toString(figurine.index)).formatted(Formatting.GRAY)));
                lines.add(Text.literal("Description: ").append(Text.literal(figurine.description).formatted(Formatting.GRAY)));
            }
        });
        Optional<ModContainer> minecraft = FabricLoader.getInstance().getModContainer("minecraft");
        Optional<ModContainer> figurines = FabricLoader.getInstance().getModContainer(SpaceyFigurines.MOD_ID);
        if (minecraft.isPresent() && figurines.isPresent()) {
            ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.ofVanilla(SpaceyFigurines.MOD_ID),
                    new PseudoVanillaContainer(minecraft.get(), figurines.get()), 
                    Text.literal(SpaceyFigurines.MOD_ID),
                    ResourcePackActivationType.DEFAULT_ENABLED
            );
        }
    }

    public record PseudoVanillaContainer(ModContainer original, ModContainer figurines) implements ModContainer {

        @Override
        public ModMetadata getMetadata() {
            return this.figurines.getMetadata();
        }

        @Override
        public List<Path> getRootPaths() {
            return Collections.singletonList(FabricLoader.getInstance().getGameDir());
        }

        @Override
        public ModOrigin getOrigin() {
            return this.figurines.getOrigin();
        }

        @Override
        public Optional<ModContainer> getContainingMod() {
            return this.figurines.getContainingMod();
        }

        @Override
        public Collection<ModContainer> getContainedMods() {
            return this.figurines.getContainedMods();
        }

        @Override
        public Path getRootPath() {
            return FabricLoader.getInstance().getGameDir();
        }

        @Override
        public Path getPath(String file) {
            return this.figurines.getPath(file);
        }
    }
}
