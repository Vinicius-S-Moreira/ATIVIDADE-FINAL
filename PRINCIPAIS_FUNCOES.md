# Principais Funções - Projeto Coleta Seletiva

Este documento resume as principais funcionalidades do sistema de Coleta Seletiva de Resíduos, modelado no projeto.

## 1. Acesso ao Sistema

- **Solicitante:** acessa a opção "Nova Solicitação de Coleta" para iniciar o processo.
- **Sistema:** recebe a solicitação e direciona para o formulário de cadastro.

## 2. Cadastro de Solicitação

- O solicitante preenche o formulário com:
  - Endereço completo
  - Campo de data preferencial
  - Lista de materiais recicláveis (papel, plástico, metal, vidro)
- Esses dados são enviados para o **Banco de Dados**.

## 3. Seleção de Materiais

- O sistema permite que o solicitante marque os materiais ofertados para coleta.
- Caso haja materiais proibidos (perigosos, hospitalares ou contaminados), a coopérativa não os recolhe.

## 4. Validação de Materiais Proibidos

- O sistema verifica se há materiais proibidos na solicitação.
- Caso encontrados:
  - A solicitação não é salva.
  - Exibe mensagem de erro (uso FAI01).

## 5. Confirmação de Materiais Válidos

- Se todos os materiais forem válidos, o sistema prossegue com a solicitação.
- Valida novamente os materiais proibidos (verificação dupla / "ok").

## 6. Gravação da Solicitação

- O sistema grava a solicitação com status "Pendente de Análise".
- As informações são armazenadas no **Banco de Dados**.

## 7. Geração do Protocolo

- O sistema gera e exibe o código de protocolo para o solicitante.
- O protocolo permite o acompanhamento da solicitação.

## Fluxo Resumido

```
Solicitante → Cadastro → Validação → Gravação → Protocolo
     ↓        ↓          ↓          ↓         ↓
  Formulario   Endereco   Materiais   Status   Código
              Data       Válidos     Pendente  de Acesso
```

## Tecnologias Utilizadas

- **Android:** Exemplos de atividades (`MainActivity.kt`, `SegundaActivity.kt`) e layouts XML.
- **UML:** Diagrama de sequência da coleta seletiva (`Diagrama_Sequencia_Coleta_Seletiva.drawio`).
- **Documentação:** GUIA_ANDROID_STUDIO.md e TDE_02_Modelagem_UML_Coleta_Seletiva.md.