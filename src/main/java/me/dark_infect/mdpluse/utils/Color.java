package me.dark_infect.mdpluse.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

/**
 * Утилитарный класс для работы с цветами и форматированием текста.
 * Поддерживает как старый ChatColor, так и новый Adventure API.
 * Совместим с Minecraft 1.21.11
 */
public final class Color {

        // Legacy ChatColor константы (для обратной совместимости)
        public static final String BLACK = ChatColor.BLACK.toString();
        public static final String DARK_BLUE = ChatColor.DARK_BLUE.toString();
        public static final String DARK_GREEN = ChatColor.DARK_GREEN.toString();
        public static final String DARK_AQUA = ChatColor.DARK_AQUA.toString();
        public static final String DARK_RED = ChatColor.DARK_RED.toString();
        public static final String DARK_PURPLE = ChatColor.DARK_PURPLE.toString();
        public static final String GOLD = ChatColor.GOLD.toString();
        public static final String GRAY = ChatColor.GRAY.toString();
        public static final String DARK_GRAY = ChatColor.DARK_GRAY.toString();
        public static final String BLUE = ChatColor.BLUE.toString();
        public static final String GREEN = ChatColor.GREEN.toString();
        public static final String AQUA = ChatColor.AQUA.toString();
        public static final String RED = ChatColor.RED.toString();
        public static final String LIGHT_PURPLE = ChatColor.LIGHT_PURPLE.toString();
        public static final String YELLOW = ChatColor.YELLOW.toString();
        public static final String WHITE = ChatColor.WHITE.toString();

        // Форматирование
        public static final String BOLD = ChatColor.BOLD.toString();
        public static final String ITALIC = ChatColor.ITALIC.toString();
        public static final String UNDERLINE = ChatColor.UNDERLINE.toString();
        public static final String STRIKETHROUGH = ChatColor.STRIKETHROUGH.toString();
        public static final String MAGIC = ChatColor.MAGIC.toString();
        public static final String RESET = ChatColor.RESET.toString();

        // Дополнительные цвета для 1.21+
        public static final String MINECOIN_GOLD = "#DDD605"; // HEX цвет золота Minecraft
        public static final String MATERIAL_QUARTZ = "#E3D4C4"; // Кварц
        public static final String MATERIAL_IRON = "#CECACA"; // Железо
        public static final String MATERIAL_NETHERITE = "#443A3B"; // Незерит
        public static final String MATERIAL_COPPER = "#B4684D"; // Медь
        public static final String MATERIAL_EMERALD = "#17DD62"; // Изумруд

        // Adventure API компоненты
        private static final LegacyComponentSerializer LEGACY_SERIALIZER =
                LegacyComponentSerializer.legacySection();

        private Color() {
                throw new IllegalStateException("Utility class");
        }

        /**
         * Преобразует HEX строку в Adventure TextColor
         */
        public static TextColor hex(String hex) {
                return TextColor.fromHexString(hex);
        }

        /**
         * Создает компонент с цветом из HEX
         */
        public static Component component(String text, String hexColor) {
                return Component.text(text).color(hex(hexColor));
        }

        /**
         * Создает компонент с именованным цветом
         */
        public static Component component(String text, NamedTextColor color) {
                return Component.text(text).color(color);
        }

        /**
         * Создает градиентный текст (требует Paper/Adventure API)
         */

        /**
         * Форматирует текст с legacy кодами цвета
         */
        public static String format(String text) {
                return ChatColor.translateAlternateColorCodes('&', text);
        }

        /**
         * Создает компонент из legacy строки
         */
        public static Component fromLegacy(String legacy) {
                return LEGACY_SERIALIZER.deserialize(format(legacy));
        }

        /**
         * Преобразует компонент в legacy строку
         */
        public static String toLegacy(Component component) {
                return LEGACY_SERIALIZER.serialize(component);
        }

        /**
         * Быстрые методы для цветного текста (старый стиль)
         */
        public static String black(String text) {
                return BLACK + text + RESET;
        }

        public static String darkBlue(String text) {
                return DARK_BLUE + text + RESET;
        }

        public static String darkGreen(String text) {
                return DARK_GREEN + text + RESET;
        }

        public static String darkAqua(String text) {
                return DARK_AQUA + text + RESET;
        }

        public static String darkRed(String text) {
                return DARK_RED + text + RESET;
        }

        public static String darkPurple(String text) {
                return DARK_PURPLE + text + RESET;
        }

        public static String gold(String text) {
                return GOLD + text + RESET;
        }

        public static String gray(String text) {
                return GRAY + text + RESET;
        }

        public static String darkGray(String text) {
                return DARK_GRAY + text + RESET;
        }

        public static String blue(String text) {
                return BLUE + text + RESET;
        }

        public static String green(String text) {
                return GREEN + text + RESET;
        }

        public static String aqua(String text) {
                return AQUA + text + RESET;
        }

        public static String red(String text) {
                return RED + text + RESET;
        }

        public static String lightPurple(String text) {
                return LIGHT_PURPLE + text + RESET;
        }

        public static String yellow(String text) {
                return YELLOW + text + RESET;
        }

        public static String white(String text) {
                return WHITE + text + RESET;
        }

        /**
         * Добавляет форматирование к тексту
         */
        public static String bold(String text) {
                return BOLD + text + RESET;
        }

        public static String italic(String text) {
                return ITALIC + text + RESET;
        }

        public static String underline(String text) {
                return UNDERLINE + text + RESET;
        }

        public static String strikethrough(String text) {
                return STRIKETHROUGH + text + RESET;
        }

        public static String magic(String text) {
                return MAGIC + text + RESET;
        }

        /**
         * Создает радужный текст (анимация цветов)
         */

        /**
         * Материальные цвета из Minecraft 1.21
         */
        public static class Material {
                public static final String QUARTZ = MATERIAL_QUARTZ;
                public static final String IRON = MATERIAL_IRON;
                public static final String NETHERITE = MATERIAL_NETHERITE;
                public static final String COPPER = MATERIAL_COPPER;
                public static final String EMERALD = MATERIAL_EMERALD;
                public static final String AMETHYST = "#9A5CC6";
                public static final String LAPIS = "#345EC3";
                public static final String DIAMOND = "#6FCDE7";
                public static final String GOLD = "#FAE456";
                public static final String REDSTONE = "#FC5F5F";

                private Material() {}
        }

        /**
         * Утилита для работы с компонентами
         */
        public static class Components {

                /**
                 * Создает кликабельный текст
                 */
                public static Component clickable(String text, String command, String hoverText) {
                        return Component.text(text)
                                .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand(command))
                                .hoverEvent(Component.text(hoverText));
                }

                /**
                 * Создает текст с подсказкой при наведении
                 */
                public static Component hoverable(String text, String hoverText) {
                        return Component.text(text)
                                .hoverEvent(Component.text(hoverText));
                }

                /**
                 * Создает текстовый компонент с переводом (translatable)
                 */
                public static Component translatable(String key, Component... args) {
                        return Component.translatable(key, args);
                }
        }

        /**
         * Быстрые стили для сообщений
         */
        public static class Styles {
                public static final Component ERROR = Component.text("✘ ").color(NamedTextColor.RED);
                public static final Component SUCCESS = Component.text("✔ ").color(NamedTextColor.GREEN);
                public static final Component WARNING = Component.text("⚠ ").color(NamedTextColor.YELLOW);
                public static final Component INFO = Component.text("ℹ ").color(NamedTextColor.AQUA);
                public static final Component QUESTION = Component.text("? ").color(NamedTextColor.LIGHT_PURPLE);

                private Styles() {}
        }

        /**
         * Совместимость со старыми системами плагинов
         */
        @Deprecated
        public static String translateAlternateColorCodes(char altColorChar, String text) {
                return ChatColor.translateAlternateColorCodes(altColorChar, text);
        }

        /**
         * Устаревшие методы для обратной совместимости
         */
        @Deprecated
        public static final String LIGTH_GREEN = GREEN;
        @Deprecated
        public static final String GREY = GRAY;
        @Deprecated
        public static final String DARK_GREY = DARK_GRAY;
}