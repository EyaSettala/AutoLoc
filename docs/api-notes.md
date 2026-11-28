# Atelier 5 — API REST, tests Postman et documentation Swagger

## A. Endpoints

| Contrôleur | Verbe | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|---|
| AgenceController | GET | /api/agences | findAll() | 200 | — |
| AgenceController | GET | /api/agences/{id} | findById(id) | 200 | 404 |
| AgenceController | POST | /api/agences | create(agence) | 201 | 400 |
| AgenceController | PUT | /api/agences/{id} | update(id, agence) | 200 | 404, 400 |
| AgenceController | DELETE | /api/agences/{id} | deleteById(id) | 204 | 404 |
| EmployeController | GET | /api/employes | findAll() | 200 | — |
| EmployeController | GET | /api/employes/{id} | findById(id) | 200 | 404 |
| EmployeController | POST | /api/employes | create(employe) | 201 | 400 |
| EmployeController | PUT | /api/employes/{id} | update(id, employe) | 200 | 404, 400 |
| EmployeController | DELETE | /api/employes/{id} | deleteById(id) | 204 | 404 |
| VehiculeController | GET | /api/vehicules | findAll() | 200 | — |
| VehiculeController | GET | /api/vehicules/{id} | findById(id) | 200 | 404 |
| VehiculeController | POST | /api/vehicules | create(vehicule) | 201 | 400 |
| VehiculeController | PUT | /api/vehicules/{id} | update(id, vehicule) | 200 | 404, 400 |
| VehiculeController | DELETE | /api/vehicules/{id} | deleteById(id) | 204 | 404 |
| EquipementController | GET | /api/equipements | findAll() | 200 | — |
| EquipementController | GET | /api/equipements/{id} | findById(id) | 200 | 404 |
| EquipementController | POST | /api/equipements | create(equipement) | 201 | 400 |
| EquipementController | PUT | /api/equipements/{id} | update(id, equipement) | 200 | 404, 400 |
| EquipementController | DELETE | /api/equipements/{id} | deleteById(id) | 204 | 404 |
| ClientController | GET | /api/clients | findAll() | 200 | — |
| ClientController | GET | /api/clients/{id} | findById(id) → DTO | 200 | 404 |
| ClientController | POST | /api/clients | create(dto) → DTO | 201 | 400 |
| ClientController | PUT | /api/clients/{id} | update(id, client) | 200 | 404, 400 |
| ClientController | DELETE | /api/clients/{id} | deleteById(id) | 204 | 404 |
| ReservationController | GET | /api/reservations | findAllDto() | 200 | — |
| ReservationController | GET | /api/reservations/client/{id} | findByClientId(id) | 200 | — |
| ReservationController | GET | /api/reservations/{id} | findById(id) | 200 | 404 |
| ReservationController | POST | /api/reservations | create(reservation) | 201 | 400 |
| ReservationController | PUT | /api/reservations/{id} | update(id, reservation) | 200 | 404, 400 |
| ReservationController | DELETE | /api/reservations/{id} | deleteById(id) | 204 | 404 |
| ContratController | GET | /api/contrats | findAll() | 200 | — |
| ContratController | GET | /api/contrats/{id} | findById(id) | 200 | 404 |
| ContratController | POST | /api/contrats | create(contrat) | 201 | 400 |
| ContratController | PUT | /api/contrats/{id} | update(id, contrat) | 200 | 404, 400 |
| ContratController | DELETE | /api/contrats/{id} | deleteById(id) | 204 | 404 |
| PaiementController | GET | /api/paiements | findAll() | 200 | — |
| PaiementController | GET | /api/paiements/{id} | findById(id) | 200 | 404 |
| MaintenanceController | GET | /api/maintenances | findAll() | 200 | — |
| MaintenanceController | GET | /api/maintenances/{id} | findById(id) | 200 | 404 |
| MaintenanceController | POST | /api/maintenances | create(maintenance) | 201 | 400 |
| MaintenanceController | PUT | /api/maintenances/{id} | update(id, maintenance) | 200 | 404, 400 |
| MaintenanceController | DELETE | /api/maintenances/{id} | deleteById(id) | 204 | 404 |

## B. Annotations Jackson

| Association | Annotation retenue | Justification |
|---|---|---|
| Contrat.paiements (côté liste) | `@JsonManagedReference("contrat-paiements")` | Composition : le paiement est créé dans le JSON du contrat. La référence gérée sérialise la liste. |
| Paiement.contrat (côté parent) | `@JsonBackReference("contrat-paiements")` | Côté inverse de la composition : ignoré à la sérialisation pour casser la boucle. |
| Agence.vehicules / Agence.employes | `@JsonIgnore` | Inverse d'une association où le propriétaire (Vehicule/Employe) désigne l'agence par `{"agence":{"id":1}}`. Sérialiser la liste côté agence créerait une boucle et exposerait des données inutiles. |
| Client.reservations | `@JsonIgnore` | Même logique : la réservation désigne le client, pas l'inverse. |
| Vehicule.maintenances / Vehicule.equipements | `@JsonIgnore` | Inverse ; maintenances et équipements sont gérés séparément. |
| Equipement.vehicules | `@JsonIgnore` | Côté inverse du ManyToMany. |
| Reservation.contrat | `@JsonIgnore` | Évite la boucle Reservation→Contrat→Reservation. |

**Différence `@JsonBackReference` vs `@JsonIgnore`** :  
`@JsonBackReference` fait partie d'une paire avec `@JsonManagedReference` : il ignore la propriété à la sérialisation mais la **reconstruit** à la désérialisation en la reliant à la référence gérée. `@JsonIgnore` ignore la propriété dans les deux sens (lecture et écriture), ce qui convient aux associations où l'enfant désigne son parent par identifiant.

## C. Postman et Swagger

**Postman** sert à tester : on crée des requêtes rejouables, on vérifie les codes HTTP et les corps JSON,
on ajoute des assertions (`pm.test`) dans l'onglet Scripts. Exemple concret : POST `/api/contrats` avec
paiements imbriqués → 201 et les deux paiements apparaissent dans GET `/api/paiements` sans les avoir
créés séparément (cascade PERSIST).

**Swagger UI** (`/api/swagger-ui.html`) sert à documenter et explorer : le contrat de l'API est
synchronisé avec le code via SpringDoc qui analyse les contrôleurs au démarrage. Exemple concret :
sans écrire une seule ligne de documentation, Swagger UI liste tous les endpoints avec leurs schémas de
requête/réponse déduits des entités.

Ils sont complémentaires : Postman couvre les scénarios fonctionnels avec assertions ; Swagger UI donne
une vue contractuelle consultable par d'autres développeurs.

## D. Anomalies SonarQube

| Anomalie | Règle | Correction |
|---|---|---|
| Injection par attribut (`@Autowired` sur un champ non final) | "Injection should not be performed on mutable fields" — rend le composant difficile à tester et masque les dépendances. | `@RequiredArgsConstructor` + champs `private final`. |
| `@Data` sur une entité JPA | `hashCode/equals` générés sur tous les champs provoquent des boucles infinies sur les associations et des problèmes avec les proxies Hibernate. | Annotations Lombok ciblées (`@Getter @Setter`) + `@EqualsAndHashCode.Exclude` sur les associations. |

## E. Questions de compréhension

1. **Quel composant reçoit toutes les requêtes ?**  
   Le `DispatcherServlet` (point d'entrée unique de Spring MVC). Il délègue à `HandlerMapping` qui identifie le contrôleur et la méthode à appeler selon le verbe HTTP et l'URL.

2. **Pourquoi `ContratController` dépend-il de `IContratService` ?**  
   Dépendre d'une interface découple le contrôleur de l'implémentation concrète : on peut substituer l'implémentation (tests, évolutions) sans modifier le contrôleur. Dépendre directement du repository court-circuiterait la couche métier ; dépendre de `ContratServiceImpl` créerait un couplage fort à une classe concrète.

3. **Pourquoi POST → 201 et DELETE → 204 ?**  
   201 Created signale qu'une ressource a été créée ; 204 No Content signale une opération réussie sans corps retourné. Une ressource absente donne 404 (Not Found) et non 500 (Internal Server Error) car l'absence est un cas fonctionnel attendu, géré par `ResourceNotFoundException` traduit par le `GlobalExceptionHandler`.

4. **Pourquoi `PaiementController` n'expose-t-il que des GET ?**  
   Les paiements sont une composition du contrat (cascade ALL) : ils se créent, modifient et suppriment via le contrat. Exposer un POST `/api/paiements` contournerait cette règle métier. Un POST sur `/api/paiements` reçoit **405 Method Not Allowed**.

5. **Risques de l'exposition directe des entités JPA :**  
   Couplage API/base de données, exposition de champs internes (ex. `numPermis`), boucles de sérialisation JSON sur les associations bidirectionnelles, impossibilité de faire évoluer le modèle sans casser le contrat API. `Contrat.paiements` utilise `@JsonManagedReference` car c'est une composition (les paiements sont créés dans le JSON du contrat) ; `Agence.vehicules` utilise `@JsonIgnore` car les véhicules désignent l'agence par identifiant et la liste inverse ne doit pas être sérialisée.
