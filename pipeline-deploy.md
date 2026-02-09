Pipeline de deploy (Docker + CI/CD)

Build: instalar deps, rodar lint/tests, gerar build (API + front se houver).
Containerize: gerar imagem Docker multi-stage, versionar por tag (commit + semver).
Scan: checar vulnerabilidades (SCA + image scan).
Deploy: publicar em registry (GHCR/Docker Hub) e fazer rollout em ambiente alvo.
Monitor: health checks, logs centralizados e alertas.
Exemplo de fluxo CI/CD

PR: lint → unit tests → build
Main: build → docker build → scan → push
Staging: deploy → smoke tests
Prod: manual approval → deploy → rollback automatico se falhar
Tecnologias sugeridas

CI: GitHub Actions
Registry: GHCR
Deploy: Docker Compose (simples) ou Kubernetes (crescimento)
Observabilidade: Prometheus + Grafana, logs em Loki/ELK
Se quiser, posso montar o arquivo dockerfile, docker-compose.yml e um workflow de GitHub Actions.