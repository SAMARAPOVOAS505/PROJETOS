
const apiBase = "http://localhost:8080";

// ========== CLIENTES ==========

// Buscar todos os clientes
async function carregarClientes() {
  const response = await fetch(`${apiBase}/clientes`);
  const clientes = await response.json();
  console.log("Clientes:", clientes);
  // Aqui você pode montar a tabela
}

// Criar novo cliente
async function criarCliente(cliente) {
  await fetch(`${apiBase}/clientes`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(cliente)
  });
  alert("Cliente criado!");
  carregarClientes();
}

// Atualizar cliente
async function atualizarCliente(id, cliente) {
  await fetch(`${apiBase}/clientes/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(cliente)
  });
  alert("Cliente atualizado!");
  carregarClientes();
}

// Deletar cliente
async function deletarCliente(id) {
  await fetch(`${apiBase}/clientes/${id}`, { method: "DELETE" });
  alert("Cliente deletado!");
  carregarClientes();
}


// ========== CONTRATOS ==========

document.addEventListener("DOMContentLoaded", () => {
    const newSaleBtn = document.getElementById("newSaleBtn");
    const newSaleForm = document.getElementById("newSaleForm");

    newSaleBtn.addEventListener("click", () => {
        newSaleForm.style.display = "block";
    });

    newSaleForm.addEventListener("submit", async function (e) {
        e.preventDefault();

        const contratoDTO = {
            nomeVendedor: document.getElementById("nomeVendedor").value,
            nomeCliente: document.getElementById("nomeCliente").value,
            cpfCliente: document.getElementById("cpfCliente").value,
            dataNascimentoCliente: document.getElementById("dataNascimentoCliente").value,
            cep: document.getElementById("cep").value,
            modeloCarro: document.getElementById("modeloCarro").value,
            dataEnvioAdm: document.getElementById("dataEnvioAdm").value,
            valorVenda: parseFloat(document.getElementById("valorVenda").value),
            dataVenda: document.getElementById("dataVenda").value,
        };

        try {
            const response = await fetch("http://localhost:8080/contratos", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(contratoDTO)
            });

            if (response.ok) {
                alert("Venda cadastrada com sucesso!");
                newSaleForm.reset();
                newSaleForm.style.display = "none";
            } else {
                const erro = await response.json();
                alert("Erro ao cadastrar: " + (erro.message || response.status));
            }
        } catch (err) {
            console.error("Erro ao salvar venda:", err);
            alert("Erro na conexão com o servidor.");
        }
    });
});



// ========== VENDEDORES ==========

async function carregarVendedores() {
  const response = await fetch(`${apiBase}/vendedores`);
  const vendedores = await response.json();
  console.log("Vendedores:", vendedores);
  // Aqui você pode montar a tabela
}

async function criarVendedor(vendedor) {
  await fetch(`${apiBase}/vendedores`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(vendedor)
  });
  alert("Vendedor criado!");
  carregarVendedores();
}

async function atualizarVendedor(id, vendedor) {
  await fetch(`${apiBase}/vendedores/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(vendedor)
  });
  alert("Vendedor atualizado!");
  carregarVendedores();
}

async function deletarVendedor(id) {
  await fetch(`${apiBase}/vendedores/${id}`, { method: "DELETE" });
  alert("Vendedor deletado!");
  carregarVendedores();
}


// ========== EXEMPLOS DE USO ==========

// Quando a página carregar
document.addEventListener("DOMContentLoaded", () => {
  carregarClientes();
  carregarContratos();
  carregarVendedores();
  
  // Exemplo de criação
  // criarCliente({ nome: "João", cpf: "12345678900" });
  // criarContrato({ descricao: "Novo contrato", valor: 1000 });
  // criarVendedor({ nome: "Carlos", setor: "Comercial" });
});

