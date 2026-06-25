$(document).ready(function () {
    listarFilmes();
});

function listarFilmes() {

    $.get("/api/filmes", function (filmes) {

        let linhas = "";

        filmes.forEach(function (filme) {

            linhas += `
            <tr>
                <td>${filme.id}</td>
                <td>${filme.titulo}</td>
                <td>${filme.genero}</td>
                <td>${filme.diretor}</td>

                <td>

                <button onclick="editar(
                    ${filme.id},
                    '${filme.titulo}',
                    '${filme.genero}',
                    '${filme.diretor}'
                )">
                Editar
                </button>

                <button onclick="excluir(${filme.id})">
                Excluir
                </button>

                </td>
            </tr>
            `;
        });

        $("#tabelaFilmes").html(linhas);
    });
}

function salvarFilme() {

    let id = $("#id").val();

    let filme = {

        titulo: $("#titulo").val(),
        genero: $("#genero").val(),
        diretor: $("#diretor").val()
    };

    if (id === "") {

        $.ajax({

            url: "/api/filmes",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify(filme),

            success: function () {

                limpar();
                listarFilmes();
            }
        });

    } else {

        $.ajax({

            url: "/api/filmes/" + id,
            type: "PUT",
            contentType: "application/json",
            data: JSON.stringify(filme),

            success: function () {

                limpar();
                listarFilmes();
            }
        });
    }
}

function editar(id, titulo, genero, diretor) {

    $("#id").val(id);
    $("#titulo").val(titulo);
    $("#genero").val(genero);
    $("#diretor").val(diretor);
}

function excluir(id) {

    $.ajax({

        url: "/api/filmes/" + id,
        type: "DELETE",

        success: function () {

            listarFilmes();
        }
    });
}

function limpar() {

    $("#id").val("");
    $("#titulo").val("");
    $("#genero").val("");
    $("#diretor").val("");
}
