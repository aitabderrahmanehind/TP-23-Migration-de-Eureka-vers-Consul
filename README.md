# 🚗 Migration Architecture Microservices : Eureka vers Consul

## 📝 Description du Projet

Ce projet illustre la migration d'une architecture microservices basée sur **Netflix Eureka** vers **HashiCorp Consul** pour la découverte de services et la configuration centralisée.

L'application permet la gestion de voitures et de clients, avec une communication inter-services orchestrée via une Gateway.

## 🏗️ Architecture Technique

Le système est composé des services suivants :

| Service | Port | Technologie | Description |
|---------|------|-------------|-------------|
| **Consul** | `8500` | HashiCorp | Service Registry & Config Server |
| **Gateway** | `8888` | Spring Cloud Gateway | Point d'entrée unique & Routage |
| **Service Client** | `8088` | Spring Boot | Gestion des clients (MySQL) |
| **Service Car** | `8089` | Spring Boot | Gestion des voitures (MySQL, consomme Service Client) |

*(L'ancien serveur Eureka est conservé dans le dossier `server_eureka` à titre d'archive).*

## 🛠️ Technologies Clés

- **Java 17**
- **Spring Boot 3.2**
- **Spring Cloud 2023**
- **Consul Discovery &param Config**
- **Spring Data JPA** (MySQL)
- **Lombok**
- **Actuator** (pour les health checks Consul)

## 🚀 Installation et Démarrage

### Prérequis
- Consul installé et démarré (`consul agent -dev`)
- MySQL (ou H2 pour tests rapides)

### Démarrage des Services
1. **Démarrer Consul** (si pas déjà fait)
2. **Démarrer Gateway** (`gateway`)
3. **Démarrer Service Client** (`client`)
4. **Démarrer Service Car** (`car`)

## 📸 Aperçus

**Dashboard Consul :**
![Dashboard Consul](consul_dashboard.png)
*Vue des services enregistrés dans Consul*

**Diagramme d'Architecture :**
![Architecture](architecture_diagram.png)

## 🔄 Fonctionnement

Le `Service Car` interroge le `Service Client` pour enrichir les données des véhicules avec les informations de leurs propriétaires. Cette communication passe par la Gateway ou directement via la résolution de service Consul.

Les configurations sont centralisées dans le Key/Value Store de Consul.