# TDE 02 — Modelagem de Sistemas
## Solicitação de Coleta Seletiva

**Disciplina:** Modelagem de Sistemas  
**Anexo da Equipe 06**  
**Desafio da equipe:** Gerenciar solicitações, agendamentos e execução de coletas de materiais recicláveis.  
**Data:** 08/12/2026

---

## 1. Contexto do Problema

Uma cooperativa recolhe materiais recicláveis (papel, plástico, metal e vidro) em residências e pequenos estabelecimentos. Os pedidos chegam por telefone ou mensagens, dificultando a alocação dos coletores e o acompanhamento da execução. O objetivo é organizar o serviço por meio de solicitações e agendamentos registrados.

**Não estão no escopo (limites):** GPS, cálculo de rotas, gestão de veículos, venda de recicláveis e controle financeiro.

---

## 2. Regras de Negócio Extraídas do Cenário

| ID | Regra | Fonte |
|----|-------|-------|
| R1 | Cada solicitação indica endereço, data preferencial e tipos de materiais ofertados. | Regulamento |
| R2 | A cooperativa coleta apenas papel, plástico, metal e vidro. Não recolhe materiais perigosos, hospitalares ou contaminados. | Regulamento |
| R3 | Somente endereços da área de atendimento podem receber coletas. | Regulamento |
| R4 | Cada solicitação deve ser analisada pela coordenação antes do agendamento. | Regulamento |
| R5 | Um coletor pode receber até três coletas num mesmo turno. | Regulamento |
| R6 | O solicitante pode cancelar antes de o coletor iniciar o deslocamento. | Regulamento |
| R7 | Se o coletor não encontrar o solicitante, pode haver uma única nova tentativa agendada. | Regulamento |
| R8 | A conclusão ou não realização da coleta deve ser registrada pelo coletor. | Regulamento |
| R9 | A coordenação analisa área atendida e materiais antes de autorizar o agendamento. | Coordenação |
| R10 | A coordenação agenda conforme disponibilidade dos coletores por turno. | Coordenação |
| R11 | Quando a primeira tentativa falha por ausência, a coordenação pode agendar uma segunda tentativa. | Coordenação |
| R12 | A coordenação consulta histórico de coletas realizadas, canceladas e não realizadas. | Coordenação |
| R13 | O coletor consulta as coletas atribuídas e registra o início do deslocamento. | Coletores |
| R14 | Se ninguém estiver no local, o coletor registra a tentativa sem sucesso. | Coletores |
| R15 | Ao concluir a coleta, o coletor registra sua realização. | Coletores |
| R16 | O solicitante quer informar endereço e materiais, saber se a região é atendida, acompanhar agendamento/execução e cancelar antes da saída do coletor. | Solicitantes |

---

## 3. Diagrama de Casos de Uso

O diagrama abaixo apresenta os atores (Solicitante, Coletor, Coordenação) e os casos de uso que atendem às necessidades levantadas nas fontes de informação.

```mermaid
usecaseDiagram
    actor Solicitante as "Solicitante"
    actor Coletor as "Coletor"
    actor Coordenador as "Coordenação"

    package "Solicitação e Atendimento" {
        UC1("Solicitar coleta") <<Solicitante>>
        UC2("Verificar se região é atendida") <<Solicitante>>
        UC3("Acompanhar agendamento e execução") <<Solicitante>>
        UC4("Cancelar solicitação") <<Solicitante>>
    }

    package "Análise e Agendamento (Coordenação)" {
        UC5("Analisar solicitação (área e materiais)") <<Coordenador>>
        UC6("Agendar coleta (por turno e coletor)") <<Coordenador>>
        UC7("Agendar segunda tentativa (ausência)") <<Coordenador>>
        UC8("Consultar histórico de coletas") <<Coordenador>>
    }

    package "Execução da Coleta (Coletor)" {
        UC9("Consultar coletas atribuídas") <<Coletor>>
        UC10("Registrar início do deslocamento") <<Coletor>>
        UC11("Registrar tentativa sem sucesso") <<Coletor>>
        UC12("Registrar realização/conclusão da coleta") <<Coletor>>
    }

    Solicitante --> UC1
    Solicitante --> UC2
    Solicitante --> UC3
    Solicitante --> UC4

    Coordenador --> UC5
    Coordenador --> UC6
    Coordenador --> UC7
    Coordenador --> UC8

    Coletor --> UC9
    Coletor --> UC10
    Coletor --> UC11
    Coletor --> UC12

    UC1 ..> UC5 : dispara
    UC5 ..> UC6 : aprova
    UC6 ..> UC9 : atribui
    UC11 ..> UC7 : dispara
    UC4 ..> UC6 : libera vaga
```

### Relações entre casos de uso
- **Solicitar coleta → Analisar solicitação:** toda solicitação deve passar pela coordenação (R4, R9).
- **Analisar solicitação → Agendar coleta:** apenas solicitações aprovadas são agendadas.
- **Agendar coleta → Consultar coletas atribuídas:** o coletor só visualiza o que lhe foi atribuído (R13).
- **Registrar tentativa sem sucesso → Agendar segunda tentativa:** regra de exceção da ausência (R7, R11).
- **Cancelar solicitação → Agendar coleta:** cancelamento libera a vaga do coletor para nova alocação (R6).

---

## 4. Diagrama de Classes

O modelo de classes reflete as entidades do domínio, seus atributos (extraídos das fontes de informação) e os relacionamentos exigidos pelas regras de negócio.

```mermaid
classDiagram
    class Solicitante {
        +String idSolicitante
        +String nome
        +String telefone
        +String mensagem
        +Endereco endereco
        +Date dataPreferencial
        +List~Material~ materiais
        +boolean regiaoAtendida()
        +void cancelarSolicitacao()
    }

    class Coletor {
        +String idColetor
        +String nome
        +Turno turno
        +int maxColetasPorTurno = 3
        +List~Coleta~ coletasAtribuidas
        +void consultarColetas()
        +void registrarInicioDeslocamento()
        +void registrarTentativaFalha()
        +void registrarRealizacao()
    }

    class Coordenador {
        +String idCoordenador
        +String nome
        +boolean analisarSolicitacao(Solicitacao s)
        +void agendarColeta(Solicitacao s, Coletor c, Turno t)
        +void agendarSegundaTentativa(Coleta c)
        +List~Coleta~ consultarHistorico()
    }

    class Solicitacao {
        +String idSolicitacao
        +Endereco endereco
        +Date dataPreferencial
        +List~Material~ materiais
        +StatusSolicitacao status
        +Date dataSolicitacao
        +boolean isAtendida()
    }

    class Agendamento {
        +String idAgendamento
        +Date dataAgendada
        +Turno turno
        +Coletor coletor
        +Solicitacao solicitacao
    }

    class Coleta {
        +String idColeta
        +Date dataColeta
        +StatusColeta status
        +DateTime inicioDeslocamento
        +DateTime horaChegadaLocal
        +boolean tentativaRealizada
        +boolean segundaTentativaAgendada
        +void registrarConclusao()
        +void registrarNaoRealizacao()
    }

    class Endereco {
        +String rua
        +String numero
        +String bairro
        +String cidade
        +boolean dentroAreaAtendimento()
    }

    class Material {
        <<enumeration>>
        PAPEL
        PLASTICO
        METAL
        VIDRO
    }

    class Turno {
        <<enumeration>>
        MANHA
        TARDE
        NOITE
    }

    class StatusSolicitacao {
        <<enumeration>>
        SOLICITADA
        EM_ANALISE
        APROVADA
        REJEITADA
        CANCELADA
    }

    class StatusColeta {
        <<enumeration>>
        AGENDADA
        EM_DESLOCAMENTO
        TENTATIVA_FALHA
        SEGUNDA_TENTATIVA
        REALIZADA
        NAO_REALIZADA
    }

    Solicitante "1" -- "0..*" Solicitacao : faz
    Solicitacao "1" -- "1" Agendamento : gera
    Agendamento "1" -- "1" Coleta : executa
    Coletor "1" -- "0..*" Coleta : atende (até 3 por turno)
    Coordenador "1" -- "0..*" Solicitacao : analisa
    Coordenador "1" -- "0..*" Agendamento : agenda
    Solicitacao "1" -- "1..*" Material : solicita
    Solicitacao "1" -- "1" Endereco : informado em
    Endereco "1" -- "0..*" Solicitacao : recebe

    Solicitante ..|> Pessoa
    Coletor ..|> Pessoa
    Coordenador ..|> Pessoa

    class Pessoa {
        +String id
        +String nome
        +String contato
    }
```

### Coerência do diagrama de classes com as regras
- **Endereco.dentroAreaAtendimento()** implementa R3 e R9 (coordenação verifica a área antes de agendar).
- **Coletor.maxColetasPorTurno = 3** implementa R5 (limite de até três coletas por turno).
- **Solicitacao.status** com `CANCELADA` apoia R6 (cancelamento antes do deslocamento).
- **Coleta.segundaTentativaAgendada** e **StatusColeta.SEGUNDA_TENTATIVA** implementam R7 e R11 (apenas uma nova tentativa por ausência).
- **Material** restrito a PAPEL, PLÁSTICO, METAL e VIDRO implementa R2 (não coleta perigosos/hospitalares).

---

## 5. Diagrama de Sequência (Fluxo Principal)

Sequência do fluxo principal: solicitação, análise, agendamento, execução e conclusão da coleta.

```mermaid
sequenceDiagram
    autonumber
    participant S as Solicitante
    participant C as Coordenação
    participant Col as Coletor
    participant Solic as Solicitação
    participant A as Agendamento
    participant ColetaObj as Coleta

    S->>Solic: 1. Informa endereço, data preferencial e materiais (R1)
    Solic->>C: 2. Encaminha solicitação para análise
    C->>C: 3. Verifica área de atendimento e materiais (R3, R9)
    alt Solicitação aprovada
        C->>A: 4. Agenda coleta conforme disponibilidade do coletor por turno (R10, R5)
        A->>ColetaObj: 5. Cria coleta atribuída ao coletor
        C-->>S: 6. Confirma agendamento
        S->>S: 7. Acompanha agendamento e execução (R3 solicitante)
    else Rejeitada (fora de área ou material não aceito)
        C-->>S: 6. Informa rejeição da solicitação
    end

    Col->>ColetaObj: 8. Consulta coletas atribuídas ao seu turno (R13)
    Col->>ColetaObj: 9. Registra início do deslocamento (R13)
    Col->>Local: 10. Desloca até o endereço do solicitante

    alt Solicitante presente
        Col->>ColetaObj: 11. Realiza coleta de materiais (papel, plástico, metal, vidro)
        Col->>ColetaObj: 12. Registra realização/conclusão da coleta (R8, R15)
    else Solicitante ausente
        Col->>ColetaObj: 13. Registra tentativa sem sucesso (R14)
        ColetaObj->>C: 14. Notifica falha por ausência
        C->>C: 15. Agenda uma única segunda tentativa (R7, R11)
        C-->>Col: 16. Informa nova data da segunda tentativa
    end

    C->>C: 17. Atualiza histórico (realizada / cancelada / não realizada) (R12)
```

---

## 6. Diagrama de Atividades

Modelo do processo de negócio de agendamento e execução da coleta seletiva, incluindo o fluxo de exceção por ausência do solicitante.

```mermaid
activityDiagram
    start
    :Solicitante informa endereço, data preferencial e materiais;
    :Coordenação verifica se endereço está na área de atendimento;
    if (Endereço atendido?) then (sim)
        :Coordenação verifica se materiais são aceitos (papel, plástico, metal, vidro);
        if (Materiais aceitos?) then (sim)
            :Coordenação agenda coleta conforme disponibilidade do coletor por turno (máx. 3);
            :Coletor consulta coletas atribuídas;
            :Coletor registra início do deslocamento;
            :Coletor desloca até o local;
            if (Solicitante encontrado?) then (sim)
                :Coletor realiza a coleta;
                :Coletor registra realização da coleta;
                stop
            else (não)
                :Coletor registra tentativa sem sucesso;
                :Coordenação agenda uma única segunda tentativa;
                :Coletor realiza segunda tentativa;
                if (Sucesso na segunda?) then (sim)
                    :Coletor registra realização da coleta;
                    stop
                else (não)
                    :Registro de não realização da coleta;
                    stop
                endif
            endif
        else (não)
            :Rejeita solicitação (material não aceito);
            stop
        endif
    else (não)
        :Rejeita solicitação (fora da área de atendimento);
        stop
    endif
```

---

## 7. Diagrama de Estados (Ciclo de Vida da Coleta)

O diagrama abaixo modela os estados por os quais passa uma **coleta** desde o agendamento até a conclusão, respeitando as regras R6, R7, R8 e R15.

```mermaid
stateDiagram-v2
    [*] --> Agendada
    Agendada --> EmDeslocamento : Coletor registra início do deslocamento (R13)
    EmDeslocamento --> Realizada : Coleta concluída e registrada (R8, R15)
    EmDeslocamento --> TentativaFalha : Nenhum solicitante no local (R14)
    TentativaFalha --> SegundaTentativa : Coordenação agenda nova tentativa (R7, R11)
    SegundaTentativa --> Realizada : Segunda tentativa concluída
    SegundaTentativa --> NaoRealizada : Falha novamente (não realização registrada)
    Agendada --> Cancelada : Solicitante cancela antes do deslocamento (R6)
    Cancelada --> [*]
    Realizada --> [*]
    NaoRealizada --> [*]
```

Notas de estado:
- **Agendada:** coleta atribuída a um coletor em um turno, aguardando deslocamento.
- **EmDeslocamento:** coletor iniciou o trajeto (registro obrigatório R13). A partir daqui, o solicitante não pode mais cancelar (R6).
- **TentativaFalha:** coletor não encontrou o solicitante; registro da tentativa sem sucesso (R14).
- **SegundaTentativa:** única nova tentativa permitida por ausência (R7, R11).
- **Realizada / NaoRealizada / Cancelada:** estados finais; todos devem ser registrados pelo coletor/coordenação (R8, R12).

---

## 8. Justificativa das Escolhas de Modelagem

### 8.1 Coerência com as regras do cenário

Cada elemento dos diagramas foi derivado diretamente das **fontes de informação** (Regulamento, Solicitantes, Coletores, Coordenação) apresentadas no anexo:

1. **Casos de uso:** Os atores correspondem aos três interessados citados (Solicitante, Coletor, Coordenação). Os casos de uso espelham os desejos dos solicitantes (informar endereço/materiais, saber se região é atendida, acompanhar, cancelar), dos coletores (consultar atribuídas, registrar início, tentativa sem sucesso, conclusão) e da coordenação (analisar antes de agendar, agenda por turno, segunda tentativa, histórico).

2. **Classes:** Atributos como `endereco`, `dataPreferencial`, `materiais`, `maxColetasPorTurno`, `status` e `inicioDeslocamento` foram criados para tornar explícitas as informações que o sistema deve armazenar e manipular, de modo a aplicar regras como R2 (tipos de material), R3 (área de atendimento), R5 (limite de 3 por turno) e R6 (cancelamento antes do deslocamento).

3. **Sequência:** A ordem das mensagens respeita o fluxo normativo: nenhuma coleta é agendada antes da análise da coordenação (R4, R9); o coletor só age sobre coletas a ele atribuídas (R13); a segunda tentativa só ocorre após registro de falha por ausência (R7, R11).

4. **Atividades:** Os pontos de decisão (endereço atendido, materiais aceitos, solicitante presente) são exatamente as condições de negócio que determinam se a coleta avança, é rejeitada ou gera exceção. Os terminais "stop" representam a obrigatoriedade de registro da conclusão ou não realização (R8).

5. **Estados:** O ciclo de vida da coleta captura as transições permitidas pelo negócio. Notavelmente, o estado `Cancelada` só é acessível a partir de `Agendada` (antes do deslocamento), refletindo R6. O salto de `TentativaFalha` para `SegundaTentativa` ocorre apenas uma vez, modelando R7/R11.

### 8.2 Coerência entre os modelos

Os cinco diagramas são consistentes entre si:

| Elemento | Casos de Uso | Classes | Sequência | Atividades | Estados |
|----------|--------------|---------|-----------|------------|---------|
| Atores | Solicitante, Coletor, Coordenação | Solicitante, Coletor, Coordenador | S, Col, C | implícitos (swimlanes lógicos) | — |
| Solicitação | UC1, UC5 | Solicitacao | Solicitação | nó inicial e decisões | Agendada |
| Agendamento | UC6 | Agendamento | Agendamento | nó de agendamento | Agendada → EmDeslocamento |
| Execução | UC10, UC12 | Coleta | ColetaObj | deslocamento, coleta, registro | EmDeslocamento → Realizada |
| Cancelamento | UC4 | Solicitacao.status=CANCELADA | (fluxo alternativo) | rejeição / cancelamento | Cancelada |
| Segunda tentativa | UC7 | Coleta.segundaTentativa | notifica C → agenda | decisão após ausência | TentativaFalha → SegundaTentativa |
| Histórico | UC8 | Coordenador.consultarHistorico | atualiza histórico | — | estados finais |

- O **diagrama de classes** fornece a estrutura estática que dá suporte ao **diagrama de sequência** (objetos trocando mensagens) e ao **diagrama de estados** (instâncias de `Coleta` mudando de estado).
- O **diagrama de atividades** detalha o fluxo de controle resumido na **sequência**, incluindo desvios por exceção que são representados como transições no **diagrama de estados**.
- Nenhum caso de uso, classe, mensagem ou estado introduz funcionalidade fora do escopo (não há GPS, veículos, rota, financeiro ou venda de recicláveis), respeitando os **limites do escopo**.

---

## 9. Conclusão

A modelagem UML proposta cobre todo o processo de negócio de solicitação de coleta seletiva da cooperativa: desde o contato do solicitante, passando pela análise e agendamento da coordenação, até a execução e registro pela equipe de coleta. Os diagramas de casos de uso, classes, sequência, atividades e estados estão coerentes entre si e com todas as regras de negócio extraídas do documento fornecido, respeitando os limites de escopo definidos pela equipe.
