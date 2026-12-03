# Rellotge digital amb alarma

Component JavaBean de Swing i formulari de prova per a la pràctica de Desenvolupament d'Interfícies. Cal Java 17 o posterior.

## Provar el rellotge

1. Obre la carpeta del projecte amb **File → Open Project** a NetBeans.
2. Fes **Build Project** una vegada per compilar el JavaBean del rellotge.
3. Obre `FormulariProva.java` i selecciona **Design** per editar el formulari Swing al GUI Builder. NetBeans llegeix `FormulariProva.form`, que es troba al costat del fitxer Java.
4. Fes clic amb el botó dret sobre `FormulariProva.java` i tria **Run File** per provar el rellotge.

També pots compilar i executar el projecte des d'un terminal amb Maven:

```sh
mvn package
java -jar target/ferrer_tous_pau_DI03_Tasca-1.0.0.jar
```

1. Marca o desmarca **Format de 24 hores** i comprova que l'hora canvia de format immediatament i que els segons continuen avançant.
2. Deixa seleccionat el minut següent, escriu el text que vols veure i prem **Programa l’alarma**. L'hora de l'alarma sempre s'introdueix en format de 24 hores.
3. En arribar al minut programat, el formulari mostra un diàleg amb el text. L'alarma s'activa una vegada durant aquell minut i es repeteix cada dia mentre estigui activada i el rellotge estigui en funcionament.

## Afegir el component a un altre formulari

1. Genera el JAR amb **Clean and Build** a NetBeans o amb `mvn package`.
2. Afegeix el JAR a les dependències del projecte de destinació.
3. A NetBeans, obre **Tools → Palette → Swing/AWT Components**, tria **Add from JAR**, selecciona el JAR i importa `cat.pauferrer.rellotge.RellotgeDigital`.
4. Arrossega **RellotgeDigital** al formulari i edita les propietats `format24Hores`, `alarmaActiva`, `horaAlarma`, `minutAlarma` i `missatgeAlarma`.

Per capturar l'esdeveniment des de Java, registra un `AlarmaListener`:

```java
rellotge.addAlarmaListener(event ->
        JOptionPane.showMessageDialog(this, event.getMissatge()));
```
