package org.openjfx.calculator;

/** Jeden wiersz tabeli: Rok | Województwo | Wskaźnik | Wartość */
public record Wskaznik(int rok, String wojewodztwo, String nazwa, String wartosc) {
}
