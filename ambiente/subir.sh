#!/usr/bin/env bash
# Sobe a loja completa na máquina: API em localhost:3000 e front em localhost:8080.
# Uso: bash ambiente/subir.sh   (Ctrl+C encerra os dois)
set -euo pipefail
cd "$(dirname "$0")"

VERSAO_API=3.8.0
# Versão fixa do front publicado em front.serverest.dev (ramo "legado").
VERSAO_FRONT=5cd80fb5111313547ff6d9ee7d82aabe71673591

if [ "$(cat front/build/versao.txt 2>/dev/null)" != "$VERSAO_FRONT" ]; then
  echo "Compilando o front. Só acontece na primeira vez e leva alguns minutos."
  rm -rf front
  git init -q front
  git -C front fetch -q --depth 1 https://github.com/ServeRest/front.git "$VERSAO_FRONT"
  git -C front checkout -q FETCH_HEAD

  # O endereço da API é fixo no código do front: troca o público pelo local.
  sed -i.original "s#https://serverest.dev#http://localhost:3000#" front/src/services/utils.js
  grep -q "http://localhost:3000" front/src/services/utils.js

  (
    cd front
    npm ci --ignore-scripts --no-audit --no-fund --loglevel=error
    # O front usa webpack 4, que precisa desta opção no Node atual.
    # CI=false evita que avisos antigos de lint do front parem a compilação.
    CI=false NODE_OPTIONS=--openssl-legacy-provider npm run build
  )
  echo "$VERSAO_FRONT" > front/build/versao.txt
fi

trap 'kill $(jobs -p) 2>/dev/null || true' EXIT
npx --yes "serverest@$VERSAO_API" --nodoc &
npx --yes serve@14.2.8 -s front/build -l 8080 --no-clipboard &
wait
