# Compilar APK sem instalar nada (GitHub Actions)

**5 minutos, 100% online, grátis.**

## Passo a passo

1. **Crie uma conta grátis no GitHub:** https://github.com/signup

2. **Crie um repositório novo:**
   - Clique em `+` (canto superior direito) → `New repository`
   - Nome: `duservice-tv-apk`
   - Marque **Public** (grátis) ou Private
   - Clique `Create repository`

3. **Faça upload dos arquivos:**
   - Na tela do repositório vazio, clique `uploading an existing file`
   - Arraste **TODA a pasta `tv-kiosk-apk`** (com o `.github` incluso) pra dentro
   - Escreva "primeiro commit" e clique `Commit changes`

4. **Aguarde o build (~4 min):**
   - Vá na aba **Actions** do repositório
   - Você vai ver "Build APK" rodando (bolinha amarela → verde ✅)

5. **Baixe o APK:**
   - Clique no build verde
   - Role até o final → seção **Artifacts**
   - Clique em `duservice-tv-apk` → baixa um ZIP com o `app-debug.apk` dentro

Pronto! Agora é só instalar no Fire Stick via Downloader.

## Quando quiser mudar algo no app

Edite os arquivos direto no GitHub → salvar → um novo build roda automaticamente → baixa o novo APK.
