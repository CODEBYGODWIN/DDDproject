# Les règles, et l'objet qui les protège

Contexte : Billetterie. Tableau de la question 4.

| Règle | Les objets qu'elle touche | Où elle vit | La méthode du métier |
|---|---|---|---|
| Un prix n'est jamais négatif | une valeur | le value object `Prix` | son constructeur, qui refuse |
| R1 : au-delà de 12 000 festivaliers par jour, la vente s'arrête | la vente d'un jour et sa jauge | le value object `Jauge` (jamais au-delà de 12 000) et la racine `Vente` | `Vente.vendreUnBillet` : au 12 000e billet, `JaugeAtteinte` puis `VenteFermee` ; ensuite la vente refuse |
| R2 : la revente d'un billet se fait jusqu'à 48 heures avant, au prix d'achat au maximum | le billet, son jour, son prix d'achat | la racine `Billet` | `Billet.revendre` refuse un prix au-dessus du prix d'achat, ou une revente à moins de 48 heures |
| R3 : un billet revendu est annulé, et l'acheteur en reçoit un nouveau | l'ancien billet, le nouveau billet | la racine `Billet` | `Billet.revendre` annule le billet et rend le nouveau, au nom du nouvel acheteur |

## Les règles qui traversent deux aggregates

Acheter un billet touche la `Vente` (la jauge, R1) et crée un `Billet`. Aucun des deux ne connaît l'autre :
chacun garde sa part. C'est le cas d'usage `AcheterBillet`, question 6, qui les enchaîne : la vente compte le
billet, et refuse si la jauge est atteinte ; alors seulement le billet est créé.

## Les événements de la frise

| Événement | Enregistré par |
|---|---|
| `VenteOuverte` | `Vente.ouvrir` |
| `BilletAchete` | `Billet`, à sa création |
| `BilletRevendu` | `Billet.revendre` |
| `JaugeAtteinte` | `Vente.vendreUnBillet`, au 12 000e billet |
| `VenteFermee` | `Vente.fermer`, ou la jauge atteinte |

## Points chauds

- Les 48 heures de R2 se comptent-elles avant le début du festival, ou avant le jour du billet ? En attendant
  la réponse du métier, avant le jour du billet.
- Le Pass, billet de trois jours, compte-t-il dans la jauge de chacun des trois jours ?

## Journal d'implémentation

Les décisions concernant les cas d'usage et leur démonstration sont consignées dans
[`journal-cas-usage.md`](journal-cas-usage.md).
