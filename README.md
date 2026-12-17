# Les Nuits du Port : le modèle du domaine dans le code

Projet de Domain-Driven Design, Mastère 1, Ynov. Le code suit le modèle de l'auto-école, branche `j3` :
https://github.com/llazard/YnovDDD/tree/j3

## Les packages : un contexte, puis une couche, puis un aggregate

```text
src/fr/ynov/nuitsduport/
├── billetterie/
│   ├── application/           OuvrirVente, AcheterBillet, RevendreBillet
│   ├── domaine/
│   │   ├── billet/            Billet, BilletId, Prix, BilletAchete, BilletRevendu, BilletRepository
│   │   ├── vente/             Vente, VenteId, Jauge, VenteOuverte, JaugeAtteinte, VenteFermee, VenteRepository
│   │   ├── jour/              JourFestival
│   │   └── festivalier/       Festivalier
│   └── infrastructure/        InMemoryBilletRepository, InMemoryVenteRepository
├── paiement/domaine/bracelet/ Bracelet, BraceletId
├── staff/domaine/artiste/     Artiste, ArtisteId
├── shared/                    DomainEvent, AggregateRoot, FestivalierId, FullName
└── Main.java                  la démo, dans l'ordre de la frise
```

- Les règles et l'objet qui les protège : [docs/regles.md](docs/regles.md)
- Les choix des cas d'usage : [docs/journal-cas-usage.md](docs/journal-cas-usage.md)
- Ce qu'il reste à faire, question 7 : [docs/reste-a-faire.md](docs/reste-a-faire.md)

## Lancer

```bash
./mvnw test
java -cp target/classes fr.ynov.nuitsduport.Main
```

Sous Windows, en PowerShell :

```powershell
.\mvnw.cmd test
java -cp target/classes fr.ynov.nuitsduport.Main
```

Si les accents s'affichent mal dans la console :

```powershell
java "-Dstdout.encoding=UTF-8" -cp target/classes fr.ynov.nuitsduport.Main
```
