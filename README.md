# ERS — Employee Resource System

## Contexto Empresarial

Em grandes organizações (tech, bancos, consultorias), o controle de equipamentos e colaboradores é crítico. Empresas como Nubank, TOTVS e grandes bancos utilizam sistemas de inventário integrados ao RH para rastrear:

- **Ciclo de vida do colaborador**: onboarding → promoção → offboarding
- **Inventário de ativos**: notebooks, licenças de software, celulares corporativos
- **Políticas de segurança**: equipamentos de alto valor exigem autorização extra
- **Governança**: rastreabilidade de quem tem o quê e desde quando

Isso inspirou as regras de negócio implementadas no ERS.

---

## Diagrama de Classes (simplificado)

```
Colaborador                  Recurso
───────────                  ───────
id: Int                      id: Int
nome: String                 nomeDoRecurso: String
cargo: String                categoria: CategoriaRecurso (enum)
salario: Double              disponivel: Boolean
ativo: Boolean               valorEstimado: Double
dataDeAdmissao: LocalDate    historico: List<String>
─────────────                ─────────────────────
promover()                   podeSerAlocado()
desligar()                   calcularDepreciacaoMensal()
                             registrarMovimentacao()

Alocacao
────────
colaboradorId: Int
recursoId: Int
data: LocalDate
observacao: String

SistemaERS (object singleton)
──────────────────────────────
cadastrarColaborador()
cadastrarRecurso()
alocarRecurso()       ← regras de negócio
devolverRecurso()
desligarColaborador() ← devolve recursos automaticamente
custoTotalPorColaborador()
alertasRecursosCriticos()
relatorioDepreciacao()
```

---

## Regras de Negócio

| Regra | Descrição |
|-------|-----------|
| Colaborador ativo | Recém-admitido sempre começa `ativo = true` |
| Recurso de alto valor | Valor > R$ 5.000 exige autorização especial |
| Alocação | Só permite se `disponivel == true` e colaborador está ativo |
| Offboarding | Ao desligar colaborador, todos os recursos são devolvidos automaticamente |
| Promoção | Só pode promover colaborador ativo |

---

## Inovação Implementada

### 1. Histórico de Movimentações
Cada `Recurso` mantém um log interno com datas e descrições de cada alocação/devolução.

### 2. Cálculo de Custo por Colaborador
A tela de Métricas exibe o custo total de equipamentos alocados para cada colaborador ativo, permitindo gestão de budget por pessoa.

### 3. Depreciação Mensal Automática
Cada recurso calcula sua depreciação linear (`valorEstimado / 36 meses`), exibida no relatório de métricas.

### 4. Alertas de Segurança
Recursos com valor > R$ 5.000 que estão alocados sem autorização formal disparam um alerta visível na tela de Métricas.

### 5. Enum de Categorias
`CategoriaRecurso` tipifica os recursos (NOTEBOOK, CELULAR, LICENCA, etc.) garantindo consistência.

---

## Estrutura de Pacotes

```
br.com.fiap
├── data/
│   ├── Colaborador.kt
│   ├── Recurso.kt          ← enum CategoriaRecurso incluído
│   └── Alocacao.kt
├── repository/
│   └── SistemaERS.kt       ← lógica de negócio (object singleton)
├── viewmodel/
│   └── SistemaViewModel.kt ← estado da UI + ViewModel
├── ui/theme/
│   └── TelaPrincipal.kt    ← Jetpack Compose UI completa
└── MainActivity.kt
```
