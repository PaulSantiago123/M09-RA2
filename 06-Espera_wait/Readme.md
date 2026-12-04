# Preguntes teòriques

### 1. Per què s'atura l'execució al cap d'un temps?
Perquè les 5 places s'omplen i, per atzar, tots els 10 fils intenten reservar i es queden bloquejats al wait(). Sense cap fil lliure que pugui cancel·lar ni fer notifyAll(), es produeix un bloqueig.

---

### 2. Què passaria amb probabilitats 70%-30% i 30%-70%?

* **70% reservar - 30% cancel·lar:** Les places s'omplen molt ràpid i els 10 fils acaben bloquejats al wait() en molt poc temps (**s'atura molt abans**).
```java
if (random.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

* **30% reservar - 70% cancel·lar:** Es fan moltes més cancel·lacions que reserves, així que gairebé mai s'arriba a 0 places i **triga moltíssim a aturar-se** (o no s'atura).
```java
if (random.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

---

### 3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Per saber qui concretament té una reserva. Amb només un enter, qualsevol assistent podria cancel·lar una plaça sense haver-la reservat abans. La llista permet comprovar-ho amb contains().