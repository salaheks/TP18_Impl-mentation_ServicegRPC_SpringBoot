# Guide d'utilisation de Kreya pour tester le Service gRPC

## Installation de Kreya

1. Téléchargez Kreya depuis [kreya.app/downloads](https://kreya.app/downloads)
2. Installez l'application sur votre système
3. Lancez Kreya

## Ouverture du Projet

1. Dans Kreya, cliquez sur **"Open Project"**
2. Naviguez vers le dossier :
   ```
   /Users/abderrahim_boussyf/Spring-TPs/Implementation-un-Service-gRPC-avec-SpringBoot/Service-gRPC
   ```
3. Sélectionnez le dossier et cliquez sur **"Open"**

## Configuration

Le projet est déjà configuré avec :
- **Serveur gRPC** : `localhost:9090`
- **Fichier Proto** : `../src/main/proto/CompteService.proto`
- **Mode** : gRPC (non sécurisé)

## Services Disponibles

Le projet contient 4 opérations gRPC configurées dans `compte/CompteService/` :

### 1. AllComptes
**Description** : Récupère tous les comptes de la base de données

**Navigation** : `compte > CompteService > AllComptes`

**Requête** :
```json
{}
```

**Réponse attendue** :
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

### 2. CompteById
**Description** : Récupère un compte spécifique par son ID

**Navigation** : `compte > CompteService > CompteById`

**Requête** :
```json
{
  "id": "5be35240-0549-4f23-b456-c104a755d14c"
}
```

**Note** : Utilisez un ID réel obtenu via AllComptes

**Réponse attendue** :
```json
{
  "compte": {
    "id": "5be35240-0549-4f23-b456-c104a755d14c",
    "solde": 20000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

### 3. TotalSolde
**Description** : Calcule les statistiques sur tous les comptes

**Navigation** : `compte > CompteService > TotalSolde`

**Requête** :
```json
{}
```

**Réponse attendue** :
```json
{
  "stats": {
    "count": 5,
    "sum": 46000,
    "average": 9200
  }
}
```

### 4. SaveCompte
**Description** : Crée un nouveau compte bancaire

**Navigation** : `compte > CompteService > SaveCompte`

**Requête** :
```json
{
  "compte": {
    "solde": 15000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

**Types de compte disponibles** :
- `COURANT` (compte courant)
- `EPARGNE` (compte épargne)

**Réponse attendue** :
```json
{
  "compte": {
    "id": "generated-uuid",
    "solde": 15000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

## Comment tester avec Kreya

### Étape 1 : Démarrer le serveur gRPC
Assurez-vous que votre serveur Spring Boot est en cours d'exécution :
```bash
cd /Users/abderrahim_boussyf/Spring-TPs/Implementation-un-Service-gRPC-avec-SpringBoot
mvn spring-boot:run
```

Vérifiez dans les logs que le serveur gRPC démarre :
```
gRPC Server started, listening on address: *, port: 9090
```

### Étape 2 : Envoyer une requête
1. Dans Kreya, naviguez vers l'opération souhaitée (ex: `compte > CompteService > AllComptes`)
2. Vérifiez/modifiez le corps de la requête dans le panneau de droite
3. Cliquez sur le bouton **"Send"** (▶)
4. Visualisez la réponse dans le panneau du bas

### Étape 3 : Analyser la réponse
- **Status** : Doit être `OK` (code 0)
- **Body** : Contient les données JSON retournées
- **Metadata** : Informations sur la requête/réponse
- **Duration** : Temps de réponse

## Scénario de test complet

### 1. Lister tous les comptes initiaux
- Opération : `AllComptes`
- Requête : `{}`
- Résultat : 4 ou 5 comptes

### 2. Obtenir les statistiques initiales
- Opération : `TotalSolde`
- Requête : `{}`
- Résultat : Somme et moyenne des soldes

### 3. Créer un nouveau compte
- Opération : `SaveCompte`
- Requête :
  ```json
  {
    "compte": {
      "solde": 25000,
      "dateCreation": "2025-12-04",
      "type": "COURANT"
    }
  }
  ```
- Résultat : Nouveau compte avec ID généré

### 4. Vérifier la création
- Opération : `AllComptes`
- Résultat : Un compte de plus dans la liste

### 5. Rechercher le compte créé
- Copiez l'ID du compte créé
- Opération : `CompteById`
- Requête : `{ "id": "l-id-copié" }`
- Résultat : Détails du compte

### 6. Vérifier les nouvelles statistiques
- Opération : `TotalSolde`
- Résultat : Statistiques mises à jour

## Dépannage

### Erreur "Connection refused"
- Vérifiez que le serveur gRPC est démarré
- Vérifiez le port dans les logs : `port: 9090`
- Vérifiez la configuration dans `directory.krpref`

### Erreur "Service not found"
- Vérifiez que le fichier proto est correctement importé
- Le chemin dans `TestGrpc.krproj` doit être : `../src/main/proto/CompteService.proto`
- Recompilez le projet : `mvn clean compile`

### Erreur "Invalid request"
- Vérifiez la structure JSON de votre requête
- Respectez les types de données (float pour solde, string pour dateCreation)
- Type de compte : `COURANT` ou `EPARGNE` uniquement

## Avantages de Kreya

- ✅ Interface graphique intuitive
- ✅ Support natif de gRPC et HTTP
- ✅ Importation automatique des fichiers .proto
- ✅ Historique des requêtes
- ✅ Support des variables et environnements
- ✅ Exportation/importation de projets
- ✅ Visualisation claire des réponses JSON

## Ressources

- Documentation Kreya : [kreya.app/docs](https://kreya.app/docs)
- Protocol Buffers : [protobuf.dev](https://protobuf.dev)
- gRPC Documentation : [grpc.io/docs](https://grpc.io/docs)