# Тесты Hangman

Файлы: `inputNN.txt` (ввод) и `outputNN.txt` (ожидаемый вывод, без ANSI-цветов).
Слово выбирается случайно, поэтому для каждого теста задан seed (`seeds.txt`), который передаётся первым аргументом программы:

    java Hangman <seed> < tests/inputNN.txt

| № | Что проверяет | Режим / слово | Seed | Итог |
|---|---------------|---------------|------|------|
| 01 | Easy, 6 ошибок подряд, проигрыш | Easy, short (wolf) | 3 | LOST, 0 |
| 02 | Hard, все буквы верно | Hard, short (cat) | 18 | WIN, 90 |
| 03 | Hard, 3 ошибки, проигрыш | Hard, long (elephant) | 12416 | LOST, 0 |
| 04 | Слово целиком с первой попытки | Easy, short (dog) | 6 | WIN, 60 |
| 05 | Неверное слово, потом буквы | Medium, short (fox) | 4 | WIN, 60 |
| 06 | Повтор буквы ("already used") | Easy, short (java) | 5 | WIN, 60 |
| 07 | Две подсказки, третья недоступна | Easy, short (pizza) | 9 | WIN, 40 |
| 08 | Подсказка в Hard (0 подсказок) | Hard, short (bear) | 10 | WIN, 90 |
| 09 | Неверный выбор меню (5, 0, 3) | Medium, short (code) | 2 | WIN, 80 |
| 10 | Заглавные буквы | Easy, short (tiger) | 7 | WIN, 60 |
| 11 | Play again, счёт копится | Easy short (cat) + Hard long (germany) | 18 | WIN, затем LOST, 60 |
| 12 | Подсказка на последней жизни запрещена | Medium, short (horse) | 1 | WIN, 20 |
| 13 | Три неверных слова подряд | Hard, long (keyboard) | 1 | LOST, 0 |
