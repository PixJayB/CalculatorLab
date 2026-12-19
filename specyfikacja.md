# Specyfikacja kalkulatora programisty

- [Liczby i systemy liczbowe](#liczby-i-systemy-liczbowe)

- [Operacje arytmetyczne](#operacje-arytmetyczne)

- [Operacje bitowe](#operacje-bitowe)

- [Edycja wprowadzanych danych](#edycja-wprowadzanych-danych)

- [Pamięć](#pamięć)

- [Obsługa błędów](#obsługa-błędów)

## Liczby i systemy liczbowe
### Reprezentacja liczb:
- Liczby ze znakiem.
- Reprezentacja w kodzie uzupełnień do dwóch (U2).

### Zakresy liczbowe i rozmiar słowa
- QWORD: $[\:-9\:223\:372\:036\:854\:775\:808;\:9\:223\:372\:036\:854\:775\:807\:]$; 64 b
- DWORD: $[\:-2\:147\:483\:648;\:2\:147\:483\:647\:]$; 32 b
- WORD: $[\:-32\:768;\:32\:767\:]$; 16 b
- BYTE: $[\:-128;\:127\:]$; 8 b

### Rzutowanie:
- Z mniejszego typu na większy: zachowanie wartości i znaku (propagacja w lewo jedynek w przypadku liczb ujemnych oraz zer w przypadku liczb nieujemnych).
- Z większego typu na mniejszy: zachowuje tyle najmłodszych bitów, na ile pozwala rozmiar typu.

### Dopuszczalne znaki na wejściu:
- DEC: cyfry `[0..9]`
- HEX: cyfry `[0..9]`, litery `[A..F]`
- OCT: cyfry `[0..7]`
- BIN: cyfry `[0, 1]`
- Wprowadzanie znaków niedozwolonych w aktywnym systemie jest zablokowane.
- Zachowania na krańcach zakresów:
    - Wynik o rozmiarze większym niż rozmiar typu ogranicza się do tylu najmłodszych bitów, na ile pozwala rozmiar typu.
    - Wynik operacji uwzględniający przepełnienie określony wzorem:

        $$r=(a\:@\:b)\:mod⁡\:2^n$$

        gdzie:
        - $r$ – wynik operacji;
        - $a$, $b$ – operandy;
        - $@$ – operacja arytmetyczna;
        - $n$ – szerokość słowa w bitach;


### Wyświetlanie liczb

- Dowolna liczba reprezentowana w systemie numerycznym (BIN, OCT, DEC, HEX) jest wyświetlana w interfejsie z przerwami w zapisie (znak spacji) co odpowiednio (4, 3, 3, 4) bity dla każdego systemu.
- Liczby ujemne są reprezentowane w systemie dziesiętnym ze znakiem `-`, a w pozostałych systemach z uzupełnieniem do 2

- liczby dodatnie w systemie binarnym wyświetlane są tak aby wypisane było tylko tyle najstarszych zer aby dopełnić wyświetlany napis do liczby podzielnej przez 4 (np. liczba 257 wyświetlana jest jako `0001 0000 0001`)

### Konwersja między systemami:
- Każda wprowadzona liczba jest prezentowana równocześnie w czterech systemach liczbowych.
- Zmiana aktywnego systemu pozwala wprowadzać dalsze dane w wybranej podstawie.

## Operacje arytmetyczne
### Operatory arytmetyczne

-  Binarne:
    - `+` – dodawanie.
    - `-` – odejmowanie.
    - `×` – mnożenie.
    - `÷` – dzielenie.
    - `%` – modulo (reszta z dzielenia).

-  Unarne:
    - `±` – zmiana znaku.

### Zasady operacji arytmetycznych:
- Operacje wykonywane są na liczbach całkowitych.
- Dzielenie odrzuca część ułamkową wyniku.
- Operacje nie zmieniają rozmiaru słowa.
- W przypadku przepełnienia zwracany wynik zachowuje tyle najmłodszych bitów rzeczywistego wyniku operacji, na ile pozwala rozmiar słowa.

### Nawiasy i kolejność operacji
- Operacje wykonywane są zgodnie z kolejnością wykonywania działań.
- Możliwe jest stosowanie nawiasów okrągłych w celu nadania operacji priorytetu.
- Możliwość dodania nawiasu zamykającego bez uprzedniego wprowadzenia nawiasu otwierającego jest blokowana.
- Gdy wprowadzono nawias otwierający bez odpowiadającego mu nawiasu domykającego, przy wykonaniu działania nawias domykający jest stawiany automatycznie na końcu ewaluowanego wyrażenia.

## Operacje bitowe
### Operacje logiczne
Wykonywane na wszystkich bitach słowa.
- Binarne:
    - `AND` – koniunkcja bitowa.
    - `OR` – alternatywa bitowa.
    - `XOR` – alternatywa bitowa wykluczająca.
    - `NAND` – negacja koniunkcji bitowej.
    - `NOR` – negacja alternatywy bitowej.

- Unarne:
    - `NOT` – negacja bitów słowa.

### Przesunięcia bitowe `<<` `>>`
- Arytmetyczne:
    - Operator binarny
    - W lewo: przesuwa w lewo, najmłodsze bity uzupełnia zerami.
    - W prawo: przesuwa w prawo, najstarsze bity uzupełnia bitem znaku.
- Logiczne:
    - Operator binarny
    - Przesuwa w odpowiednią stronę, zwolnione bity uzupełnia zerami.
- Przesunięcie cykliczne:
    - Operator unarny
    - Przesuwa w odpowiednią stronę, zwolnione bity uzupełnia kolejno bitami przeniesionymi z drugiej strony
- Przesunięcie cykliczne z przeniesieniem:
    - Operator unarny
    - Przesuwa w odpowiednią stronę; pierwszy zwolniony bit jest uzupełniany wartością flagi przeniesienia (carry), następne są uzupełniane kolejno bitami przeniesionymi z drugiej strony; ostatni z przeniesionych bitów jest przechowywany w pamięci

## Edycja wprowadzanych danych

### Funkcje edycji danych wejściowych:
- CE – usunięcie aktualnie wprowadzanej liczby.
- C – wyczyszczenie całego bieżącego działania.
- Backspace (⌫) – usunięcie ostatniego wprowadzonego znaku.
### Zasady:
- Cyfry oraz operatory arytmetyczne można wprowadzać z klawiatury ekranowej oraz fizycznej.
- Funkcja CE wywołana po wprowadzeniu liczby przywraca wartość 0.
- Klawiatura ekranowa blokuje wprowadzanie niedozwolonych znaków.
- Wprowadzenie niedozwolonych znaków z klawiatury fizycznej nie powinno modyfikować wartości ani działań.

## Pamięć
### Operacje na pamięci:
- MS – zapisanie aktualnej wartości w pamięci.
- M+ – dodanie aktualnej wartości do zawartości pamięci.
- M- – odjęcie aktualnej wartości od zawartości pamięci.
- MC – wyczyszczenie pamięci.

Operacje zachowują bieżący rozmiar słowa.

## Obsługa błędów
Opis błędu | Reakcja na błąd
-|-
**Dzielenie przez 0** | Wyświetlenie komunikatu o braku możliwości dzielenia przez 0.
**Modulo 0** | Wyświetlenie komunikatu o niezdefiniowanym wyniku.
**Niedozwolone znaki** | Zablokowanie wprowadzania niedozwolonych znaków – niedozwolone znaki są zablokowane na klawiaturze ekranowej, a wprowadzone z klawiatury fizycznej nie powodują żadnych zmian.

### Kontynuacja działań po błędzie 
Komunikat o błędzie można wyczyścić wywołując funkcję C/CE lub wprowadzając liczbę.

Wprowadzenie operatora przy wyświetlonym komunikacie o błędzie nie powoduje zmian.
