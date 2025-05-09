const apiURL = 'http://localhost:8080/usuarios';

// Carregar usuários ao iniciar página
window.onload = function () {
    carregarUsuarios();
}

// Listar usuários
function carregarUsuarios() {
    fetch(apiURL)
        .then(res => res.json())
        .then(data => {
            const tabela = document.getElementById('tabela-usuarios');
            tabela.innerHTML = '';

            data.forEach(usuario => {
                const linha = `
                <tr>
                    <td>${usuario.id}</td>
                    <td>${usuario.idAcesso}</td>
                    <td>${usuario.nome}</td>
                    <td>${usuario.telefone}</td>
                    <td>${usuario.email}</td>
                    <td><img src="${usuario.foto}" alt="foto"></td>
                    <td>
                        <button onclick="selecionarUsuario(${usuario.id})">Editar</button>
                        <button onclick="apagarUsuario(${usuario.id})">Apagar</button>
                    </td>
                </tr>`;
                tabela.innerHTML += linha;
            });
        });
}

// Adicionar usuário
function adicionarUsuario() {
    const usuario = {
        idAcesso: document.getElementById('idAcesso').value,
        nome: document.getElementById('nome').value,
        telefone: document.getElementById('telefone').value,
        email: document.getElementById('email').value,
        foto: document.getElementById('foto').value
    };

    fetch(apiURL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(usuario)
    })
        .then(res => res.json())
        .then(() => {
            alert('Usuário adicionado com sucesso!');
            limparCampos();
            carregarUsuarios();
        });
}

// Limpa campos do formulário
function limparCampos() {
    document.getElementById('idAcesso').value = '';
    document.getElementById('nome').value = '';
    document.getElementById('telefone').value = '';
    document.getElementById('email').value = '';
    document.getElementById('foto').value = '';
}

function selecionarUsuario(id) {
    const idAcesso = document.getElementById('idAcesso')
    const nome = document.getElementById('nome')
    const telefone = document.getElementById('telefone')
    const email = document.getElementById('email')
    const foto = document.getElementById('foto')
    const btnSalvar = document.getElementById('btnSave')

    fetch(`${apiURL}/${id}`)
        .then(res => res.json())
        .then(usuario => {
            idAcesso.value = usuario.idAcesso
            nome.value = usuario.nome
            telefone.value = usuario.telefone
            email.value = usuario.email
            foto.value = usuario.foto

            document.getElementById('btnAdd').style.display = 'none'
            btnSalvar.style.display = 'block'
            document.getElementById('btnCancel').style.display = 'block'

            btnSalvar.onclick = function () {
                editarUsuario(id)
            }
        })
}

function cancelarAtualizacao() {
    const idAcesso = document.getElementById('idAcesso')
    const nome = document.getElementById('nome')
    const telefone = document.getElementById('telefone')
    const email = document.getElementById('email')
    const foto = document.getElementById('foto')

    idAcesso.value = ''
    nome.value = ''
    telefone.value = ''
    email.value = ''
    foto.value = ''

    document.getElementById('btnAdd').style.display = 'block'
    document.getElementById('btnSave').style.display = 'none'
    document.getElementById('btnCancel').style.display = 'none'
}

// Editar usuário
function editarUsuario(id) {
    const idAcesso = document.getElementById('idAcesso').value.trim()
    const nome = document.getElementById('nome').value.trim()
    const telefone = document.getElementById('telefone').value.trim()
    const email = document.getElementById('email').value.trim()
    const foto = document.getElementById('foto').value.trim()

    if(!idAcesso && !nome && !telefone && !email && !foto) {
        return alert("Você deve adicionar pelo menos um valor para salvar a alteração.")
    }

    fetch(`${apiURL}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ idAcesso, nome, telefone, email, foto })
    })
        .then(res => {
            if (res.ok) {
                alert('Usuário atualizado com sucesso!');
                carregarUsuarios();
            } else {
                alert('Erro ao atualizar usuário!');
            }
        });

}

// Apagar usuário
function apagarUsuario(id) {
    if (confirm('Deseja apagar este usuário?')) {
        fetch(`${apiURL}/${id}`, {
            method: 'DELETE'
        })
            .then(res => {
                if (res.ok) {
                    alert('Usuário apagado com sucesso!');
                    carregarUsuarios();
                } else {
                    alert('Erro ao apagar usuário!');
                }
            });
    }
}
