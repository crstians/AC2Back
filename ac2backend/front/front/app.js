// URL base da sua API. Altere a porta se for diferente.
const API_URL = 'http://localhost:8081';

// Executa o script quando o HTML estiver totalmente carregado.
document.addEventListener('DOMContentLoaded', () => {
    inicializarPagina();
    document.getElementById('form-funcionario').addEventListener('submit', salvarFuncionario);
});

async function inicializarPagina() {
    await carregarSetores();
    await carregarProjetos();
    await listarFuncionarios();
}

async function carregarSetores() {
    const setorSelect = document.getElementById('setor-select');
    try {
        const response = await fetch(`${API_URL}/setores`);
        if (!response.ok) throw new Error('Erro ao buscar setores.');
        
        const setores = await response.json();
        setorSelect.innerHTML = '<option value="">Selecione um setor...</option>'; // Limpa e adiciona a opção padrão
        
        setores.forEach(setor => {
            const option = document.createElement('option');
            option.value = setor.id;
            option.textContent = setor.nome;
            setorSelect.appendChild(option);
        });
    } catch (error) {
        console.error('Falha ao carregar setores:', error);
        mostrarMensagem('Não foi possível carregar os setores.', 'erro');
    }
}

async function carregarProjetos() {
    const projetosDiv = document.getElementById('projetos-checkboxes');
    try {
        const response = await fetch(`${API_URL}/projetos`);
        if (!response.ok) throw new Error('Erro ao buscar projetos.');

        const projetos = await response.json();
        projetosDiv.innerHTML = ''; // Limpa a área de checkboxes

        projetos.forEach(projeto => {
            const label = document.createElement('label');
            label.innerHTML = `<input type="checkbox" name="projetos" value="${projeto.id}"> ${projeto.nome}`;
            projetosDiv.appendChild(label);
        });
    } catch (error) {
        console.error('Falha ao carregar projetos:', error);
        mostrarMensagem('Não foi possível carregar os projetos.', 'erro');
    }
}

async function listarFuncionarios() {
    const tabela = document.getElementById('tabela-funcionarios');
    tabela.innerHTML = ''; // Limpa a tabela antes de preencher
    try {
        const response = await fetch(`${API_URL}/funcionarios`);
        if (!response.ok) throw new Error('Erro ao buscar funcionários.');

        const funcionarios = await response.json();
        
        funcionarios.forEach(func => {
            const nomesProjetos = func.projetos && func.projetos.length > 0
                ? func.projetos.map(p => p.nome).join(', ')
                : 'Nenhum';
            
            tabela.innerHTML += `
                <tr>
                    <td>${func.id}</td>
                    <td>${func.nome}</td>
                    <td>${func.setor ? func.setor.nome : 'N/A'}</td>
                    <td>${nomesProjetos}</td>
                    <td>
                        <button class="btn-editar" onclick="prepararEdicao(${func.id})">Editar</button>
                        <button class="btn-deletar" onclick="deletarFuncionario(${func.id})">Deletar</button>
                    </td>
                </tr>
            `;
        });
    } catch (error) {
        console.error('Falha ao listar funcionários:', error);
        mostrarMensagem('Não foi possível listar os funcionários.', 'erro');
    }
}

/**
 * @param {Event}
 */
async function salvarFuncionario(event) {
    event.preventDefault();

    const id = document.getElementById('id').value;
    const nome = document.getElementById('nome').value;
    const setorId = document.getElementById('setor-select').value;
    
    const projetosSelecionados = Array.from(document.querySelectorAll('input[name="projetos"]:checked'))
                                      .map(checkbox => ({ id: parseInt(checkbox.value) }));

    const funcionario = {
        nome,
        setor: { id: parseInt(setorId) },
        projetos: projetosSelecionados
    };

    const isEdicao = id !== '';
    const url = isEdicao ? `${API_URL}/funcionarios/${id}` : `${API_URL}/funcionarios`;
    const method = isEdicao ? 'PUT' : 'POST';

    try {
        const response = await fetch(url, {
            method: method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(funcionario)
        });

        if (!response.ok) {
            const errorData = await response.json();
            throw new Error(errorData.errors ? errorData.errors.join(', ') : 'Ocorreu um erro.');
        }

        mostrarMensagem(`Funcionário ${isEdicao ? 'atualizado' : 'salvo'} com sucesso!`, 'sucesso');
        resetarFormulario();
        await listarFuncionarios();
    } catch (error) {
        console.error('Falha ao salvar funcionário:', error);
        mostrarMensagem(`Erro: ${error.message}`, 'erro');
    }
}

/**
 * @param {number}
 */
async function prepararEdicao(id) {
    try {
        const response = await fetch(`${API_URL}/funcionarios/${id}`);
        if (!response.ok) throw new Error('Funcionário não encontrado.');
        const func = await response.json();

        document.getElementById('id').value = func.id;
        document.getElementById('nome').value = func.nome;
        document.getElementById('setor-select').value = func.setor.id;

        document.querySelectorAll('input[name="projetos"]').forEach(cb => cb.checked = false);
        if (func.projetos) {
            func.projetos.forEach(projeto => {
                const checkbox = document.querySelector(`input[name="projetos"][value="${projeto.id}"]`);
                if (checkbox) checkbox.checked = true;
            });
        }

        document.getElementById('form-title').textContent = 'Editar Funcionário';
        document.getElementById('btn-salvar').textContent = 'Salvar Alterações';
        document.getElementById('btn-cancelar').style.display = 'inline-block';
        document.getElementById('btn-cancelar').onclick = resetarFormulario;

        window.scrollTo(0, 0);
    } catch (error) {
        console.error('Falha ao preparar edição:', error);
        mostrarMensagem(error.message, 'erro');
    }
}

/**
 * @param {number}
 */
async function deletarFuncionario(id) {
    if (!confirm(`Tem certeza que deseja deletar o funcionário com ID ${id}?`)) return;

    try {
        const response = await fetch(`${API_URL}/funcionarios/${id}`, { method: 'DELETE' });
        if (!response.ok) throw new Error('Falha ao deletar funcionário.');

        mostrarMensagem('Funcionário deletado com sucesso!', 'sucesso');
        await listarFuncionarios();
    } catch (error) {
        console.error('Falha ao deletar:', error);
        mostrarMensagem(error.message, 'erro');
    }
}

function resetarFormulario() {
    document.getElementById('form-funcionario').reset();
    document.getElementById('id').value = '';
    document.getElementById('form-title').textContent = 'Adicionar Novo Funcionário';
    document.getElementById('btn-salvar').textContent = 'Salvar';
    document.getElementById('btn-cancelar').style.display = 'none';
    document.getElementById('mensagem').style.display = 'none';
}

/**
 * @param {string}
 * @param {'sucesso' | 'erro'}
 */
function mostrarMensagem(texto, tipo) {
    const mensagemDiv = document.getElementById('mensagem');
    mensagemDiv.textContent = texto;
    mensagemDiv.style.display = 'block';
    mensagemDiv.style.backgroundColor = tipo === 'sucesso' ? '#d4edda' : '#f8d7da';
    mensagemDiv.style.color = tipo === 'sucesso' ? '#155724' : '#721c24';

    setTimeout(() => {
        mensagemDiv.style.display = 'none';
    }, 5000);
}