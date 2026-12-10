# Diagrama de Sequência — Solicitação de Coleta Seletiva



1. **Fluxo Principal** — happy path da coleta seletiva.
2. **Fluxo de Exceções** — cancelamento, segunda tentativa por ausência e não realização.

---

## 1. Fluxo Principal (Happy Path)

```mermaid
sequenceDiagram
    autonumber
    participant S as Solicitante
    participant C as Coordenação
    participant Col as Coletor
    participant Sol as Solicitação
    participant A as Agendamento
    participant ColetaObj as Coleta

    S->>Sol: 1. Informa endereço, data preferencial e materiais (R1)
    Sol->>C: 2. Encaminha solicitação para análise (R4)
    C->>C: 3. Verifica área de atendimento (R3)
    C->>C: 4. Verifica materiais aceitos: papel, plástico, metal, vidro (R2)

    alt Solicitação aprovada
        C->>A: 5. Agenda coleta conforme disponibilidade do coletor por turno (R5, R10)
        A->>ColetaObj: 6. Cria coleta atribuída ao coletor (máx. 3 por turno) (R13)
        C-->>S: 7. Confirma agendamento ao solicitante
        S->>S: 8. Acompanha agendamento e execução
    else Rejeitada
        C-->>S: 5. Informa rejeição (fora de área ou material não aceito)
    end

    Col->>ColetaObj: 9. Consulta coletas atribuídas ao seu turno (R13)
    Col->>ColetaObj: 10. Registra início do deslocamento (R13)
    ColetaObj->>Col: 11. Desloca até o endereço do solicitante

    alt Solicitante presente no local
        Col->>ColetaObj: 12. Realiza coleta dos materiais recicláveis
        Col->>ColetaObj: 13. Registra realização/conclusão da coleta (R8, R15)
    else Solicitante ausente
        Col->>ColetaObj: 12. Registra tentativa sem sucesso (R14)
        ColetaObj->>C: 13. Notifica falha por ausência (R7)
        C->>C: 14. Agenda uma única segunda tentativa (R7, R11)
        C-->>Col: 15. Informa nova data da segunda tentativa

        alt Sucesso na segunda tentativa
            Col->>ColetaObj: 16. Realiza coleta na segunda tentativa
            Col->>ColetaObj: 17. Registra realização da coleta
        else Falha novamente
            Col->>ColetaObj: 16. Registra não realização da coleta (R8)
        end
    end

    C->>C: 18. Atualiza histórico de coletas (realizada, cancelada ou não realizada) (R12)
```

---

## 2. Fluxo de Exceções (Cancelamento e Não Realização)

```mermaid
sequenceDiagram
    autonumber
    participant S as Solicitante
    participant C as Coordenação
    participant Col as Coletor
    participant Sol as Solicitação
    participant ColetaObj as Coleta

    %% Cenário A: Cancelamento antes do deslocamento (R6)
    S->>Sol: 1. Informa endereço, data e materiais (R1)
    Sol->>C: 2. Encaminha para análise (R4)
    C->>A: 3. Agenda coleta e atribui a coletor (R5, R10, R13)
    A->>ColetaObj: 4. Cria coleta com status Agendada

    S->>C: 5. Solicita cancelamento antes do início do deslocamento (R6)
    C->>ColetaObj: 6. Altera status da coleta para Cancelada
    C->>C: 7. Libera vaga do coletor para novo agendamento
    C-->>S: 8. Confirma cancelamento

    %% Cenário B: Segunda tentativa por ausência (R7, R11)
    Col->>ColetaObj: 9. Registra tentativa sem sucesso (solicitante ausente) (R14)
    ColetaObj->>C: 10. Notifica falha por ausência (R7)
    C->>C: 11. Agenda única segunda tentativa (R11)
    C-->>Col: 12. Informa nova data da segunda tentativa

    Col->>ColetaObj: 13. Segunda tentativa: coleta realizada ou não realizada (R8)
```

---

## Legenda das Regras de Negócio (R1 a R16)

| Regra | Descrição | Onde aparece no diagrama |
|-------|-----------|--------------------------|
| R1 | Cada solicitação indica endereço, data preferencial e tipos de materiais ofertados. | Etapa 1 (ambos os diagramas) |
| R2 | Coleta apenas papel, plástico, metal e vidro. Não recolhe perigosos/hospitalares. | Etapa 4 (Fluxo Principal) |
| R3 | Somente endereços da área de atendimento podem receber coletas. | Etapa 3 (Fluxo Principal) |
| R4 | Cada solicitação deve ser analisada pela coordenação antes do agendamento. | Etapa 2 (ambos os diagramas) |
| R5 | Um coletor pode receber até três coletas num mesmo turno. | Etapa 5 (Fluxo Principal) |
| R6 | O solicitante pode cancelar antes de o coletor iniciar o deslocamento. | Etapa 5 (Fluxo de Exceções) |
| R7 | Se o coletor não encontrar o solicitante, pode haver uma única nova tentativa agendada. | Etapa 13 e 14 (Fluxo Principal) |
| R8 | A conclusão ou não realização da coleta deve ser registrada pelo coletor. | Etapas 13, 17 e 16 (Fluxo Principal) |
| R9 | Coordenação analisa área atendida e materiais antes de autorizar o agendamento. | Etapas 3 e 4 (Fluxo Principal) |
| R10 | Agenda conforme disponibilidade dos coletores por turno. | Etapa 5 (Fluxo Principal) |
| R11 | Quando a primeira tentativa falhar por ausência, pode agendar uma segunda. | Etapa 14 (Fluxo Principal) |
| R12 | Consulta histórico de coletas realizadas, canceladas e não realizadas. | Etapa 18 (Fluxo Principal) |
| R13 | Coletor consulta coletas atribuídas e registra início do deslocamento. | Etapas 9 e 10 (Fluxo Principal) |
| R14 | Se ninguém estiver no local, registra tentativa sem sucesso. | Etapa 9 (Fluxo de Exceções) |
| R15 | Ao concluir a coleta, registra sua realização. | Etapa 13 (Fluxo Principal) |
| R16 | Solicitante quer informar endereço/materiais, saber se região é atendida, acompanhar e cancelar antes da saída. | Coberto por S, Sol e C nos dois diagramas |

---

## Limites do Escopo (não implementados)

- GPS, cálculo de rotas, gestão de veículos, venda de recicláveis e controle financeiro.
- Não foram modelados nos diagramas acima.

