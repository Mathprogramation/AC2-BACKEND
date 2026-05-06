let projetos = JSON.parse(localStorage.getItem("projetos")) || [];

function salvarLocalStorage() {
  localStorage.setItem("projetos", JSON.stringify(projetos));
}

function renderizarProjetos() {
  const lista = document.getElementById("listaProjetos");
  lista.innerHTML = "";

  projetos.forEach((projeto, index) => {
    const linha = `
      <tr>
        <td>${projeto.descricao}</td>
        <td>${projeto.dataInicio}</td>
        <td>${projeto.dataFim}</td>
        <td>
          <button onclick="deletarProjeto(${index})">Excluir</button>
        </td>
      </tr>
    `;
    lista.innerHTML += linha;
  });
}

function adicionarProjeto() {
  const descricao = document.getElementById("descricao").value;
  const dataInicio = document.getElementById("dataInicio").value;
  const dataFim = document.getElementById("dataFim").value;

  if (!descricao || !dataInicio || !dataFim) {
    alert("Preencha todos os campos!");
    return;
  }

  const novoProjeto = {
    descricao,
    dataInicio,
    dataFim
  };

  projetos.push(novoProjeto);
  salvarLocalStorage();
  renderizarProjetos();

  document.getElementById("descricao").value = "";
  document.getElementById("dataInicio").value = "";
  document.getElementById("dataFim").value = "";
}

// 🗑️ nova função
function deletarProjeto(index) {
  if (confirm("Tem certeza que deseja excluir este projeto?")) {
    projetos.splice(index, 1);
    salvarLocalStorage();
    renderizarProjetos();
  }
}

// inicializa
renderizarProjetos();