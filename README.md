# Бібліотека — MongoDB Atlas

Java-клієнт на Spring Boot для практичної роботи № 4 працює з колекцією `library.loans`. Файл [library.csv](src/main/resources/library.csv) містить 12 бібліотечних видач. Для збірки потрібні JDK 17 або новіша сумісна версія та Maven.

## Підключення

1. В Atlas створи проєкт `Library` і кластер Free (M0) `LibraryCluster`.
2. У **Database Access** створи користувача з роллю `readWrite` для `library`. У **Network Access** додай поточну публічну IP-адресу.
3. У **Connect → Drivers → Java** скопіюй URI. Підстав свої облікові дані та вкажи базу `library`. Якщо в імені чи паролі є зарезервовані символи URI, застосуй percent-encoding.
4. В IntelliJ IDEA відкрий **Run → Edit Configurations → LibraryApplication → Environment variables**, задай локальну змінну `MONGO_URI` і запусти `com.library.LibraryApplication`.

Формат URI — `mongodb+srv://USER:PASSWORD@HOST/library?retryWrites=true&w=majority`. Справжнє значення зберігай локально, поза Git. Для запуску з PowerShell:

```powershell
$atlasUri = Read-Host 'MongoDB Atlas URI' -AsSecureString
$env:MONGO_URI = [System.Net.NetworkCredential]::new('', $atlasUri).Password
mvn clean package
java -jar target/library-1.0.0.jar
```

## Імпорт та перевірка

1. Підключи Compass до `LibraryCluster`, створи `library.loans` і імпортуй `src/main/resources/library.csv` через **Add Data → Import JSON or CSV file**. Вибери кому як роздільник і `String` для всіх шести полів.
2. Перед тестом запусти клієнт і виконай команду `3`, щоб очистити навчальну колекцію. Вона видаляє всі її документи. Переконайся, що залишилося 0.
3. Виконай `1, 2, 3, 1, 4`. Очікувана кількість документів після кожної команди — **12, 12, 0, 12, 12**. Команда `1` додає нові документи й може створити дублікати, якщо колекцію не очищено.
4. Щоб зберегти лог, виконай послідовність із [commands.txt](commands.txt) замість ручного введення після очищення колекції:

   ```powershell
   cmd /c "java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -jar target\library-1.0.0.jar < commands.txt > target\run-atlas.log 2>&1"
   Get-Content target/run-atlas.log -Encoding UTF8
   Remove-Item Env:MONGO_URI
   ```

## Матеріали для звіту

| Скриншот | Що має бути видно |
|---|---|
| Data Explorer | `library.loans → Documents`, 12 документів |
| MongoDB Compass | `library.loans` у кластері Atlas, 12 документів |
| Atlas Charts | Панель `Library Analytics`, Bar Chart із джерела `library.loans`, категорія `readerCategory`, агрегація Count для `_id`, заголовок «Кількість видач за категоріями читачів» |
| Metrics | Графіки активності `LibraryCluster` |
| Data Modeling | Діаграма `Library model`, згенерована для `library.loans` |
| Консоль | Фактичне виконання `1, 2, 3, 1, 4` |

Історичні [логи](run.log) і [скриншот Compass](screenshots/compass.png) ілюструють попередній запуск із локальною MongoDB. Перед публікацією матеріалів з Atlas перевір, що вони не містять облікових даних.

[Створення Free-кластера](https://www.mongodb.com/docs/atlas/tutorial/deploy-free-tier-cluster/), [Atlas Charts](https://www.mongodb.com/docs/charts/), [метрики](https://www.mongodb.com/docs/atlas/monitor-cluster-metrics/), [генерація діаграми](https://www.mongodb.com/docs/atlas/atlas-ui/data-modeling/generate-diagram/).
