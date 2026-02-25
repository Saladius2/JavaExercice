# Context Map

## Contexte
OrderHub est un e-commerce legacy (monolithe) en cours de migration.

## Bounded Contexts (cible)
- Order
- Catalog
- User
- Notification

## Relations (haut niveau)
- Order -> Catalog : lecture produits
- Order -> User : lecture client
- Order -> Notification : publication d’événements
