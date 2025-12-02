document.addEventListener('DOMContentLoaded', () => {
    // A URL da sua API. Mantenha 'http://localhost:8080' se for a porta que você está usando.
    const API_URL = 'http://localhost:7070/pecas'; 
    const tabelaBody = document.querySelector('#tabela-pecas tbody');

    /**
     * Função principal para buscar e exibir as peças.
     */
    function carregarPecas() {
        tabelaBody.innerHTML = '<tr><td colspan="6">Buscando dados no servidor...</td></tr>';

        // 1. Faz a requisição GET
        fetch(API_URL)
            .then(response => {
                if (!response.ok) {
                    // Trata erros de HTTP (ex: 404, 500)
                    throw new Error('Erro ao carregar peças. Status: ' + response.status);
                }
                return response.json();
            })
            .then(pecas => {
                // Se a API retornar um objeto com uma lista (como o seu Resultado), ajuste aqui:
                // if (pecas.obj) pecas = pecas.obj; 
                
                tabelaBody.innerHTML = ''; // Limpa a mensagem de carregamento

                if (pecas.length === 0) {
                    tabelaBody.innerHTML = '<tr><td colspan="6">Nenhuma peça cadastrada.</td></tr>';
                    return;
                }

                // 2. Itera sobre a lista de peças e cria as linhas da tabela
                pecas.forEach(peca => {
                    const linha = tabelaBody.insertRow();
                    
                    // Colunas
                    linha.insertCell().textContent = peca.id; // ID_Pecas
                    linha.insertCell().textContent = peca.nome;
                    linha.insertCell().textContent = peca.descricao || 'N/A';
                    
                    // Formatação do Preço (se vier como 'precoVenda')
                    const preco = peca.precoVenda ? peca.precoVenda.toFixed(2) : '0.00';
                    linha.insertCell().textContent = `R$ ${preco}`; 
                    
                    linha.insertCell().textContent = peca.estoque;

                    // Coluna de Ações
                    const acoesCell = linha.insertCell();
                    
                    // Botão Editar
                    const btnEditar = document.createElement('button');
                    btnEditar.textContent = 'Editar';
                    btnEditar.className = 'btn-acao';
                    btnEditar.onclick = () => alert(`Função de Edição para Peça ID: ${peca.id}`); 
                    
                    // Botão Excluir
                    const btnExcluir = document.createElement('button');
                    btnExcluir.textContent = 'Excluir';
                    btnExcluir.className = 'btn-acao btn-excluir';
                    btnExcluir.onclick = () => excluirPeca(peca.id); 

                    acoesCell.appendChild(btnEditar);
                    acoesCell.appendChild(btnExcluir);
                });
            })
            .catch(error => {
                console.error('Erro de conexão:', error);
                tabelaBody.innerHTML = `<tr><td colspan="6">❌ Erro ao carregar dados: Verifique se o Back-end (Javalin) está rodando na porta 7070.</td></tr>`;
            });
    }

    /**
     * Função para Excluir uma peça (requisição DELETE).
     */
    function excluirPeca(id) {
        if (confirm(`Tem certeza que deseja excluir a peça ID ${id}? Esta ação é irreversível!`)) {
            // Requisição DELETE
            fetch(`${API_URL}/${id}`, { method: 'DELETE' })
                .then(response => {
                    if (response.ok) {
                        alert('Peça excluída com sucesso!');
                        carregarPecas(); // Recarrega a tabela após a exclusão
                    } else {
                        // Tenta ler a mensagem de erro retornada pelo Javalin
                        response.json().then(err => {
                            alert('Erro ao excluir peça: ' + (err.erro || 'Erro desconhecido.'));
                        }).catch(() => {
                             alert('Erro ao excluir peça. Mensagem não formatada. Status: ' + response.status);
                        });
                    }
                })
                .catch(error => {
                    console.error('Erro na exclusão:', error);
                    alert('Erro de rede ao tentar excluir. Tente novamente.');
                });
        }
    }

    // Chama a função para carregar os dados ao iniciar a página
    carregarPecas();
});