# 📱 Guia Essencial do Android Studio — Lógica + Sintaxe com Atividades Conectadas

Este guia é para você **aprender do zero** usando o Android Studio com **Kotlin** (a linguagem oficial do Android).

O método aqui é simples: **cada atividade se conecta com a próxima**. No final, você terá um app funcional que cresceu aos poucos.

---

## 🗺️ Roteiro das Atividades

| Atividade | O que você constrói | Conecta com... |
|-----------|---------------------|----------------|
| A0 | Ambiente pronto (Android Studio + Emulador) | A1 |
| A1 | Primeira tela com um texto | A2 |
| A2 | Botão que muda o texto (interação) | A3 |
| A3 | Segunda tela e navegação entre elas (Intent) | A4 |
| A4 | Lista de itens (RecyclerView) recebendo dados da tela anterior | A5 |
| A5 | Salvar a lista mesmo fechando o app (SharedPreferences) | Desafio final |
| 🏆 Desafio | App completo: Tarefas com tela de cadastro, lista e persistência | — |

---

## A0 — Antes de começar: instalar e entender a estrutura

### 1. Instale o Android Studio
Baixe em: [developer.android.com/studio](https://developer.android.com/studio)

Durante a instalação, marque:
- **Android SDK**
- **Android Virtual Device (Emulador)**

### 2. Crie seu primeiro projeto
1. Abra o Android Studio → **New Project**
2. Escolha **Empty Activity**
3. Nome: `MeuPrimeiroApp`
4. Linguagem: **Kotlin**
5. Minimum SDK: API 24 ou superior (Android 7.0+)

### 3. Estrutura de pastas (importante!)
```
app/
 └── src/
      └── main/
           ├── java/com/exemplo/meuprimeiroapp/
           │     └── MainActivity.kt      <- Lógica (Kotlin)
           ├── res/
           │     ├── layout/
           │     │     └── activity_main.xml  <- Tela (XML)
           │     └── values/
           │           └── strings.xml        <- Textos
           └── AndroidManifest.xml          <- Registro do app
```

### 4. Execute no emulador
Clique no botão verde ▶️ (Run) acima do código. Espere o emulador abrir.

> **Dica:** Se o emulador estiver lento, use um celular físico com **Depuração USB** ativada (Opções do desenvolvedor).

---

## A1 — Primeira tela: "Olá, mundo!"

### O que você vai aprender
- Criar um projeto do zero
- O que é um `Activity` (tela)
- Sintaxe básica do Kotlin: `class`, `fun`, `override`, `val`, `var`
- Layout em XML (`TextView`, `ConstraintLayout`)

### Sintaxe em foco (Kotlin)

```kotlin
package com.exemplo.meuprimeiroapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    // onCreate é executado quando a tela é criada
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
```

Explicação linha a linha:
- `class MainActivity : AppCompatActivity()` → sua classe herda de `AppCompatActivity` (o "esqueleto" de uma tela Android).
- `override fun onCreate(...)` → você está sobrescrevendo (redefinindo) um método que já existe no Android.
- `setContentView(R.layout.activity_main)` → diz qual arquivo XML esta tela deve mostrar.
- `R` é uma classe gerada automaticamente que referencia todos os seus recursos (layout, strings, imagens...).

### XML em foco (activity_main.xml)

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <TextView
        android:id="@+id/txtMensagem"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Olá, mundo!"
        android:textSize="24sp"
        android:layout_gravity="center"
        android:layout_marginTop="100dp"/>

</androidx.constraintlayout.widget.ConstraintLayout>
```

- `android:id="@+id/txtMensagem"` → dá um nome ao elemento para você acessá-lo no Kotlin.
- `@+id/` → cria um novo ID.

### Atividade A1 — Passo a passo
1. Crie o projeto **Empty Activity** chamado `MeuPrimeiroApp`.
2. No `activity_main.xml`, troque o texto do `TextView` para `"Bem-vindo ao meu app!"`.
3. No `MainActivity.kt`, deixe como está acima.
4. Rode no emulador. Você deve ver a mensagem na tela.

---

## A2 — Botão que muda o texto (interação)

### O que você vai aprender
- Adicionar um `Button` no XML
- Acessar elementos do XML pelo Kotlin (`findViewById`)
- Ouvir cliques (`setOnClickListener`)
- Mudar propriedades de um elemento pelo código

### Sintaxe em foco

```kotlin
// Acessar o botão e o texto definidos no XML
val btn = findViewById<Button>(R.id.btnMudar)
val txt = findViewById<TextView>(R.id.txtMensagem)

// Ouvir cliques
btn.setOnClickListener {
    txt.text = "Você clicou no botão!"
}
```

- `findViewById<T>(R.id.xxx)` → busca o elemento no XML pelo tipo `T`.
- `setOnClickListener { ... } → programa o que acontece quando o usuário clica. O bloco entre `{ }` é uma **função lambda** (função anônima curta).
- `txt.text = "..."` → altera o texto exibido na tela.

### XML: adicionando o botão

Cole isso dentro do `ConstraintLayout` do `activity_main.xml`:

```xml
<Button
    android:id="@+id/btnMudar"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Mudar texto"
    android:layout_marginTop="20dp"
    app:layout_constraintTop_toBottomOf="@id/txtMensagem"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent"/>
```

> Note: `app:layout_constraint...` serve para posicionar o elemento em relação ao outro (aqui, embaixo do TextView). Você precisará da linha `xmlns:app="http://schemas.android.com/apk/res-auto"` no `ConstraintLayout` raiz.

### Atividade A2 — Passo a passo
1. No `activity_main.xml`, adicione o `Button` acima.
2. No `MainActivity.kt`, dentro de `onCreate`, após `setContentView`, cole o código Kotlin de `findViewById` e `setOnClickListener`.
3. Rode. Clique no botão. O texto deve mudar.

---

## A3 — Segunda tela e navegação (Intent)

### O que você vai aprender
- Criar uma nova Activity (segunda tela)
- Navegar entre telas com `Intent`
- Enviar dados de uma tela para outra (`putExtra`)
- Receber dados (`getIntent().getStringExtra()`)

### Conexão com a atividade anterior
A partir de agora, o botão da Tela 1 não vai apenas mudar o texto: ele vai **abrir a Tela 2** e levar um nome digitado pelo usuário.

### Sintaxe em foco

**Enviar:**
```kotlin
val nome = "João"
val intent = Intent(this, SegundaActivity::class.java)
intent.putExtra("NOME_USUARIO", nome)
startActivity(intent)
```

**Receber:**
```kotlin
val nomeRecebido = intent.getStringExtra("NOME_USUARIO") ?: "Visitante"
txtBemVindo.text = "Olá, $nomeRecebido!"
```

- `Intent(this, SegundaActivity::class.java)` → diz: "estou nesta tela e quero ir para aquela".
- `putExtra("CHAVE", valor)` → coloca dados numa mala para levar para a outra tela.
- `getStringExtra("CHAVE")` → pega o dado de volta. O `?: "Visitante"` é o operador Elvis: se for nulo, usa "Visitante".
- `"$nomeRecebido"` → interpolação de string (Kotlin coloca a variável direto dentro do texto).

### Atividade A3 — Passo a passo

**Passo 1: Criar a Segunda Activity**
1. Clique com o botão direito na pasta `java/com/exemplo/meuprimeiroapp` → **New → Activity → Empty Activity**.
2. Nome: `SegundaActivity`. O Android Studio cria `SegundaActivity.kt` e `activity_segunda.xml`.

**Passo 2: Layout da Tela 2 (`activity_segunda.xml`)**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <TextView
        android:id="@+id/txtBemVindo"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Olá, visitante!"
        android:textSize="22sp"
        android:layout_marginTop="120dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

    <Button
        android:id="@+id/btnVoltar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Voltar"
        android:layout_marginTop="30dp"
        app:layout_constraintTop_toBottomOf="@id/txtBemVindo"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>

</androidx.constraintlayout.widget.ConstraintLayout>
```

**Passo 3: Lógica da Tela 2 (`SegundaActivity.kt`)**

```kotlin
package com.exemplo.meuprimeiroapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val txtBemVindo = findViewById<TextView>(R.id.txtBemVindo)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Recebe o nome enviado pela Tela 1
        val nome = intent.getStringExtra("NOME_USUARIO") ?: "Visitante"
        txtBemVindo.text = "Olá, $nome!"

        btnVoltar.setOnClickListener {
            finish() // fecha esta tela e volta para a anterior
        }
    }
}
```

**Passo 4: Atualizar a Tela 1 (`MainActivity.kt`)**

Substitua o `setOnClickListener` do botão por:

```kotlin
btn.setOnClickListener {
    val intent = Intent(this, SegundaActivity::class.java)
    intent.putExtra("NOME_USUARIO", "Aluno Android")
    startActivity(intent)
}
```

### Atividade A3 — Teste
Rode o app. Na Tela 1, clique no botão. Você deve ir para a Tela 2 vendo "Olá, Aluno Android!". Clique em "Voltar" e retorne à Tela 1.

---

## A4 — Lista de itens (RecyclerView)

### O que você vai aprender
- Exibir uma lista de itens na tela (`RecyclerView`)
- Criar um `Adapter` (liga os dados à interface)
- Criar um `ViewHolder` (representa cada linha da lista)
- Enviar uma lista de strings da Tela 1 para a Tela 2

### Conexão com a atividade anterior
Agora, em vez de enviar apenas um nome, a Tela 1 envia **vários nomes** para a Tela 2, que os exibe em uma lista.

### Sintaxe em foco

```kotlin
// Dados
val nomes = listOf("Ana", "Bruno", "Carla", "Daniel")

// Adapter simples
class NomesAdapter(private val lista: List<String>) : 
    RecyclerView.Adapter<NomesAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txt: TextView = itemView.findViewById(R.id.txtItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_nome, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.txt.text = lista[position]
    }

    override fun getItemCount(): Int = lista.size
}
```

- `RecyclerView.Adapter` → conecta seus dados com a interface.
- `ViewHolder` → guarda a referência dos elementos de cada linha (evita o Android procurar `findViewById` toda hora).
- `onCreateViewHolder` → "infla" (cria) o XML de uma linha.
- `onBindViewHolder` → preenche a linha com o dado da posição correta.
- `getItemCount()` → quantos itens tem na lista.

### XML da linha (`res/layout/item_nome.xml`)

Crie este arquivo (clique com o direito em `res/layout` → New → Layout Resource File → nome: `item_nome`):

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="16dp">

    <TextView
        android:id="@+id/txtItem"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:textStyle="bold"/>

</LinearLayout>
```

### Atividade A4 — Passo a passo

**Passo 1: Colocar RecyclerView na Tela 2 (`activity_segunda.xml`)**
Substitua o `TextView` e o `Button` por:

```xml
<androidx.recyclerview.widget.RecyclerView
    android:id="@+id/recyclerNomes"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_marginTop="80dp"
    android:padding="16dp"/>
```

**Passo 2: Lógica da Tela 2 (`SegundaActivity.kt`)**

```kotlin
package com.exemplo.meuprimeiroapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val recycler = findViewById<RecyclerView>(R.id.recyclerNomes)

        // Recebe a lista de nomes (enviada como StringArray)
        val nomes = intent.getStringArrayExtra("LISTA_NOMES") ?: emptyArray()

        // Configura o RecyclerView para lista vertical
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = NomesAdapter(nomes.toList())
    }
}

class NomesAdapter(private val lista: List<String>) :
    RecyclerView.Adapter<NomesAdapter.ViewHolder>() {

    class ViewHolder(itemView: android.view.View) :
        RecyclerView.ViewHolder(itemView) {
        val txt: android.widget.TextView =
            itemView.findViewById(R.id.txtItem)
    }

    override fun onCreateViewHolder(
        parent: android.view.ViewGroup, viewType: Int
    ): ViewHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_nome, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.txt.text = lista[position]
    }

    override fun getItemCount(): Int = lista.size
}
```

**Passo 3: Enviar lista da Tela 1 (`MainActivity.kt`)**

```kotlin
btn.setOnClickListener {
    val nomes = listOf("Ana", "Bruno", "Carla", "Daniel", "Elisa")
    val intent = Intent(this, SegundaActivity::class.java)
    intent.putExtra("LISTA_NOMES", nomes.toTypedArray())
    startActivity(intent)
}
```

> `getStringArrayExtra` recebe um array. `nomes.toTypedArray()` converte `List<String>` para `Array<String>`.

### Atividade A4 — Teste
Rode. Clique no botão. A Tela 2 deve mostrar a lista vertical com os 5 nomes.

---

## A5 — Salvar a lista (SharedPreferences)

### O que você vai aprender
- Salvar dados simples no celular mesmo após fechar o app (`SharedPreferences`)
- Gravar e ler uma lista de strings
- Usar `Gson` (ou converter manualmente) para salvar listas

### Conexão com a atividade anterior
A lista de nomes agora pode ser **editada** pelo usuário na Tela 1 e salva. Quando ele abre a Tela 2, a lista aparece com os dados salvos anteriormente.

### Sintaxe em foco

```kotlin
import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// Salvar
val prefs: SharedPreferences = getSharedPreferences("meu_app", Context.MODE_PRIVATE)
val editor = prefs.edit()
val json = Gson().toJson(listaNomes) // converte lista para texto JSON
editor.putString("CHAVE_LISTA", json)
editor.apply() // salva de forma assíncrona

// Ler
val jsonSalvo = prefs.getString("CHAVE_LISTA", null)
val lista: List<String> = if (jsonSalvo != null) {
    Gson().fromJson(jsonSalvo, object : TypeToken<List<String>>() {}.type)
} else {
    emptyList()
}
```

- `SharedPreferences` → armazena pares chave-valor em um arquivo privado do seu app.
- `editor.apply()` → grava em segundo plano (não trava a tela).
- `Gson` → biblioteca que converte objetos Kotlin em texto JSON e vice-versa. Você precisará adicionar a dependência no `build.gradle` (nível do módulo app):

```gradle
dependencies {
    implementation 'com.google.code.gson:gson:2.10.1'
}
```

> Depois de editar o `build.gradle`, clique em **"Sync Now"** na barra que aparece no Android Studio.

### Atividade A5 — Passo a passo

**Passo 1: Tela 1 com EditText e botão de salvar**

No `activity_main.xml`, adicione um `EditText` acima do botão:

```xml
<EditText
    android:id="@+id/edtNovoNome"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Digite um nome"
    android:inputType="textPersonName"
    android:layout_marginTop="24dp"
    app:layout_constraintTop_toTopOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent"/>
```

**Passo 2: Lógica da Tela 1 (`MainActivity.kt`)**

```kotlin
package com.exemplo.meuprimeiroapp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {
    private lateinit var listaNomes: MutableList<String>
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("meu_app", Context.MODE_PRIVATE)
        listaNomes = carregarLista()

        val edt = findViewById<EditText>(R.id.edtNovoNome)
        val btn = findViewById<Button>(R.id.btnMudar)

        btn.setOnClickListener {
            val novoNome = edt.text.toString()
            if (novoNome.isNotBlank()) {
                listaNomes.add(novoNome)
                salvarLista()
                edt.text.clear()

                val intent = Intent(this, SegundaActivity::class.java)
                intent.putExtra("LISTA_NOMES", listaNomes.toTypedArray())
                startActivity(intent)
            }
        }
    }

    private fun salvarLista() {
        val editor = prefs.edit()
        val json = Gson().toJson(listaNomes)
        editor.putString("CHAVE_LISTA", json)
        editor.apply()
    }

    private fun carregarLista(): MutableList<String> {
        val json = prefs.getString("CHAVE_LISTA", null)
        return if (json != null) {
            Gson().fromJson(json, object : TypeToken<List<String>>() {}.type)
                .toMutableList()
        } else {
            mutableListOf("Ana", "Bruno") // lista inicial padrão
        }
    }
}
```

**Passo 3: Ajustar a Tela 2 (`SegundaActivity.kt`)**
Mude `getStringArrayExtra` para receber o array normalmente (já feito na A4). Não precisa mudar nada além do que já está.

### Atividade A5 — Teste
1. Rode o app.
2. Digite "Carlos" no campo e clique no botão. Vai para a Tela 2 e vê a lista com Carlos.
3. Feche completamente o app (slide para fora ou pare no emulador).
4. Abra novamente, digite "Mariana" e vá para a Tela 2. A lista deve conter Ana, Bruno, Carlos **e** Mariana (os dados anteriores continuam lá).

---

## 🏆 Desafio Final: App de Tarefas Conectado

Agora conecte tudo em um app real:

1. **Tela 1 (`MainActivity`)**: campo para digitar uma tarefa, botão "Adicionar", botão "Ver tarefas".
2. **Tela 2 (`SegundaActivity`)**: `RecyclerView` mostrando todas as tarefas salvas.
3. **Persistência**: as tarefas somem se você fechar o app? Não — elas devem continuar lá graças ao `SharedPreferences`.
4. **Extra**: adicione um botão "Limpar tudo" na Tela 2 que apaga a lista da memória e do celular.

### Lógica sugerida para o desafio

- Use `MutableList<String>` para guardar tarefas.
- Ao clicar em "Adicionar", valide se o campo não está vazio, adicione à lista, salve no `SharedPreferences` e avise com um `Toast`:
  ```kotlin
  import android.widget.Toast
  Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
  ```
- Ao clicar em "Ver tarefas", envie a lista para a Tela 2 via `Intent`.

---

## 🧠 Resumo da sintaxe Kotlin mais usada no Android

| Conceito | Exemplo | Para que serve |
|----------|---------|----------------|
| Variável imutável | `val nome = "Ana"` | Valor que não muda |
| Variável mutável | `var contador = 0` | Valor que muda |
| Função | `fun somar(a: Int, b: Int): Int = a + b` | Bloco de código reutilizável |
| Classe | `class MinhaClasse` | Modelo de objeto |
| Herança | `class Main : AppCompatActivity()` | Sua tela herda comportamento do Android |
| Sobrescrever | `override fun onCreate(...)` | Redefinir método do Android |
| Nulo ou não | `String?` / `String` | `?` permite que a variável seja nula |
| Operador Elvis | `valor ?: "padrão"` | Se for nulo, use o padrão |
| Interpolação | `"Olá, $nome"` | Colocar variável dentro de texto |
| Lambda/click | `setOnClickListener { ... }` | Ação ao clicar |

---

## 🚀 Próximos passos depois deste guia

1. **ViewBinding** — substituir `findViewById` por algo mais seguro e moderno.
2. **Room** — banco de dados local real (substitui o `SharedPreferences` para muitas tarefas).
3. **Navigation Component** — navegar entre telas de forma mais organizada que `Intent`.
4. **Retrofit** — consumir APIs da internet (buscar dados de um servidor).

Bom código! 📱💻
