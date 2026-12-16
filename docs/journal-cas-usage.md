# Journal — cas d'usage de la billetterie

## Périmètre

Cette étape implémente deux commandes dans l'ordre de la frise : ouvrir une vente, puis acheter un billet.
`AcheterBillet` est le cas d'usage qui traverse deux agrégats, `Vente` et `Billet`, conformément à la règle R1
décrite dans [regles.md](regles.md).

## Décisions

- `OuvrirVente` charge la vente par son identifiant, appelle `Vente.ouvrir()` puis sauvegarde la vente.
  L'événement `VenteOuverte` reste produit par le domaine.
- `AcheterBillet` charge la vente, appelle `Vente.vendreUnBillet()` avant de créer le billet, puis sauvegarde
  les deux agrégats. Si la vente refuse l'opération, aucun billet n'est créé. `BilletAchete` est produit par
  le constructeur de `Billet`.
- Les cas d'usage coordonnent les repositories ; ils ne portent pas les règles métier de capacité ou d'état,
  qui restent dans `Vente` et `Billet`.
- `Main` prépare des repositories en mémoire, enregistre une vente initiale, exécute les deux commandes dans
  l'ordre, puis affiche les événements récupérés avec `pullEvents()`.
- La démonstration achète un billet sur une vente ouverte. Elle ne force pas artificiellement la jauge à
  12 000 ; `JaugeAtteinte` et `VenteFermee` restent émises par le domaine quand cette limite est réellement
  atteinte.
