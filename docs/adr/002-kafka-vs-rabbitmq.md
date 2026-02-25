# ADR 002: Kafka vs RabbitMQ

## Contexte
Besoin de diffuser des événements métier (ex: commande créée) à plusieurs consommateurs.

## Décision
Kafka.

## Conséquences
+ Historisation et relecture
+ Scaling par partitions
- Opérations plus complexes qu’un broker simple
