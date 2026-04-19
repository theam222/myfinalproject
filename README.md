 ATM Transaction Logger
👤 Author
Amir Salamov
 📌 Project Description
ATM Transaction Logger — это консольное Java-приложение, которое позволяет отслеживать банковские операции: снятие средств, пополнение баланса и просмотр текущего баланса.
Программа поддерживает CRUD операции, сохраняет данные в файл и обеспечивает безопасную обработку пользовательского ввода.


## 🎯 Objectives

* Реализовать систему учета транзакций ATM
* Применить принципы ООП (инкапсуляция, наследование, полиморфизм)
* Обеспечить сохранение данных между сессиями
* Создать удобный CLI интерфейс



## ✅ Project Requirements

1. CRUD операции для транзакций
2. Консольный интерфейс (CLI)
3. Валидация ввода (сумма, пустые значения)
4. Сохранение данных в файл
5. Модульная структура кода
6. README документация
7. Обработка ошибок
8. Инкапсуляция (private поля + getters/setters)
9. Наследование (например Transaction → Withdrawal/Deposit)
10. Полиморфизм (переопределение методов)



## ⚙️ Features

* ➕ Добавление транзакции (deposit/withdraw)
* 📄 Просмотр всех транзакций
* ✏️ Обновление транзакции
* ❌ Удаление транзакции
* 💾 Сохранение в файл (JSON/CSV)
* 📂 Загрузка данных из файла



## 🏗️ Project Structure

* `Main.java` — точка входа
* `Transaction.java` — базовый класс
* `Deposit.java`, `Withdrawal.java` — наследники
* `TransactionService.java` — логика CRUD
* `FileManager.java` — работа с файлами



## 🧠 OOP Principles

### Encapsulation

Все поля приватные, доступ через getters/setters.

### Inheritance

Transaction → Deposit, Withdrawal

### Polymorphism

Метод `processTransaction()` переопределяется в дочерних классах.



## 📂 Data Persistence

Данные сохраняются в файл:

* JSON или CSV
* Загружаются при старте программы



## 🔄 Import / Export

* Export: сохранение транзакций в файл
* Import: загрузка транзакций из файла



## ⚠️ Error Handling

* Проверка некорректного ввода
* Обработка ошибок чтения/записи файла
* Защита от отрицательных значений



## 🧪 Test Cases

### Пример 1:

Input:
Deposit 1000

Output:
Balance: 1000



### Пример 2:

Input:
Withdraw 500

Output:
Balance: 500



### Пример 3:

Input:
Withdraw 1000

Output:
Error: Insufficient funds



## 📸 Screenshots

(Добавь сюда скриншоты с датой и временем):

* CLI меню
* CRUD операции
* Сохранение файла


## 📊 Technologies Used

* Java
* File I/O (BufferedReader, FileWriter)
* OOP Principle

## 🎥 Presentation

https://docs.google.com/presentation/d/1PX9kODieMVPaQH3rIn0rauyIr2otxngl/edit?usp=drive_link&ouid=100021646915706029277&rtpof=true&sd=true

## 🚀 How to Run

1. Склонировать репозиторий
2. Открыть в IntelliJ IDEA
3. Запустить `Main.java`

## ❗ Challenges

* Работа с файлами
* Реализация корректной валидации
* Организация структуры проекта

---
