# FlakyDetector

Учебная задача: найти flaky-тесты, сравнив два прогона.

## Что делает

`FlakyDetector` работает со списком строк вида `ИмяТеста|СТАТУС`.

- `failed(run)` — имена тестов со статусом `FAILED`.
- `passed(run)` — имена тестов со статусом `PASSED`.
- `flaky(run1, run2)` — тесты, которые упали в первом прогоне и прошли во втором.
- `statusSummary(run)` — количество тестов по каждому статусу.

`CommentTest` упал в обоих прогонах, поэтому в flaky-кандидаты не попадает.

## Запуск

```powershell
mvn test
mvn compile
java -cp target/classes Main
```

Или запустить `Main` из IDE.

Ожидаемый вывод:

```text
Flaky-кандидаты: [CreateTaskTest]
Прогон 2, сводка: {PASSED=3, FAILED=1}
```
