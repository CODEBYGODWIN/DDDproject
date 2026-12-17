# Question 7 : ce qu'il reste à faire pour le 18/12

## Fait

| DoD de fin de J3 | Où |
|---|---|
| Un package par contexte, avec son domaine ; `shared` avec `DomainEvent` et `AggregateRoot` | `billetterie/`, `shared/` |
| Trois règles, le tableau de la question 4, chaque règle dans l'objet qui la protège | [regles.md](regles.md) : R1 dans `Jauge` et `Vente`, R2 et R3 dans `Billet` |
| Les racines héritent de `AggregateRoot`, avec leur identifiant typé et les verbes du glossaire | `Vente` (`ouvrir`, `vendreUnBillet`, `fermer`), `Billet` (`revendre`) |
| Au moins quatre événements de la frise | `VenteOuverte`, `BilletAchete`, `BilletRevendu`, `JaugeAtteinte`, `VenteFermee` |
| Un repository : l'interface dans le domaine, sa version en mémoire dans l'infrastructure | `BilletRepository`, `VenteRepository`, et leurs versions `InMemory...` |
| Deux cas d'usage, chacun pour une commande de la frise | `OuvrirVente`, `AcheterBillet`, `RevendreBillet` |
| Un `Main` qui déroule la frise, affiche les événements et montre une règle qui refuse | `Main` : ouvrir, acheter, revendre, puis trois reventes refusées |

## Reste à faire

| Tâche | Qui s'en charge |
|---|---|
| Trancher les points chauds avec le métier : les 48 heures, le Pass et la jauge | à attribuer |
| Décider du sort de `paiement`, `staff` et `Festivalier`, qui ne servent pas les trois règles : les compléter ou les retirer | à attribuer |
| Ajouter le cas d'usage `FermerVente`, pour fermer la vente à la main | à attribuer |
| S'il reste du temps : le reste de la frise, « Billet scanné » et le passage vers le contexte Accès | à attribuer |
