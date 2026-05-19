# Trabalho Árvore Binária 

**Curso:** Engenharia de Software  
**Disciplina:** AED: Árvores  
**Instituição:** UniFil  
**Estudante:** Gabriel Fares Sarabia

---

## Relatório: 

### 1. Como a remoção foi tratada
A remoção de um nó em uma Árvore Binária exige cuidado para não quebrar a organização da estrutura. Conforme visto em aula, o algoritmo desenvolvido cobre os 4 casos principais de remoção:

1. **Nó sem filhos (folha):** Para remover, basta desconectar o ponteiro do pai que apontava para ele.
2. **Nó com um filho (só à esquerda):** O nó pai passa a apontar diretamente para o filho à esquerda do nó que foi removido, "pulando" ele.
3. **Nó com um filho (só à direita):** O nó pai passa a apontar diretamente para o filho à direita do nó que foi removido.
4. **Nó com dois filhos:** Não podemos simplesmente apagar o nó. A regra escolhida foi a do Sucessor (o menor elemento da subárvore direita). O algoritmo acha esse sucessor, copia o valor dele para o nó atual, e depois apaga o sucessor original (que acaba caindo nos casos mais simples de remoção).

---

### 2. Justificativa: Por que usar Recursividade?

Para resolver esse problema, optei por criar uma solução **recursiva** em vez de iterativa (com laços `while`). Os principais motivos foram:

* **Gerenciamento Automático dos Ponteiros (Pai e Filho):**
  Se eu fizesse a remoção de forma iterativa, eu seria obrigado a criar variáveis extras só para ficar rastreando quem é o "pai" do nó atual enquanto desço na árvore. Sem saber quem é o pai, é impossível atualizar os ponteiros para a esquerda ou direita na hora de apagar.
  Com a recursividade, a própria pilha de execução do Java faz esse rastreamento. Quando a função volta do passo recursivo, ela já atualiza o `setEsquerda()` ou `setDireita()` automaticamente, sem precisar de variáveis extras.

* **Menos chance de falhas na lógica:**
  Fazer a exclusão com `while` exige muitos `if/else` soltos para checar de qual lado o nó está pendurado. A recursão resolve o problema espelhando o comportamento natural da árvore, deixando o código muito mais limpo e à prova de bugs.

* **Padrão do Projeto:**
  No repositório base fornecido, vimos que os percursos em árvores (Pré-ordem, Em-ordem, Pós-ordem) já utilizam a técnica de recursividade nos algoritmos. Até mesmo a inserção foi feita com `inserirRecursivo`. Fazer a remoção usando o mesmo conceito manteve o código padronizado.

**Conclusão:**
Apesar da recursão gastar um pouquinho mais de espaço na memória (por causa das chamadas empilhadas no sistema), o ganho em clareza no código, facilidade de manutenção e segurança para não perder os ponteiros da árvore compensam totalmente a escolha para este projeto.