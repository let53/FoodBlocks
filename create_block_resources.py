#!/usr/bin/env python3
# Генератор ресурсов блоков для Minecraft Forge 1.20.1.
# Создаёт только JSON: blockstates, модели блока/предмета и рецепт.
# Java и локализацию не трогает.

import json
import re
from pathlib import Path

MOD_ID = "fb"
RESOURCES = Path("/storage/FC92-6E4C/Java/fb/src/main/resources")


def ask(label, default=""):
    value = input(f"{label}" + (f" [{default}]" if default else "") + ": ").strip()
    return value or default


def save_json(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(
        json.dumps(data, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8"
    )
    print(f"[OK] {path}")


def normalize_block_id(value):
    # POTATO_BLOCK -> potato_block
    value = value.strip().lower()
    value = re.sub(r"[^a-z0-9_]", "_", value)
    value = re.sub(r"_+", "_", value).strip("_")
    if not value:
        raise ValueError("Не задано имя блока.")
    return value


def normalize_item_id(value):
    value = value.strip().lower()
    if ":" not in value:
        value = f"minecraft:{value}"
    namespace, item = value.split(":", 1)
    if not re.fullmatch(r"[a-z0-9_.-]+", namespace):
        raise ValueError(f"Неверный namespace предмета: {namespace}")
    if not re.fullmatch(r"[a-z0-9_./-]+", item):
        raise ValueError(f"Неверный ID предмета: {item}")
    return value


def main():
    print("=== Генератор ресурсов блока (Forge 1.20.1) ===")
    print("Пример: POTATO_BLOCK")
    block_input = ask("Блок", "POTATO_BLOCK")
    block_id = normalize_block_id(block_input)

    print("\nИз чего крафтится блок?")
    print("Можно написать potato или minecraft:potato.")
    ingredient = normalize_item_id(ask("Крафт (из чего в блок)", "potato"))

    root = RESOURCES
    assets = root / "assets" / MOD_ID
    data = root / "data" / MOD_ID

    # Состояние блока -> модель блока
    save_json(
        assets / "blockstates" / f"{block_id}.json",
        {"variants": {"": {"model": f"{MOD_ID}:block/{block_id}"} }}
    )

    # Простая модель куба со всеми одинаковыми сторонами.
    save_json(
        assets / "models" / "block" / f"{block_id}.json",
        {
            "parent": "minecraft:block/cube_all",
            "textures": {"all": f"{MOD_ID}:block/{block_id}"}
        }
    )

    # Модель предмета блока использует модель самого блока.
    save_json(
        assets / "models" / "item" / f"{block_id}.json",
        {"parent": f"{MOD_ID}:block/{block_id}"}
    )

    # Девять одинаковых ингредиентов: 3x3 -> 1 блок.
    save_json(
        data / "recipes" / f"{block_id}.json",
        {
            "type": "minecraft:crafting_shaped",
            "pattern": ["XXX", "XXX", "XXX"],
            "key": {"X": {"item": ingredient}},
            "result": {"item": f"{MOD_ID}:{block_id}", "count": 1}
        }
    )
    save_json(
        data / "recipes" / f"{block_id}_unpack.json",
        {
            "type": "minecraft:crafting_shapeless",
            "ingredients": [{"item": f"{MOD_ID}:{block_id}"}],
            "result": {"item": f"{ingredient}", "count": 9}
        }
    )

    print("\nГотово!")
    print("Созданы только JSON-файлы ресурсов.")
    print("Java и ru_ru.json не создавались и не изменялись.")
    print(f"Положи текстуру сюда: {assets / 'textures' / 'block' / (block_id + '.png')}")


if __name__ == "__main__":
    try:
        main()
    except (OSError, ValueError) as error:
        raise SystemExit(f"Ошибка: {error}")
