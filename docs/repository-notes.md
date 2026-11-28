# Atelier 3 — Repository Spring Data JPA

## Choix d'interface

| Interface | Étend | Justification |
|---|---|---|
| IContratRepository | JpaRepository<Contrat, Long> | CRUD complet, findAll renvoie une List, saveAndFlush disponible, cascade Paiement gérée via le contexte de persistance. |
| IPaiementRepository | JpaRepository<Paiement, Long> | Lecture seule en pratique (pas de create/update exposés) ; JpaRepository choisi pour homogénéité et accès flush si nécessaire. |
| IClientRepository | JpaRepository<Client, Long> | CRUD complet. |
| IAgencerepository | JpaRepository<Agence, Long> | CRUD complet. |
| IEmployerepository | JpaRepository<Employe, Long> | CRUD complet. |
| IVehiculerepository | JpaRepository<Vehicule, Long> | CRUD complet, pagination possible pour un grand parc. |
| IEquipementRepository | JpaRepository<Equipement, Long> | CRUD complet. |
| IReservationrepository | JpaRepository<Reservation, Long> | CRUD complet + dérivation findByClientIdClient pour les DTO (Atelier DTO). |
| IMaintenancerepository | JpaRepository<Maintenance, Long> | CRUD complet. |

## Anomalies SonarQube for IDE

| Anomalie | Règle / explication | Correction apportée |
|---|---|---|
| `@Data` sur une entité JPA | `@Data` génère `equals/hashCode` basé sur tous les champs, ce qui cause des boucles infinies sur les associations bidirectionnelles et des problèmes avec les proxies Hibernate. | Remplacé par `@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @EqualsAndHashCode` avec `@EqualsAndHashCode.Exclude` sur les champs d'association. |
| Champ d'injection `@Autowired` (injection par attribut) | Spring préfère l'injection par constructeur : elle rend les dépendances explicites, facilite les tests et permet de déclarer les champs `final`. | Remplacement par `@RequiredArgsConstructor` (Lombok) et champ `private final`. |
| Import inutilisé | Les imports non utilisés alourdissent le code et peuvent indiquer du code mort. | Suppression des imports inutilisés signalés par l'IDE. |
