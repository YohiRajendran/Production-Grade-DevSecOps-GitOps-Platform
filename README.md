# DevOps Mega Project: From Code to Kubernetes - Building a Production-Grade DevSecOps + GitOps Platform

## In this comprehensive demonstration, we will explore the complete deployment of a production-ready three-tier MERN stack application on an AWS EKS (Elastic Kubernetes Service) cluster, showcasing real-world DevOps practices.
#
### <mark>Project Deployment Flow:</mark>
<img src="./Devops-Mega-Project-Jenkins-ArgoCD-EKS/Assets/DevSecOps+GitOps.gif" />

#

## Tech stack used in this project:
- GitHub (Code)
- Docker (Containerization)
- Jenkins (CI)
- OWASP (Dependency check)
- SonarQube (Quality)
- Trivy (Filesystem Scan)
- ArgoCD (CD)
- Redis (Caching)
- AWS EKS (Kubernetes)
- Helm (Monitoring using grafana and prometheus)

## 🛠️ Tech Stack Used

---

### 🚀 Core DevSecOps Stack

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/github/github-original.svg" height="45"/>
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/jenkins/jenkins-original.svg" height="45"/>
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/docker/docker-original.svg" height="45"/>
  <img src="https://argo-cd.readthedocs.io/en/stable/assets/logo.png" height="45"/>
</p>

<p align="center">
GitHub • Jenkins • Docker • ArgoCD
</p>

---

### 🔐 Security & Code Quality

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/sonarqube/sonarqube-original.svg" height="45"/>
  <img src="https://raw.githubusercontent.com/aquasecurity/trivy/main/docs/imgs/logo.png" height="45"/>
  <img src="https://owasp.org/www-project-branding/assets/images/OWASP_Logo.svg" height="45"/>
</p>

<p align="center">
OWASP Dependency Check • SonarQube • Trivy
</p>

---

### ☸️ Kubernetes & Cloud

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/kubernetes/kubernetes-plain.svg" height="45"/>
  <img src="https://helm.sh/img/helm.svg" height="45"/>
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/redis/redis-original.svg" height="45"/>
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/amazonwebservices/amazonwebservices-original-wordmark.svg" height="45"/>
</p>

<p align="center">
AWS EKS • Helm • Redis
</p>

---

### 📊 Monitoring & Observability

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/prometheus/prometheus-original.svg" height="45"/>
  <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/grafana/grafana-original.svg" height="45"/>
</p>

<p align="center">
Prometheus • Grafana
</p>

---
### DevSecOps Architecture

![DevSecOps Architecture](./Devops-Mega-Project-Jenkins-ArgoCD-EKS/Assets/architectures.png)

---

### 🔄 CI/CD Flow

![CI/CD Flow](./Devops-Mega-Project-Jenkins-ArgoCD-EKS/Assets/flow.png)

---

🔄 CI Pipeline (Jenkins)

✔ Code Checkout
✔ Trivy Filesystem Scan
✔ OWASP Dependency Check
✔ SonarQube Code Analysis
✔ Docker Image Build
✔ Docker Push to DockerHub

🚀 CD Pipeline (GitOps with ArgoCD)

✔ Update Kubernetes Manifests
✔ Push Changes to GitHub
✔ ArgoCD Auto Sync
✔ Rolling Deployment to AWS EKS
✔ Zero Downtime Deployment

---

🧠 Key Features

✅ DevSecOps Integrated CI

✅ Automated Vulnerability Scanning

✅ GitOps Deployment Strategy

✅ Kubernetes Rolling Updates

✅ Monitoring Enabled

✅ Email Notifications

✅ Secure Credential Handling

✅ Fully Automated End-to-End Flow

