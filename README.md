# Mini Quiz – Albert Stankowski

Prosta aplikacja edukacyjna na Androida, pozwalająca rozwiązać krótki quiz złożony z 5 losowych pytań.
Użytkownik wybiera jedną z trzech odpowiedzi (A, B lub C), a aplikacja zlicza poprawne odpowiedzi i wyświetla wynik końcowy.

---

## **Opis projektu**

Aplikacja umożliwia:

* rozpoczęcie quizu przyciskiem **„ROZPOCZNIJ QUIZ”**,
* odpowiadanie na 5 losowo wybranych pytań,
* bieżące zliczanie punktów,
* wyświetlenie komunikatu:
  **„Koniec quizu! Twój wynik: X / 5”**,
* zresetowanie quizu przyciskiem **„RESETUJ QUIZ”**.

Interfejs zbudowano w XML, a logikę w języku Java w Android Studio.
Pytania są przechowywane w tablicy obiektów w `MainActivity`.

---

## **Instrukcja uruchomienia**

1. Pobierz lub sklonuj repozytorium:

   ```
   git clone https://github.com/Stasieniek120/mini-quiz-Stankowski.git
   ```
2. Otwórz projekt w **Android Studio**.
3. Poczekaj aż projekt się zbuduje (Gradle sync).
4. Uruchom aplikację:

   * na emulatorze Androida
   * lub na podłączonym telefonie.
5. Aplikacja uruchomi się i będzie gotowa do działania.

---

## **Zrzuty ekranu**

### 1. **Stan początkowy**

![start](screens/start.png)

---

### 2. **Pytanie podczas quizu**

![question](screens/question.png)

---

### 3. **Wynik końcowy**

![result](screens/result.png)

---

## **Autor**

Albert Stankowski