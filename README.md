# Service gRPC de Gestion de Comptes Bancaires avec Spring Boot

## Description
Ce projet implémente un service gRPC en utilisant Spring Boot pour gérer des comptes bancaires. Il permet la consultation, la création, et le calcul de statistiques sur les comptes.

## Architecture du Projet

```
src/
├── main/
│   ├── java/ma/projet/grpc/
│   │   ├── GrpcApplication.java          # Classe principale Spring Boot
│   │   ├── entities/
│   │   │   └── Compte.java               # Entité JPA
│   │   ├── repositories/
│   │   │   └── CompteRepository.java     # Repository JPA
│   │   ├── services/
│   │   │   └── CompteService.java        # Couche service métier
│   │   ├── controllers/
│   │   │   └── CompteServiceImpl.java    # Implémentation service gRPC
│   │   └── config/
│   │       └── DataInitializer.java      # Données de test
│   ├── proto/
│   │   └── CompteService.proto           # Définition Protobuf
│   └── resources/
│       └── application.properties        # Configuration
```

## Technologies Utilisées

- **Spring Boot 3.2.0** - Framework principal
- **gRPC 1.53.0** - Framework RPC
- **Protocol Buffers 3.22.0** - Sérialisation
- **Spring Data JPA** - Accès aux données
- **H2 Database** - Base de données en mémoire
- **Java 17** - Version Java

## Prérequis

Avant de lancer le projet, assurez-vous d'avoir installé :

- **Java Development Kit (JDK) 17** ou version supérieure
- **Maven 3.6** ou version supérieure
- **Git** (optionnel, pour cloner le projet)

## Configuration

### Ports
- **gRPC Server**: 9090
- **Web Server**: 8080
- **H2 Console**: http://localhost:8080/h2-console

### Base de données H2
- URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (vide)

## Compilation et Exécution

### 1. Compiler le projet
```bash
mvn clean compile
```
Cette commande génère automatiquement les stubs gRPC à partir du fichier `.proto`.

### 2. Lancer l'application
```bash
mvn spring-boot:run
```

L'application démarre et initialise 4 comptes de test automatiquement.

## Services gRPC Disponibles

### Package: `compte.CompteService`

#### 1. AllComptes
Récupère tous les comptes de la base de données.

**Requête**: `GetAllComptesRequest {}` (vide)

**Réponse**: Liste de comptes avec id, solde, dateCreation, type

#### 2. CompteById
Récupère un compte par son identifiant.

**Requête**: `GetCompteByIdRequest { id: "..." }`

**Réponse**: Compte correspondant ou erreur si introuvable

#### 3. TotalSolde
Calcule les statistiques sur tous les comptes (nombre, somme, moyenne).

**Requête**: `GetTotalSoldeRequest {}` (vide)

**Réponse**: Statistiques (count, sum, average)

#### 4. SaveCompte
Crée un nouveau compte.

**Requête**: `SaveCompteRequest { compte: { solde, dateCreation, type } }`

**Réponse**: Compte créé avec son ID généré

## Tests avec grpcurl

### Installation de grpcurl
```bash
brew install grpcurl
```

### Exemples de requêtes

#### Récupérer tous les comptes
```bash
grpcurl -plaintext -proto src/main/proto/CompteService.proto \
  -d '{}' \
  localhost:9090 compte.CompteService/AllComptes
```

**Réponse exemple**:
```json
{
  "comptes": [
    {
      "id": "7e918298-5e9d-44f9-ac47-efc968eccd93",
      "solde": 5000,
      "dateCreation": "2025-12-04",
      "type": "COURANT"
    },
    {
      "id": "5bbb6743-db50-4b9e-a608-a69849e63a7e",
      "solde": 10000,
      "dateCreation": "2025-12-04",
      "type": "EPARGNE"
    }
  ]
}
```

#### Obtenir les statistiques
```bash
grpcurl -plaintext -proto src/main/proto/CompteService.proto \
  -d '{}' \
  localhost:9090 compte.CompteService/TotalSolde
```

**Réponse exemple**:
```json
{
  "stats": {
    "count": 4,
    "sum": 26000,
    "average": 6500
  }
}
```

#### Créer un nouveau compte
```bash
grpcurl -plaintext -proto src/main/proto/CompteService.proto \
  -d '{
    "compte": {
      "solde": 15000,
      "dateCreation": "2025-12-04",
      "type": "EPARGNE"
    }
  }' \
  localhost:9090 compte.CompteService/SaveCompte
```

**Réponse exemple**:
```json
{
  "compte": {
    "id": "5be35240-0549-4f23-b456-c104a755d14c",
    "solde": 15000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

#### Récupérer un compte par ID
```bash
grpcurl -plaintext -proto src/main/proto/CompteService.proto \
  -d '{"id": "5be35240-0549-4f23-b456-c104a755d14c"}' \
  localhost:9090 compte.CompteService/CompteById
```

## Tests avec BloomRPC

### Configuration
1. Télécharger BloomRPC: https://github.com/bloomrpc/bloomrpc/releases
2. Importer le fichier: `src/main/proto/CompteService.proto`
3. Adresse du serveur: `127.0.0.1:9090` (sans préfixe http://)

### Exemples de requêtes

#### AllComptes
```json
{}
```

#### CompteById
```json
{
  "id": "<ID-DU-COMPTE>"
}
```

#### TotalSolde
```json
{}
```

#### SaveCompte
```json
{
  "compte": {
    "solde": 15000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

## Captures d'écran - Tests avec Kreya

Le projet inclut des exemples de tests avec **Kreya**, un client gRPC moderne avec interface graphique.

### AllComptes - Récupérer tous les comptes

Affiche la liste complète des comptes bancaires avec leurs détails :

![AllComptes](Screen/all-compte.png)

**Résultat** : Liste de tous les comptes avec ID, solde, date de création et type.

---

### SaveCompte - Créer un nouveau compte

Permet de créer un nouveau compte en spécifiant le solde, la date et le type :

![SaveCompte](Screen/save-compte.png)

**Requête** :
- Solde : 15000
- Date : 2025-12-04
- Type : EPARGNE

**Résultat** : Nouveau compte créé avec un ID généré automatiquement.

---

### CompteById - Rechercher un compte par ID

Récupère les détails d'un compte spécifique en utilisant son identifiant unique :

![CompteById](Screen/compte-ID.png)

**Résultat** : Détails complets du compte recherché.

---

### Configuration Kreya

Pour utiliser le projet Kreya configuré :

1. **Installer Kreya** : [kreya.app/downloads](https://kreya.app/downloads)
2. **Ouvrir le projet** : Dossier `Service-gRPC/`
3. **Endpoint** : `http://127.0.0.1:9090`
4. **Proto** : `../src/main/proto/CompteService.proto`

📚 **Documentation complète** : Consultez [Service-gRPC/GUIDE_KREYA.md](Service-gRPC/GUIDE_KREYA.md)

## Structure Protobuf

### Types de Compte
- `COURANT = 0` - Compte courant
- `EPARGNE = 1` - Compte épargne

### Messages principaux

#### Compte
```protobuf
message Compte {
    string id = 1;
    float solde = 2;
    string dateCreation = 3;
    TypeCompte type = 4;
}
```

#### SoldeStats
```protobuf
message SoldeStats {
    int32 count = 1;     // Nombre total de comptes
    float sum = 2;       // Somme des soldes
    float average = 3;   // Moyenne des soldes
}
```

## Notes Importantes

### Problème de Réflexion gRPC
Le service de réflexion automatique peut avoir des problèmes de compatibilité. Pour résoudre cela:
- **Toujours spécifier le fichier proto** avec l'option `-proto` dans grpcurl
- Dans BloomRPC, **importer directement le fichier .proto**

### Base de données
- La base de données H2 est en mémoire et se réinitialise à chaque redémarrage
- 4 comptes de test sont créés automatiquement au démarrage

## Dépannage

### Port déjà utilisé
Si le port 8080 ou 9090 est déjà utilisé:
```bash
# Trouver le processus
lsof -i:9090

# Tuer le processus (remplacer PID)
kill -9 <PID>
```

### Recompiler après modifications
Après toute modification du fichier `.proto`:
```bash
mvn clean compile
```

## Auteur
Ce projet a été réalisé dans le cadre d'un travail pratique sur l'architecture Microservices et gRPC.