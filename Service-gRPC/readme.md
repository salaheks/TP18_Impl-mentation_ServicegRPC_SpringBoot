# Kreya Project - TestGrpc

Ce dossier contient le projet **TestGrpc** créé avec [Kreya](https://kreya.app) pour tester le service gRPC de gestion de comptes bancaires.

## 🚀 Démarrage Rapide

### 1. Installer Kreya
Téléchargez depuis [kreya.app/downloads](https://kreya.app/downloads)

### 2. Démarrer le serveur gRPC
```bash
cd ..
mvn spring-boot:run
```

Attendez le message : `gRPC Server started, listening on address: *, port: 9090`

### 3. Ouvrir le projet dans Kreya
1. Lancez Kreya
2. Cliquez sur **"Open Project"**
3. Sélectionnez ce dossier (`Service-gRPC`)

### 4. Tester les services
Le projet contient 4 opérations pré-configurées :

#### 📊 AllComptes
Récupère tous les comptes
- **Chemin** : `compte > CompteService > AllComptes`
- **Requête** : `{}`

#### 🔍 CompteById
Récupère un compte par ID
- **Chemin** : `compte > CompteService > CompteById`
- **Requête** : `{ "id": "l-id-du-compte" }`

#### 📈 TotalSolde
Calcule les statistiques
- **Chemin** : `compte > CompteService > TotalSolde`
- **Requête** : `{}`

#### ➕ SaveCompte
Crée un nouveau compte
- **Chemin** : `compte > CompteService > SaveCompte`
- **Requête** :
```json
{
  "compte": {
    "solde": 15000,
    "dateCreation": "2025-12-04",
    "type": "EPARGNE"
  }
}
```

## 📚 Documentation Complète

Pour un guide détaillé, consultez [GUIDE_KREYA.md](./GUIDE_KREYA.md)

## ⚙️ Configuration

- **Serveur** : `localhost:9090`
- **Proto** : `../src/main/proto/CompteService.proto`
- **Mode** : gRPC (plaintext)

## 🎯 Scénario de Test Recommandé

1. **AllComptes** → Voir les comptes existants
2. **TotalSolde** → Obtenir les statistiques initiales
3. **SaveCompte** → Créer un nouveau compte
4. **CompteById** → Vérifier le compte créé
5. **TotalSolde** → Voir les statistiques mises à jour

## 💡 Astuce

Après avoir exécuté `AllComptes`, copiez un ID de compte et utilisez-le dans `CompteById` pour tester la récupération d'un compte spécifique.

---

📚 Pour plus d'informations sur Kreya : [kreya.app/docs](https://kreya.app/docs)