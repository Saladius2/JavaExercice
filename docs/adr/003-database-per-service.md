# ADR 003: Database per service

## Contexte
Découplage fort souhaité entre services.

## Décision
Une base de données par service.

## Conséquences
+ Autonomie des services
- Données dupliquées / synchronisation via événements
