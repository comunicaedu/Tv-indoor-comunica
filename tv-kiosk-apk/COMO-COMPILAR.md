# Duservice TV — App Kiosk para Android TV / Fire Stick

App WebView que abre direto `https://duservice.app.br/tv/{slug}` em fullscreen,
trava a tela (bloqueia HOME/BACK), inicia sozinho quando a TV liga e mantém
a tela sempre ativa. **Sem licença, sem mensalidade.**

---

## Opção A — Compilar online (mais fácil, 5 min, sem instalar nada)

1. Zipe a pasta `tv-kiosk-apk` inteira.
2. Vá em **https://appetize.io/upload** ou use um builder online como **Codemagic** (plano free), ou **GitHub Actions** com o workflow `android-apk`.
3. Alternativa mais simples: suba o projeto no **https://replit.com** com template Android — build sai em minutos.

## Opção B — Android Studio (recomendado, 10 min)

1. Baixe o Android Studio grátis: https://developer.android.com/studio
2. `File > Open` → escolha a pasta `tv-kiosk-apk`.
3. Aguarde o Gradle sincronizar (~3 min primeira vez).
4. Menu `Build > Build Bundle(s)/APK(s) > Build APK(s)`.
5. O APK sai em `app/build/outputs/apk/debug/app-debug.apk`.

## Instalar no Fire Stick / Android TV

1. Habilite **Apps de fontes desconhecidas** nas configurações da TV.
2. Instale o **Downloader** (app grátis da Amazon Store).
3. Hospede o APK numa URL simples (Google Drive público, seu próprio site, etc.).
4. Abra o Downloader → cole a URL → instala.

## Usar

- Primeira vez: digite o **slug do cliente** (ex: `house-pizzaria`) e toque **Salvar**.
- Nunca mais precisa mexer — ao ligar a TV, abre sozinho e começa a tocar.
- Pra trocar o slug: aperte **VOLUME+ 7 vezes rápido** e volta pra tela de setup.

## Definir como launcher (opcional, mais travado ainda)

Ao apertar HOME pela primeira vez, o Android pergunta qual app usar como
tela inicial. Escolha **Duservice TV → Sempre**. Aí ele vira o launcher e
o cliente não consegue mais sair pra nenhuma outra tela.
