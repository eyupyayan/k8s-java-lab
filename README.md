# Kubernetes Java Lab 🚀

Dette prosjektet er et **læringsprosjekt i Kubernetes**, laget for å bli kjent med de viktigste konseptene i praksis ved hjelp av:

- **WSL2 (Linux-miljø på Windows)**
- **Docker Desktop**
- **Kubernetes (lokal cluster via Docker Desktop)**
- **Java (uten rammeverk, kun standardbibliotek)**

Prosjektet viser hvordan en Java-applikasjon:
- containeriseres med Docker
- deployes til Kubernetes
- konfigureres med ConfigMap og Secret
- kjøres som Deployment med flere replika
- eksponeres via Service
- overvåkes med health checks

---

## 🧠 Hva du lærer i dette prosjektet

- Hvordan Kubernetes **fungerer konseptuelt**
- Hvordan Kubernetes **faktisk brukes i praksis**
- Forskjellen på:
  - Pod
  - Deployment
  - Service
  - ConfigMap
  - Secret
- Hvordan Java-apper konfigureres via miljøvariabler
- Hvordan Kubernetes håndterer:
  - restarts
  - skalering
  - nettverk
  - health checks

---

## 📁 Prosjektstruktur

```text
k8s-java-lab/
│
├── app/
│   ├── Main.java          # Enkel HTTP-server
│   ├── AppConfig.java     # Leser config fra env vars
│   └── Dockerfile         # Bygger Java-container
│
├── k8s/
│   ├── namespace.yaml
│   ├── configmap.yaml
│   ├── secret.yaml
│   ├── deployment.yaml
│   └── service.yaml
│
└── README.md