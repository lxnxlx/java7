Проект «Геометрические фигуры»
Требуется JDK 17 или новее. Точка входа: ru.urfu.student.shapes.app.Main.

Структура:
src/ru/urfu/student/shapes/
  app/        Main — обычный запуск и демонстрация обработки ошибок.
  model/      Shape, Circle, Rectangle, FillStyle, Point — модель фигур.
  service/    Drawing — добавление, удаление, сортировка, план рисования.
  exception/  EmptyDrawingException и DrawingFullException.

Все предыдущие возможности сохранены:
- абстрактный Shape и два наследника;
- хранение и обработка через List<Shape>;
- сортировка фигур по площади через Comparable<Shape>;
- enum FillStyle с дополнительным полем displayName и осмысленным switch;
- неизменяемая record Point, реализующая Comparable<Point>;
- использование enum и record в модели и сервисе.

Исключения:
1. IllegalArgumentException (стандартное): радиус или сторона не является
   положительным конечным числом; также проверяется положительный лимит.
   Демонстрация: создание круга с радиусом -2.
2. NoSuchElementException (стандартное): попытка удалить фигуру из позиции,
   в которой нет фигур. Демонстрация: удаление в (9, 9).
3. EmptyDrawingException extends Exception (проверяемое):
   нельзя составить план пустого рисунка. Метод printDrawingPlan объявляет
   throws EmptyDrawingException, вызывающий код обрабатывает исключение.
4. DrawingFullException extends RuntimeException (непроверяемое):
   попытка добавить фигуру сверх заданного лимита.
   Проверка выполняется до изменения списка, исключение обрабатывается в Main.

Каждый сценарий ошибки имеет отдельный try/catch с конкретным типом.
После обработки ошибок показаны успешное удаление и повторное добавление.

Запуск в VS Code:
Откройте папку shapes-project и файл src/ru/urfu/student/shapes/app/Main.java.
Выберите JDK 17+ для проекта и нажмите Run над main.
Системная Java 8 для этого проекта не подходит.

Запуск из PowerShell при наличии javac и java одной версии в PATH:
1. Перейдите в папку shapes-project.
2. Выполните:
   New-Item -ItemType Directory -Force build | Out-Null
   $sources = Get-ChildItem -LiteralPath src -Recurse -Filter *.java
   javac -encoding UTF-8 -d build $sources.FullName
   java -cp build ru.urfu.student.shapes.app.Main

Фактический результат проверочного запуска сохранен в example-output.txt.

