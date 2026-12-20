# Docker и CI/CD — Конвертер единиц

## Сборка образа локально

```bash
docker build -t unit-converter2:local .
```

Сборка проходит в два этапа (multi-stage): на первом Maven в контейнере собирает
`target/app.jar`, на втором jar переносится в лёгкий образ с JRE 17.

## Запуск контейнера

Программа интерактивная, поэтому запускать нужно с флагом `-it`:

```bash
docker run -it --rm unit-converter2:local
```

Далее программа предложит меню:

```
Конвертер единиц: 1 — температура, 2 — длина
```

Ввод по строкам: номер режима, исходная единица, целевая единица, значение
(например: `2`, `km`, `m`, `10` → `10.0 km = 10000.0 m`).

Поддерживаемые единицы:

- температура: C, F, K
- длина: m, km, ft, mi, in

## Публикация образа

При пуше в репозиторий срабатывает пайплайн `.github/workflows/ci-cd.yml`:

1. job `build` — собирает проект и тесты на JDK 17, публикует `app.jar` как артефакт;
2. job `docker` — собирает образ и публикует его в GHCR:

```
ghcr.io/mariybelova/unit-converter2:1.0.0
ghcr.io/mariybelova/unit-converter2:latest
```

## Скачивание готового образа

```bash
docker pull ghcr.io/mariybelova/unit-converter2:1.0.0
docker run -it --rm ghcr.io/mariybelova/unit-converter2:1.0.0
```

Примечание: после первого релиза пакет в GHCR по умолчанию приватный —
открыть его можно в разделе Packages репозитория (Package settings → Change visibility → Public).
